package co.egen.somch.registration.dto;

import co.egen.somch.registration.enums.PatientRelationTypeEnum;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoEmergencyContactDto {

    private String contactName;
    private String phoneNumber;
    private PatientRelationTypeEnum emergencyContractRelationshipEnumKey;
    private PatientRelationTypeEnum emergencyContractRelationshipEnumValue;
    private String address;
}
