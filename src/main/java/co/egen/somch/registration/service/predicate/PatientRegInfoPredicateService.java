package co.egen.somch.registration.service.predicate;

import co.egen.somch.registration.controller.request_dto.PatientRegistrationSearchDto;
import co.egen.somch.registration.entity.QDepartment;
import co.egen.somch.registration.entity.QPatientRegInfo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PatientRegInfoPredicateService {
	
	private static final QPatientRegInfo qPatientRegInfo = QPatientRegInfo.patientRegInfo;
	
	public static Predicate getPatientRegInfoSearchPredicate (PatientRegistrationSearchDto searchDto) {
		
		BooleanBuilder builder = new BooleanBuilder();
		
		if(Objects.nonNull(searchDto.getStartDate()) &&
			Objects.nonNull(searchDto.getEndDate())) {
			builder.and(qPatientRegInfo.registrationDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
		}
		if(!StringUtils.isEmpty(searchDto.getRegistrationNo())) {
			builder.and(qPatientRegInfo.patientRegId.containsIgnoreCase(searchDto.getRegistrationNo()));
		}
		if(!StringUtils.isEmpty(searchDto.getPhone())) {
			builder.and(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchDto.getPhone()));
		}
		if(!StringUtils.isEmpty(searchDto.getBloodGroup())) {
			builder.and(qPatientRegInfo.bloodGroupName.containsIgnoreCase(searchDto.getBloodGroup()));
		}
		if(!StringUtils.isEmpty(searchDto.getNid())) {
			builder.and(qPatientRegInfo.nationalId.containsIgnoreCase(searchDto.getNid()));
		}
		
		BooleanBuilder orBuilder = new BooleanBuilder();
		if(!StringUtils.isEmpty(searchDto.getSearchTerm())) {
			String searchTerm = searchDto.getSearchTerm();
			orBuilder.or(qPatientRegInfo.registrationDate.stringValue().containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.patientRegId.containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.patientName.containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.bloodGroupName.containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.nationalId.containsIgnoreCase(searchTerm));
		}
		return builder.and(orBuilder);
	}
	
	private final static QDepartment qDepartment = QDepartment.department;
	
	public static Predicate patientRegistrationInfoSearch (PatientRegistrationSearchDto searchDto) {
		
		BooleanBuilder builder = new BooleanBuilder();
		
		if(Objects.nonNull(searchDto.getStartDate()) &&
			Objects.nonNull(searchDto.getEndDate())) {
			builder.and(qPatientRegInfo.registrationDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
		}
		if(!StringUtils.isEmpty(searchDto.getRegistrationNo())) {
			builder.and(qPatientRegInfo.patientRegId.containsIgnoreCase(searchDto.getRegistrationNo()));
		}
		if(!StringUtils.isEmpty(searchDto.getPhone())) {
			builder.and(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchDto.getPhone()));
		}
		if(!StringUtils.isEmpty(searchDto.getBloodGroup())) {
			builder.and(qPatientRegInfo.bloodGroupName.containsIgnoreCase(searchDto.getBloodGroup()));
		}
		if(!StringUtils.isEmpty(searchDto.getNid())) {
			builder.and(qPatientRegInfo.nationalId.containsIgnoreCase(searchDto.getNid()));
		}
		
		BooleanBuilder orBuilder = new BooleanBuilder();
		if(!StringUtils.isEmpty(searchDto.getSearchTerm())) {
			String searchTerm = searchDto.getSearchTerm();
			orBuilder.or(qPatientRegInfo.registrationDate.stringValue().containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.patientRegId.containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.phoneNumber.containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.bloodGroupName.containsIgnoreCase(searchTerm));
			orBuilder.or(qPatientRegInfo.nationalId.containsIgnoreCase(searchTerm));
		}
		return builder.and(orBuilder);
	}
	
}
