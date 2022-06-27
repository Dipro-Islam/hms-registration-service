package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.dto.registration_service.PatientAccountDto;
import co.egen.somch.registration.entity.QPatientAccount;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PatientAccountPredicateService {
  private final static QPatientAccount account = QPatientAccount.patientAccount;

  public static Predicate patientAccountPredicateSearch(PatientAccountDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(account.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getMobile())) {
      builder.and(account.mobile.eq(searchDto.getMobile()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmail())) {
      builder.and(account.email.eq(searchDto.getEmail()));
    }

    builder.and(account.isExist.eq(true));
    builder.and(account.enabled.eq(true));
    return builder;
  }

  public static Predicate incompletePatientAccountPredicateSearch(PatientAccountDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getMobile())) {
      builder.and(account.mobile.eq(searchDto.getMobile()));
    }
    if (!StringUtils.isEmpty(searchDto.getEmail())) {
      builder.and(account.email.eq(searchDto.getEmail()));
    }
    builder.and(account.isExist.eq(false));
    builder.and(account.enabled.eq(true));
    return builder;
  }

  public static Predicate patientAccountWithMobilePredicateSearch(PatientAccountDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getMobile())) {
      builder.and(account.mobile.eq(searchDto.getMobile()));
    }

    builder.and(account.enabled.eq(true));
    return builder;
  }

  public static Predicate patientAccountWithMobileAndOTPPredicateSearch(PatientAccountDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getMobile())) {
      builder.and(account.mobile.eq(searchDto.getMobile()));
    }
    if (!StringUtils.isEmpty(searchDto.getOtp())) {
      builder.and(account.otp.eq(searchDto.getOtp()));
    }

    builder.and(account.enabled.eq(true));
    return builder;
  }

}
