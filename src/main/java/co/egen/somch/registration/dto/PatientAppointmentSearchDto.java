package co.egen.somch.registration.dto;

import co.egen.somch.registration.enums.AppointmentStatusEnum;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class PatientAppointmentSearchDto {

    private String startDate;
    private String endDate;
    private String registrationNo;
    private Long departmentId;
    private String departmentName;
    private String mobile;
    private Integer status = AppointmentStatusEnum.PENDING.getValue();
    private String searchTerm;
    private int page = 0;
    private int size = 10;

}
