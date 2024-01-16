package co.egen.somch.registration.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class TotalRegistrationResponse {

  private LocalDate startDate;
  private String startDateFormatted;
  private LocalDate endDate;
  private String endDateFormatted;
  private Integer totalRegistration;
}
