package co.egen.somch.registration.controller.request_dto;


import co.egen.somch.common.enums.registration_service.PatientRelationTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientRelationshipRequestDto {

    private String patientAccountId;
    private String patientRegInfoId;
    private String phoneNumber;
    @Enumerated(EnumType.STRING)
    private PatientRelationTypeEnum patientRelationTypeEnumKey;

    private String patientRelationTypeEnumValue;

}
