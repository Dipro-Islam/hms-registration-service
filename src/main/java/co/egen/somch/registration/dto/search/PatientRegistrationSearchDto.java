package co.egen.somch.registration.dto.search;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientRegistrationSearchDto {

    private LocalDate startDate;
    private LocalDate endDate;
    private String registrationNo;
    private String phone;
    private String bloodGroup;
    private String nid;
    private String searchTerm;
    private int page = 0;
    private int size = 10;
}
