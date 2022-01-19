package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class RegistrationEmergencyContactDto {

    private String contactName;
    private String phoneNumber;
    private String relationship;
    private String address;
}
