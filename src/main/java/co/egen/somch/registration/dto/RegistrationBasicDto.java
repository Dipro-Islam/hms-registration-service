package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.*;
import java.math.BigInteger;
import java.time.LocalDate;

@Getter
@Setter
@ToString
public class RegistrationBasicDto {

    @NotBlank(message = "patient name must not be blank")
    @Size(min=2, message = "must be greater then 2 letter")
    private String patientName;
    private String patientUid;

    @NotBlank(message = "date of birth must not be blank")
    @Pattern(regexp="^\\d{4}-\\d{2}-\\d{2}$",
        message = "date of birth must be in format yyyy-MM-dd")
    private String dob;

    @NotNull(message = "age must be null")
    @Min(value = 0, message = "can not be less then zero")
    @Max(value = 150, message = "can not be greater then 150")
    private Integer age;
    @NotBlank(message = "gender id must not be blank")
    private String genderId;
    @NotBlank(message = "gender name must not be blank")
    private String genderName;

    private String bloodGroup;

    private String nationalId;

    private String maritalStatus;

    private String registrationType;

    private LocalDate registrationDate;

    private String departmentId;
    private String departmentName;

    private BigInteger profileImageFileId;

}
