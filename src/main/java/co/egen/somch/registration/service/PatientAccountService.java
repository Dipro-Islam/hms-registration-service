package co.egen.somch.registration.service;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.common.dto.registration_service.PatientAccountRequestDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentPatientAccountProvider;
import co.egen.somch.registration.config.app_config.OtpConfiguration;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.PatientAccount;
import co.egen.somch.registration.entity.PatientRegInfo;
import co.egen.somch.registration.entity.QPatientAccount;
import co.egen.somch.registration.entity.QPatientRegInfo;
import co.egen.somch.registration.repository.PatientAccountRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
  private final SmsService smsService;
  private final OtpConfiguration otpConfiguration;
  private final CurrentPatientAccountProvider currentPatientAccountProvider;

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
      String encodedPassword = passwordEncoder.encode(patientAccountRequestDto.getPassword());
      patientAccount.setPassword(encodedPassword);

      savedPatientAccount = patientAccountRepository.save(patientAccount);
    } else {
      PatientAccount patientAccount = mapPatient(new PatientAccount(), patientAccountRequestDto);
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

  public Boolean isPatientAccountExist(PatientAccountDto patientAccountDto) {
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(patientAccountDto.getMobile())) {
      builder.and(qPatientAccount.mobile.eq(patientAccountDto.getMobile()));
    }
    if (!StringUtils.isEmpty(patientAccountDto.getEmail())) {
      builder.and(qPatientAccount.email.eq(patientAccountDto.getEmail()));
    }
    builder.and(qPatientAccount.enabled.eq(true));
    builder.and(qPatientAccount.otpVerified.eq(true));
    PatientAccount patientAccount = query.from(qPatientAccount)
      .where( builder)
      .fetchFirst();
    return Objects.nonNull(patientAccount);
  }

  @Transactional
  public Boolean sendOTP(PatientAccountDto patientAccountDto) {
    validateMobileNumber(patientAccountDto);
    PatientAccount patientAccount = getPatientAccountByMobile(patientAccountDto);
    if (Objects.nonNull(patientAccount)) {
      sendOTPInAccount(patientAccountDto.getMobile(), patientAccountDto.getRegistrationTypeEnumKey(), patientAccount);
    } else {
      sendOTPInAccount(patientAccountDto.getMobile(), patientAccountDto.getRegistrationTypeEnumKey(), PatientAccount.builder()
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



  public PatientAccountDto getPatientAccountById(String id) {
    PatientAccountDto patientAccountDto = new PatientAccountDto();
    patientAccountDto.setId(id);
    PatientAccount patientAccount = getCompletePatientAccountBySearchParam(patientAccountDto);
    if (Objects.nonNull(patientAccount)) {
      PatientAccountDto responsePatientAccountDto = mapPatientDto(patientAccount, new PatientAccountDto());
      addPatientRegInfoIdsInPatientAccountDto(responsePatientAccountDto);
      return responsePatientAccountDto;
    }
    throw new UserInformException("data not found");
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



  private String generateOTP() {
    Random random = new Random();
    return String.format("%06d", random.nextInt(1000000));
  }

  private void validateMobileNumber(PatientAccountDto patientAccountDto) {
    Matcher matcher = pattern.matcher(patientAccountDto.getMobile());
    if (!matcher.matches()) {
      throw new UserInformException("Invalid mobile number");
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
    patientAccount.setCreatedBy("anonymous");

    patientAccountRepository.save(patientAccount);
    smsService.sendSms(mobile, otp, otpExpire.getMinute() - now.getMinute());
  }

  private void addPatientRegInfoIdsInPatientAccountDto(PatientAccountDto responsePatientAccountDto) {
    final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    var patientRegInfoList = new JPAQuery<PatientRegInfo>(entityManager)
      .from(qPatientRegInfo)
      .leftJoin(qPatientRegInfo.patientAccount, qPatientAccount).fetchJoin()
      .where(qPatientRegInfo.patientAccountId.eq(responsePatientAccountDto.getId()))
      .fetch();
    Optional<PatientRegInfo> selfPatientRegInfo = patientRegInfoList.stream()
      .filter(patientRegInfo -> PatientRelationTypeEnum.SELF.equals(patientRegInfo.getPatientRelationTypeEnumKey())).findFirst();
    selfPatientRegInfo.ifPresent(patientRegInfo -> {
      responsePatientAccountDto.setPatientName(patientRegInfo.getPatientName());
      responsePatientAccountDto.setDob(getStringFromDate(patientRegInfo.getDob(), YYYY_MM_DD));
      responsePatientAccountDto.setGenderName(patientRegInfo.getGenderName());
    });
  }

  public PatientAccountDto forgetPasswordUpdate(PatientAccountRequestDto patientAccountRequestDto) {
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
    throw new UserInformException("Please verify OTP or OTP is already expired");
  }

  //update password of current patient account
  @Transactional
  public PatientAccountDto updatePassword(PatientAccountRequestDto patientAccountRequestDto) {
    //PatientAccountDto patientAccountDto = mapPatientAccountDto(patientAccountRequestDto);
    //validateMobileNumber(patientAccountDto);
    System.out.println(patientAccountRequestDto.getPassword());
    System.out.println(patientAccountRequestDto.getNewPassword());
    System.out.println(currentPatientAccountProvider.getCurrentPatientAccount().getId());
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    PatientAccount patientAccount = query.from(qPatientAccount)
      .where(qPatientAccount.id.eq(currentPatientAccountProvider.getCurrentPatientAccount().getId()))
      .fetchFirst();

    if (Objects.nonNull(patientAccount) && passwordEncoder.matches(patientAccountRequestDto.getPassword(), patientAccount.getPassword())) {
      String encodedPassword = passwordEncoder.encode(patientAccountRequestDto.getNewPassword());
      patientAccount.setPassword(encodedPassword);
      PatientAccount savedPatientAccount = patientAccountRepository.save(patientAccount);
      PatientAccountDto responsePatientAccountDto = mapPatientDto(savedPatientAccount, new PatientAccountDto());
      addPatientRegInfoIdsInPatientAccountDto(responsePatientAccountDto);
      return responsePatientAccountDto;
    }
    throw new UserInformException("data not found");
  }

}
