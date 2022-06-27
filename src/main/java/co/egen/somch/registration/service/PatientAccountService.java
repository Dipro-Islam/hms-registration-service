package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoBasicDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoContactDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.NotFoundException;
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
import java.util.Objects;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static co.egen.somch.registration.service.predicate.PatientAccountPredicateService.patientAccountPredicateSearch;
import static co.egen.somch.registration.service.predicate.PatientRegInfoPredicateService.getPatientRegInfoSearchPredicateByPhoneAndEmail;
import static co.egen.somch.registration.service.transform.PatientRegInfoTransformService.mapPatientRegInfoDto;
import static co.egen.somch.registration.service.transform.PatientTransformService.mapPatient;
import static co.egen.somch.registration.service.transform.PatientTransformService.mapPatientDto;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientAccountService {

  public static final String MOBILE_CODE = "+88";
  private final PatientAccountRepository patientAccountRepository;
  private final PatientRegInfoService patientRegInfoService;
  private final EntityManager entityManager;
  private final PasswordEncoder passwordEncoder;
  private final Pattern pattern = Pattern.compile("^(?:\\+88)?(01[3-9]\\d{8})");

  @Transactional
  public PatientAccountDto savePatient(PatientAccountDto patientAccountDto) {
    validateMobileNumber(patientAccountDto);

    Predicate predicate = patientAccountPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> queryAcc = new JPAQuery<>(entityManager);
    PatientAccount savedPatientAccount = queryAcc.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();

    if (Objects.isNull(savedPatientAccount)) {
      PatientAccount patientAccount = mapPatient(new PatientAccount(), patientAccountDto);

      String encodedPassword = passwordEncoder.encode(patientAccountDto.getPassword());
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
      PatientRegInfoDto patientRegInfoDto = mapPatientRegInfoDto(patientRegInfo, new PatientRegInfoDto());
      patientRegInfoDto.setPatientAccountId(savedPatientAccount.getId());
      savedPatientRegInfoDto = patientRegInfoService.updateRegistration(patientRegInfoDto, savedPatientAccount);
    } else {
      savedPatientRegInfoDto = createPatientRegInfoDto(patientAccountDto, savedPatientAccount, savedPatientRegInfoDto);
    }
    return preparePatientAccountDto(savedPatientAccount, savedPatientRegInfoDto);
  }

//  public Page<PatientAccountDto> findAll() {
//    return patientAccountRepository.findAll(PageRequest.of(0, 10))
//        .map(obj -> new ModelMapper().map(obj, PatientAccountDto.class));
//  }
//
//  public void removePatient(String id) {
//    Optional<PatientAccount> userOptional = patientAccountRepository.findById(id);
//    if (userOptional.isPresent()) {
//      throw new NotFoundException(String.format("PatientAccount not found with id [%s]", id));
//    }
//    userOptional.ifPresent(user -> {
//      user.setEnabled(false);
//      patientAccountRepository.save(user);
//    });
//  }

  public PatientAccountDto login(PatientAccountDto patientAccountDto) {
    addedCodeInMobileNumber(patientAccountDto);
    return getPatientAccountByEmailOrMobileAndPassword(patientAccountDto);
  }

  public Boolean isPatientAccount(PatientAccountDto patientAccountDto) {
    addedCodeInMobileNumber(patientAccountDto);
    return Objects.nonNull(getPatientAccountBySearchParam(patientAccountDto));
  }

  public Boolean generateOTP(PatientAccountDto patientAccountDto) {
    addedCodeInMobileNumber(patientAccountDto);
    PatientAccount patientAccount = getPatientAccountBySearchParam(patientAccountDto);
    if (Objects.nonNull(patientAccount)) {
      String otp = generateOTP();
      LocalDateTime otpExpire = LocalDateTime.now().plusMinutes(5);
      patientAccount.setOtp(otp);
      patientAccount.setOtpExpireTime(otpExpire);
      patientAccount.setOtpVerified(false);
      patientAccountRepository.save(patientAccount);
      sendOTP(patientAccountDto.getMobile(), otp, otpExpire.getMinute());
      return true;
    }
    return false;
  }

  public Boolean verifyOTP(PatientAccountDto patientAccountDto) {
    addedCodeInMobileNumber(patientAccountDto);
    Predicate predicate = patientAccountPredicateSearch(patientAccountDto);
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

  public PatientAccountDto updatePassword(PatientAccountDto patientAccountDto) {
    validateMobileNumber(patientAccountDto);
    PatientAccount patientAccount = getPatientAccountBySearchParam(patientAccountDto);
    if (passwordEncoder.matches(patientAccountDto.getPassword(), patientAccount.getPassword())) {
      String encodedPassword = passwordEncoder.encode(patientAccountDto.getNewPassword());
      patientAccount.setPassword(encodedPassword);
      PatientAccount savedPatientAccount = patientAccountRepository.save(patientAccount);
      return mapPatientDto(savedPatientAccount, new PatientAccountDto());
    }
    return PatientAccountDto.builder().build();
  }

  public PatientAccountDto getPatientAccountById(String id) {
    PatientAccount patientAccount = getPatientAccountBySearchParam(PatientAccountDto.builder().id(id).build());
    return mapPatientDto(patientAccount, new PatientAccountDto());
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
    }
    return responsePatientAccountDto;
  }

  private PatientRegInfoDto createPatientRegInfoDto(PatientAccountDto patientAccountDto, PatientAccount savedPatientAccount, PatientRegInfoDto savedPatientRegInfoDto) {
    if (Objects.nonNull(patientAccountDto.getPatientName()) &&
        Objects.nonNull(patientAccountDto.getDob()) &&
        Objects.nonNull(patientAccountDto.getGenderId()) &&
        Objects.nonNull(patientAccountDto.getGenderName()) &&
        Objects.nonNull(patientAccountDto.getPatientTypeEnumKey()) &&
        Objects.nonNull(patientAccountDto.getPatientRelationTypeEnumKey()) &&
        Objects.nonNull(patientAccountDto.getRegistrationTypeEnumKey()) &&
        Objects.nonNull(patientAccountDto.getMobile()) &&
        Objects.nonNull(patientAccountDto.getEmail())) {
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

  private PatientAccountDto getPatientAccountByEmailOrMobileAndPassword(PatientAccountDto patientAccountDto) {
    Predicate predicate = patientAccountPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    PatientAccount patientAccount = query.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();
    if (passwordEncoder.matches(patientAccountDto.getPassword(), patientAccount.getPassword())) {
      patientAccount.setOsType(patientAccountDto.getOsType());
      patientAccountRepository.save(patientAccount);
      return mapPatientDto(patientAccount, new PatientAccountDto());
    } else {
      return null;
    }
  }

  private PatientAccount getPatientAccountBySearchParam(PatientAccountDto patientAccountDto) {
    Predicate predicate = patientAccountPredicateSearch(patientAccountDto);
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    return query.from(qPatientAccount)
        .where(predicate)
        .fetchFirst();
  }

  private String generateOTP() {
    Random random = new Random();
    return String.format("%04d", random.nextInt(10000));
  }

  private void sendOTP(String mobile, String otp, int minutes) {
    // todo sms send for otp
    log.info("send sms for otp");
  }

  private void validateMobileNumber(PatientAccountDto patientAccountDto) {
    addedCodeInMobileNumber(patientAccountDto);
    Matcher matcher = pattern.matcher(patientAccountDto.getMobile());
    if (!matcher.matches()) {
      throw new NotFoundException("Invalid mobile number");
    }
  }

  private void addedCodeInMobileNumber(PatientAccountDto patientAccountDto) {
    if (!patientAccountDto.getMobile().startsWith(MOBILE_CODE)) {
      patientAccountDto.setMobile(MOBILE_CODE + patientAccountDto.getMobile());
    }
  }
}
