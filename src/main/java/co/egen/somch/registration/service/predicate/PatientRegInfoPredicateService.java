package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.QPatientRegInfo;
import co.egen.somch.registration.service.enums.PatientCategoryEnum;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;
import java.util.Optional;

public class PatientRegInfoPredicateService {

    private static final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;

    public static Predicate getPatientRegInfoSearchPredicate(PatientRegistrationSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();
        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getStartDate(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getEndDate(), LocalTime.MAX);
            builder.and(qPatientRegInfo.registrationDate.between(startOfDay, endOfDay));
        }
        if (!StringUtils.isEmpty(searchDto.getId())) {
            builder.and(qPatientRegInfo.id.eq(searchDto.getId()));
        }
        if (null != searchDto.getIdList() && !searchDto.getIdList().isEmpty()) {
            builder.and(qPatientRegInfo.id.in(searchDto.getIdList()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
            builder.and(qPatientRegInfo.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientAccountId())) {
            builder.and(qPatientRegInfo.patientAccountId.eq(searchDto.getPatientAccountId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPhone())) {
            builder.and(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchDto.getPhone()));
        }
        if (!StringUtils.isEmpty(searchDto.getBloodGroup())) {
            builder.and(qPatientRegInfo.bloodGroupName.containsIgnoreCase(searchDto.getBloodGroup()));
        }
        if (!StringUtils.isEmpty(searchDto.getNid())) {
            builder.and(qPatientRegInfo.nationalId.containsIgnoreCase(searchDto.getNid()));
        }
        if (!StringUtils.isEmpty(searchDto.getDob())) {
            builder.and(qPatientRegInfo.dob.stringValue().containsIgnoreCase(searchDto.getDob()));
        }
        if (Objects.nonNull(searchDto.getRegistrationTypeEnumKey())) {
            builder.and(qPatientRegInfo.registrationTypeEnumKey.stringValue().containsIgnoreCase(searchDto.getRegistrationTypeEnumKey().name()));
        }
        if (Objects.nonNull(searchDto.getPatientTypeEnumKey())) {
            builder.and(qPatientRegInfo.patientTypeEnumKey.stringValue().containsIgnoreCase(searchDto.getPatientTypeEnumKey().name()));
        }
        if (null != searchDto.getPatientRegIdList() && !searchDto.getPatientRegIdList().isEmpty()) {
            builder.and(qPatientRegInfo.patientRegId.in(searchDto.getPatientRegIdList()));
        }
        if (null != searchDto.getPatientTypeEnumKeyList() && !searchDto.getPatientTypeEnumKeyList().isEmpty()) {
            builder.and(qPatientRegInfo.patientTypeEnumKey.in(searchDto.getPatientTypeEnumKeyList()));
        }
        if (null != searchDto.getPrivilegePatientTypeList() && !searchDto.getPrivilegePatientTypeList().isEmpty()) {
            builder.and(qPatientRegInfo.patientTypeEnumKey.notIn(searchDto.getPrivilegePatientTypeList()));
        }
        if(Optional.ofNullable(searchDto.getIsJhonDoe()).isPresent()) {
            builder.and(qPatientRegInfo.isJhonDoe.eq(searchDto.getIsJhonDoe()));
        }

        //builder.and(qPatientRegInfo.enabled.eq(true));

        BooleanBuilder orBuilder = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
            String searchTerm = searchDto.getSearchTerm();
            orBuilder.or(qPatientRegInfo.registrationDate.stringValue().containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientRegId.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientName.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.bloodGroupName.likeIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.nationalId.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.genderName.likeIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.dob.stringValue().containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.registrationTypeEnumKey.stringValue().containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.registrationTypeEnumValue.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientTypeEnumKey.stringValue().containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientTypeEnumValue.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.govtIdType.containsIgnoreCase(searchTerm));
        }
        return builder.and(orBuilder);
    }


    public static Predicate getPatientRegInfoSearchPredicateByIdOrPatientRegId(PatientRegistrationSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
            builder.and(qPatientRegInfo.patientRegId.eq(searchDto.getPatientRegId()));
        }
        if (!StringUtils.isEmpty(searchDto.getId())) {
            builder.and(qPatientRegInfo.id.eq(searchDto.getId()));
        }
        return builder;
    }

    public static Predicate getPatientRegInfoSearchPredicateByPhoneAndEmail(PatientRegistrationSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchDto.getPhone())) {
            builder.and(qPatientRegInfo.phoneNumber.eq(searchDto.getPhone()));
        }
        if (!StringUtils.isEmpty(searchDto.getEmail())) {
            builder.and(qPatientRegInfo.email.eq(searchDto.getEmail()));
        }
        return builder;
    }

    public static Predicate printEmergencyRegisteredPatientList(PatientRegistrationSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();

        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getStartDate(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getEndDate(), LocalTime.MAX);
            builder.and(qPatientRegInfo.registrationDate.between(startOfDay, endOfDay));
        }

        if(Objects.nonNull(searchDto.getPatientCategory()) && searchDto.getPatientCategory().equals(PatientCategoryEnum.IDENTIFIED)) {
            builder.and(qPatientRegInfo.isJhonDoe.eq(Boolean.FALSE));
        }
        if(Objects.nonNull(searchDto.getPatientCategory()) && searchDto.getPatientCategory().equals(PatientCategoryEnum.JOHN_DOE)) {
            builder.and(qPatientRegInfo.isJhonDoe.eq(Boolean.TRUE));
        }

        return builder;
    }

    public static Predicate getPatientRegInfoSearchPredicateByPhoneOrPatientAccount(PatientRegistrationSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getPhone())) {
            builder.and(qPatientRegInfo.phoneNumber.eq(searchDto.getPhone()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientAccountId())) {
            builder.or(qPatientRegInfo.patientAccountId.eq(searchDto.getPatientAccountId()));
        }
        return builder;
    }
}
