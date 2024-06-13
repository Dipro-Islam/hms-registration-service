package co.egen.somch.registration.service.predicate;

import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.enums.registration_service.RegistrationTypeEnum;
import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.QPatientRegInfo;
import co.egen.somch.registration.service.enums.PatientCategoryEnum;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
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
        if (!StringUtils.isEmpty(searchDto.getId())) {
            builder.and(qPatientRegInfo.id.eq(searchDto.getId()));
        }
        if (null != searchDto.getIdList() && !searchDto.getIdList().isEmpty()) {
            builder.and(qPatientRegInfo.id.in(searchDto.getIdList()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
            builder.and(qPatientRegInfo.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
        }
        if (!StringUtils.isEmpty(searchDto.getDghsHealthId())) {
            builder.and(qPatientRegInfo.dghsHealthId.containsIgnoreCase(searchDto.getDghsHealthId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientAccountId())) {
            builder.and(qPatientRegInfo.patientAccountId.eq(searchDto.getPatientAccountId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPhone())) {
            builder.and(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchDto.getPhone()));
        }
        if (!StringUtils.isEmpty(searchDto.getBloodGroup())) {
            builder.and(qPatientRegInfo.bloodGroupName.eq(searchDto.getBloodGroup()));
        }
        if (!StringUtils.isEmpty(searchDto.getNid())) {
            builder.and(qPatientRegInfo.nationalId.containsIgnoreCase(searchDto.getNid()));
        }
        if (!StringUtils.isEmpty(searchDto.getDob())) {
            builder.and(qPatientRegInfo.dob.eq(LocalDate.parse(searchDto.getDob())));
        }
        if (Objects.nonNull(searchDto.getRegistrationTypeEnumKey())) {
            builder.and(qPatientRegInfo.registrationTypeEnumKey.stringValue().containsIgnoreCase(searchDto.getRegistrationTypeEnumKey().name()));
        }
        if (Objects.nonNull(searchDto.getPatientTypeEnumKey())) {
            builder.and(qPatientRegInfo.patientTypeEnumKey.eq(searchDto.getPatientTypeEnumKey()));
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
        if(StringUtils.isNotEmpty(searchDto.getPatientRegistrationStatus())
            && searchDto.getPatientRegistrationStatus().equalsIgnoreCase("pending")) {
            builder.and(qPatientRegInfo.privilegedPatientApproved.isNull());
        }
        if(StringUtils.isNotEmpty(searchDto.getPatientRegistrationStatus())
            && searchDto.getPatientRegistrationStatus().equalsIgnoreCase("approved")) {
            builder.and(qPatientRegInfo.privilegedPatientApproved.eq(Boolean.TRUE));
        }
        if(StringUtils.isNotEmpty(searchDto.getPatientRegistrationStatus())
            && searchDto.getPatientRegistrationStatus().equalsIgnoreCase("rejected")) {
            builder.and(qPatientRegInfo.privilegedPatientApproved.eq(Boolean.FALSE));
        }
        if(StringUtils.isNotEmpty(searchDto.getPatientRegistrationStatus())) {
            builder.and(qPatientRegInfo.patientTypeEnumKey.ne(PatientTypeEnum.GENERAL));
        }

        //builder.and(qPatientRegInfo.enabled.eq(true));

        BooleanBuilder orBuilder = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
            String searchTerm = searchDto.getSearchTerm().trim();
            orBuilder.or(qPatientRegInfo.registrationDate.stringValue().containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientRegId.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientName.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.bloodGroupName.likeIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.nationalId.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.genderName.likeIgnoreCase(searchTerm));
            if(isGivenStringValidDate(searchTerm)) {
                orBuilder.or(qPatientRegInfo.dob.eq(LocalDate
                    .parse(getDateString(searchTerm), DateTimeFormatter.ofPattern("dd/MM/yyyy"))));
            } else {
                orBuilder.or(qPatientRegInfo.dob.stringValue().containsIgnoreCase(searchTerm));
            }
            orBuilder.or(qPatientRegInfo.registrationTypeEnumKey.stringValue().containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.registrationTypeEnumValue.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientTypeEnumKey.stringValue().containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.patientTypeEnumValue.containsIgnoreCase(searchTerm));
            orBuilder.or(qPatientRegInfo.govtIdType.containsIgnoreCase(searchTerm));
        }
        return builder.and(orBuilder);
    }

    public static boolean isGivenStringValidDate(String dateStr) {
        // 12/02/2023
        String regex = "^(0?[1-9]|[12]\\d|3[01])/(0?[1-9]|1[0-2])/(\\d{4})$";
        return dateStr.matches(regex);
    }

    public static String getDateString(String dateStr) {
        String var1 [] = dateStr.split("/");
        return new StringBuilder()
            .append(StringUtils.leftPad(var1[0],2, "0"))
            .append("/")
            .append(StringUtils.leftPad(var1[1],2, "0"))
            .append("/")
            .append(var1[2])
            .toString();
    }


    public static Predicate getPatientRegInfoSearchPredicateByIdOrPatientRegId(PatientRegistrationSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getId())) {
            builder.and(qPatientRegInfo.id.eq(searchDto.getId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
            builder.and(qPatientRegInfo.patientRegId.eq(searchDto.getPatientRegId()));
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

        builder.and(qPatientRegInfo.registrationTypeEnumKey.eq(RegistrationTypeEnum.EMERGENCY));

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
