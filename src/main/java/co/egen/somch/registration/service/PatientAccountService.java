package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.*;
import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.registration.configuration.OtpConfiguration;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.PatientAccount;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.entity.QPatientAccount;
import co.egen.somch.registration.entity.QPatientRegInfo;
import co.egen.somch.registration.repository.PatientAccountRepository;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.DateUtility.getStringFromDate;
import static co.egen.somch.registration.service.predicate.PatientAccountPredicateService.*;
import static co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService.getPatientRegInfoSearchPredicateByPhoneAndEmail;
import static co.egen.somch.registration.service.transform.PatientRegInfoTransformService.mapPatientRegInfoDto;
import static co.egen.somch.registration.service.transform.PatientTransformService.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientAccountService {

  private static final String YYYY_MM_DD = "yyyy-MM-dd";
  private final PatientAccountRepository patientAccountRepository;
  private final PatientRegInfoService patientRegInfoService;
  private final EntityManager entityManager;
  private final PasswordEncoder passwordEncoder;
  private final Pattern pattern = Pattern.compile("^(?:\\+88)?(01[3-9]\\d{8})");
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final SmsService smsService;
  private final OtpConfiguration otpConfiguration;

  @Transactional
  public PatientAccountDto savePatient(PatientAccountRequestDto patientAccountRequestDto) {
    PatientAccountDto patientAccountDto = mapPatientAccountDto(patientAccountRequestDto);
    validateMobileNumber(patientAccountDto);

    Predicate predicate = patientAccountWithMobilePredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> queryAcc = new JPAQuery<>(entityManager);
    PatientAccount savedPatientAccount = queryAcc.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();

    if (!Objects.isNull(savedPatientAccount)) {
      PatientAccount patientAccount = mapPatient(new PatientAccount(), patientAccountRequestDto);
      patientAccount.setId(savedPatientAccount.getId());
      patientAccount.setIsExist(true);
      String encodedPassword = passwordEncoder.encode(patientAccountRequestDto.getPassword());
      patientAccount.setPassword(encodedPassword);

      savedPatientAccount = patientAccountRepository.save(patientAccount);
    } else {
      PatientAccount patientAccount = mapPatient(new PatientAccount(), patientAccountRequestDto);
      patientAccount.setIsExist(true);
      String encodedPassword = passwordEncoder.encode(patientAccountRequestDto.getPassword());
      patientAccount.setPassword(encodedPassword);
      savedPatientAccount = patientAccountRepository.save(patientAccount);
    }

    Predicate regPredicate = getPatientRegInfoSearchPredicateByPhoneAndEmail(PatientRegistrationSearchDto.builder()
        .phone(patientAccountDto.getMobile())
        .email(patientAccountDto.getEmail())
        .build());
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> regQuery = new JPAQuery<>(entityManager);
    PatientRegInfo patientRegInfo = regQuery.from(qPatientRegInfo)
        .where(regPredicate)
        .fetchFirst();

    PatientRegInfoDto savedPatientRegInfoDto = new PatientRegInfoDto();
    if (Objects.nonNull(patientRegInfo)) {
      savedPatientRegInfoDto = mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto());
//      patientRegInfoDto.setPatientAccountId(savedPatientAccount.getId());
//      savedPatientRegInfoDto = patientRegInfoService.updateRegistration(patientRegInfoDto, savedPatientAccount);
    } /*else {
      savedPatientRegInfoDto = createPatientRegInfoDto(patientAccountDto, savedPatientAccount, savedPatientRegInfoDto);
    }*/
    return preparePatientAccountDto(savedPatientAccount, savedPatientRegInfoDto);
  }

  @Transactional
  public PatientAccountDto login(PatientAccountRequestDto patientAccountRequestDto) {
    PatientAccountDto patientAccountDto = mapPatientAccountDto(patientAccountRequestDto);
    PatientAccountDto responsePatientAccountDto = getPatientAccountByEmailOrMobileAndPassword(patientAccountDto, patientAccountRequestDto);
    if (Objects.nonNull(responsePatientAccountDto)) {

      final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
      final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
      var patientRegInfoList = query
              .from(qPatientRegInfo)
              .where(qPatientRegInfo.phoneNumber.eq(responsePatientAccountDto.getMobile()))
              .fetch();
      List<String> patientRegInfoIdList = patientRegInfoList.stream()
              .map(patientRegInfo -> patientRegInfo.getId()).collect(Collectors.toList());

      Optional<PatientRegInfo> selfPatientRegInfo = patientRegInfoList.stream()
              .filter(patientRegInfo -> PatientRelationTypeEnum.SELF.equals(patientRegInfo.getPatientRelationTypeEnumKey())).findFirst();
      selfPatientRegInfo.ifPresent(patientRegInfo -> {
        responsePatientAccountDto.setPatientName(patientRegInfo.getPatientName());
        responsePatientAccountDto.setDob(getStringFromDate(patientRegInfo.getDob(), YYYY_MM_DD));
        responsePatientAccountDto.setGenderName(patientRegInfo.getGenderName());
      });
      responsePatientAccountDto.setPatientRegInfoId(patientRegInfoIdList);
    }
    return responsePatientAccountDto;
  }


  public Boolean isPatientAccount(PatientAccountDto patientAccountDto) {
    PatientAccount patientAccount = getPatientAccountBySearchParam(patientAccountDto);
    return Objects.nonNull(patientAccount) && patientAccount.getIsExist();
  }

  @Transactional
  public Boolean sendOTP(PatientAccountDto patientAccountDto) {
    validateMobileNumber(patientAccountDto);
    PatientAccount patientAccount = getPatientAccountByMobile(patientAccountDto);
    if (Objects.nonNull(patientAccount)) {
      sendOTPInAccount(patientAccountDto.getMobile(), patientAccountDto.getRegistrationTypeEnumKey(), patientAccount);
    } else {
      sendOTPInAccount(patientAccountDto.getMobile(), patientAccountDto.getRegistrationTypeEnumKey(), PatientAccount.builder()
          .isExist(false)
          .build());
    }
    return true;
  }

  @Transactional
  public Boolean verifyOTP(PatientAccountDto patientAccountDto) {
    validateMobileNumber(patientAccountDto);
    Predicate predicate = patientAccountWithMobileAndOTPPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    PatientAccount patientAccount = query.from(qPatientAccount)
        .where(qPatientAccount.otpExpireTime.after(LocalDateTime.now())
            .and(qPatientAccount.otpVerified.eq(false))
            .and(predicate))
        .fetchFirst();
    if (Objects.nonNull(patientAccount)) {
      patientAccount.setOtpVerified(true);
      patientAccountRepository.save(patientAccount);
      return true;
    }
    return false;
  }

  @Transactional
  public PatientAccountDto updatePassword(PatientAccountRequestDto patientAccountRequestDto) {
    PatientAccountDto patientAccountDto = mapPatientAccountDto(patientAccountRequestDto);
    validateMobileNumber(patientAccountDto);
    PatientAccount patientAccount = getCompletePatientAccountBySearchParam(patientAccountDto);
    if (Objects.nonNull(patientAccount) && passwordEncoder.matches(patientAccountRequestDto.getPassword(), patientAccount.getPassword())) {
      String encodedPassword = passwordEncoder.encode(patientAccountRequestDto.getNewPassword());
      patientAccount.setPassword(encodedPassword);
      PatientAccount savedPatientAccount = patientAccountRepository.save(patientAccount);
      PatientAccountDto responsePatientAccountDto = mapPatientDto(savedPatientAccount, new PatientAccountDto());
      addPatientRegInfoIdsInPatientAccountDto(responsePatientAccountDto);
      return responsePatientAccountDto;
    }
    throw new NotFoundException("data not found");
  }

  public PatientAccountDto getPatientAccountById(String id) {
    PatientAccountDto patientAccountDto = new PatientAccountDto();
    patientAccountDto.setId(id);
    PatientAccount patientAccount = getCompletePatientAccountBySearchParam(patientAccountDto);
    if (Objects.nonNull(patientAccount)) {
      PatientAccountDto responsePatientAccountDto = mapPatientDto(patientAccount, new PatientAccountDto());
      addPatientRegInfoIdsInPatientAccountDto(responsePatientAccountDto);
      return responsePatientAccountDto;
    }
    throw new NotFoundException("data not found");
  }

  public PatientAccountDto getPatientRegInfoByCurrentPatientAccount(String id) {
    //todo login current patient id
    PatientAccountDto patientAccountDto = new PatientAccountDto();
    patientAccountDto.setId(id);
    PatientAccount patientAccount = getCompletePatientAccountBySearchParam(patientAccountDto);
    if (Objects.nonNull(patientAccount)) {
      PatientAccountDto responsePatientAccountDto = mapPatientDto(patientAccount, new PatientAccountDto());
      addPatientRegInfoIdsByMobileNoInPatientAccountDto(patientAccount.getMobile(), responsePatientAccountDto);
      List<String> regIdsForMatchedMobile = responsePatientAccountDto.getPatientRegInfoId();
      addPatientRegInfoIdsInPatientAccountDto(responsePatientAccountDto);
      List<String> regIdsForMatchedAccount = responsePatientAccountDto.getPatientRegInfoId();
      Set<String> set = new HashSet<>(regIdsForMatchedMobile);
      set.addAll(regIdsForMatchedAccount);
      responsePatientAccountDto.setPatientRegInfoId(new ArrayList<>(set));
      return responsePatientAccountDto;
    }
    throw new NotFoundException("data not found");
  }

  public PatientAccountDto resetPassword(PatientAccountRequestDto patientAccountRequestDto) {
    PatientAccountDto patientAccountDto = mapPatientAccountDto(patientAccountRequestDto);
    validateMobileNumber(patientAccountDto);
    Predicate predicate = patientAccountWithMobileAndOTPPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    PatientAccount patientAccount = query.from(qPatientAccount)
        .where(qPatientAccount.otpExpireTime.after(LocalDateTime.now())
            .and(qPatientAccount.otpVerified.eq(true))
            .and(predicate))
        .fetchFirst();
    if (Objects.nonNull(patientAccount)) {
      String encodedPassword = passwordEncoder.encode(patientAccountRequestDto.getNewPassword());
      patientAccount.setPassword(encodedPassword);
      PatientAccount savedPatientAccount = patientAccountRepository.save(patientAccount);
      PatientAccountDto responsePatientAccountDto = mapPatientDto(savedPatientAccount, new PatientAccountDto());
      addPatientRegInfoIdsInPatientAccountDto(responsePatientAccountDto);
      return responsePatientAccountDto;
    }
    throw new NotFoundException("Please verify OTP or OTP is already expired");
  }

  private PatientAccountDto preparePatientAccountDto(PatientAccount savedPatientAccount, PatientRegInfoDto savedPatientRegInfoDto) {
    PatientAccountDto responsePatientAccountDto = mapPatientDto(savedPatientAccount, new PatientAccountDto());
    if (Objects.nonNull(savedPatientRegInfoDto) && Objects.nonNull(savedPatientRegInfoDto.getPatientRegInfoBasicDto())) {
      responsePatientAccountDto.setPatientName(savedPatientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      responsePatientAccountDto.setDob(savedPatientRegInfoDto.getPatientRegInfoBasicDto().getDob());
      responsePatientAccountDto.setGenderId(savedPatientRegInfoDto.getPatientRegInfoBasicDto().getGenderId());
      responsePatientAccountDto.setGenderName(savedPatientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
      responsePatientAccountDto.setPatientTypeEnumKey(savedPatientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey());
      responsePatientAccountDto.setPatientRelationTypeEnumKey(savedPatientRegInfoDto.getPatientRegInfoBasicDto().getPatientRelationTypeEnumKey());
      addPatientRegInfoIdsInPatientAccountDto(responsePatientAccountDto);
    }
    return responsePatientAccountDto;
  }

  private PatientRegInfoDto createPatientRegInfoDto(PatientAccountDto patientAccountDto, PatientAccount savedPatientAccount, PatientRegInfoDto savedPatientRegInfoDto) {
    if (Objects.nonNull(patientAccountDto.getPatientName()) &&
        Objects.nonNull(patientAccountDto.getDob()) &&
        Objects.nonNull(patientAccountDto.getGenderName()) &&
        Objects.nonNull(patientAccountDto.getPatientTypeEnumKey()) &&
        Objects.nonNull(patientAccountDto.getPatientRelationTypeEnumKey()) &&
        Objects.nonNull(patientAccountDto.getRegistrationTypeEnumKey()) &&
        Objects.nonNull(patientAccountDto.getMobile())) {
      PatientRegInfoBasicDto patientRegInfoBasicDto = new PatientRegInfoBasicDto();
      patientRegInfoBasicDto.setPatientName(patientAccountDto.getPatientName());
      patientRegInfoBasicDto.setDob(patientAccountDto.getDob());
      patientRegInfoBasicDto.setGenderId(patientAccountDto.getGenderId());
      patientRegInfoBasicDto.setGenderName(patientAccountDto.getGenderName());
      patientRegInfoBasicDto.setPatientTypeEnumKey(patientAccountDto.getPatientTypeEnumKey());
      patientRegInfoBasicDto.setPatientTypeEnumValue(patientAccountDto.getPatientTypeEnumKey().getValue());
      patientRegInfoBasicDto.setPatientRelationTypeEnumKey(patientAccountDto.getPatientRelationTypeEnumKey());
      patientRegInfoBasicDto.setPatientRelationTypeEnumValue(patientAccountDto.getPatientRelationTypeEnumKey().getValue());
      patientRegInfoBasicDto.setRegistrationTypeEnumKey(patientAccountDto.getRegistrationTypeEnumKey());
      patientRegInfoBasicDto.setRegistrationTypeEnumValue(patientAccountDto.getRegistrationTypeEnumKey().getValue());

      PatientRegInfoContactDto patientRegInfoContactDto = new PatientRegInfoContactDto();
      patientRegInfoContactDto.setPhoneNumber(patientAccountDto.getMobile());
      patientRegInfoContactDto.setEmail(patientAccountDto.getEmail());

      PatientRegInfoDto patientRegInfoDto = patientRegInfoService.savePatientRegInfo(PatientRegInfoDto.builder()
          .patientRegInfoBasicDto(patientRegInfoBasicDto)
          .patientRegInfoContactDto(patientRegInfoContactDto)
          .patientAccountId(savedPatientAccount.getId())
          .isCompleted(false)
          .build());
      savedPatientRegInfoDto = patientRegInfoService.updateRegistration(patientRegInfoDto, savedPatientAccount);
    }
    return savedPatientRegInfoDto;
  }

  private PatientAccountDto getPatientAccountByEmailOrMobileAndPassword(PatientAccountDto patientAccountDto, PatientAccountRequestDto patientAccountRequestDto) {
    Predicate predicate = patientAccountPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    PatientAccount patientAccount = query.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();
    if (Objects.nonNull(patientAccount) && passwordEncoder.matches(patientAccountRequestDto.getPassword(), patientAccount.getPassword())) {
      patientAccount.setOsType(patientAccountDto.getOsType());
      patientAccountRepository.save(patientAccount);
      return mapPatientDto(patientAccount, new PatientAccountDto());
    } else {
      return null;
    }
  }

  private PatientAccount getPatientAccountByMobile(PatientAccountDto patientAccountDto) {
    Predicate predicate = patientAccountWithMobilePredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    return query.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();
  }

  private PatientAccount getCompletePatientAccountBySearchParam(PatientAccountDto patientAccountDto) {
    Predicate predicate = patientAccountPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    return query.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();
  }

  private PatientAccount getPatientAccountBySearchParam(PatientAccountDto patientAccountDto) {
    Predicate predicate = patientAccountWithMobileAndEmailPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    return query.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();
  }

  private String generateOTP() {
    Random random = new Random();
    return String.format("%06d", random.nextInt(1000000));
  }

  private void validateMobileNumber(PatientAccountDto patientAccountDto) {
    Matcher matcher = pattern.matcher(patientAccountDto.getMobile());
    if (!matcher.matches()) {
      throw new NotFoundException("Invalid mobile number");
    }
  }

  private void sendOTPInAccount(String mobile, RegistrationTypeEnum registrationTypeEnumKey, PatientAccount patientAccount) {
    String otp = generateOTP();
    LocalDateTime now = LocalDateTime.now();
    LocalDateTime otpExpire = now.plusMinutes(otpConfiguration.getExpirationTime());
    patientAccount.setMobile(mobile);
    patientAccount.setOtp(otp);
    patientAccount.setOtpExpireTime(otpExpire);
    patientAccount.setOtpVerified(false);
    patientAccount.setRegistrationTypeEnumKey(registrationTypeEnumKey);
    patientAccountRepository.save(patientAccount);
    smsService.sendSms(mobile, otp, otpExpire.getMinute() - now.getMinute());
  }

  private void addPatientRegInfoIdsInPatientAccountDto(PatientAccountDto responsePatientAccountDto) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var patientRegInfoList = query
        .from(qPatientRegInfo)
        .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
        .where(qPatientRegInfo.patientAccountId.eq(responsePatientAccountDto.getId()))
        .fetch();
    List<String> patientIds = patientRegInfoList.stream()
        .map(patientRegInfo -> patientRegInfo.getId()).collect(Collectors.toList());
    Optional<PatientRegInfo> selfPatientRegInfo = patientRegInfoList.stream()
        .filter(patientRegInfo -> PatientRelationTypeEnum.SELF.equals(patientRegInfo.getPatientRelationTypeEnumKey())).findFirst();
    selfPatientRegInfo.ifPresent(patientRegInfo -> {
      responsePatientAccountDto.setPatientName(patientRegInfo.getPatientName());
      responsePatientAccountDto.setDob(getStringFromDate(patientRegInfo.getDob(), YYYY_MM_DD));
      responsePatientAccountDto.setGenderName(patientRegInfo.getGenderName());
    });
    responsePatientAccountDto.setPatientRegInfoId(patientIds);
  }

  private void addPatientRegInfoIdsByMobileNoInPatientAccountDto(String mobile, PatientAccountDto responsePatientAccountDto) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final JPAQuery<PatientRegInfo> query = new JPAQuery<>(entityManager);
    var patientRegInfoList = query
        .from(qPatientRegInfo)
        .where(qPatientRegInfo.phoneNumber.eq(mobile))
        .fetch();
    List<String> patientIds = patientRegInfoList.stream()
        .map(patientRegInfo -> patientRegInfo.getId()).collect(Collectors.toList());
    responsePatientAccountDto.setPatientRegInfoId(patientIds);
  }
}
