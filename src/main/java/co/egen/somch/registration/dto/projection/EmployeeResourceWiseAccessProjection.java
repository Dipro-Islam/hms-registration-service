package co.egen.somch.registration.dto.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class EmployeeResourceWiseAccessProjection {

  private String id;
  private String employeeId;
  private String employeeName;
  private String resourceEnumValue;
  private String resourceId;
  private String resourceName;
  private String resourceWiseAccessEnumValue;
  private Boolean isDefault;
  private Boolean enabled;


  @QueryProjection
  public EmployeeResourceWiseAccessProjection(String id, String employeeId, String employeeName,
                                              String resourceEnumValue, String resourceId, String resourceName,
                                              String resourceWiseAccessEnumValue, Boolean isDefault, Boolean enabled) {
    this.id = id;
    this.employeeId = employeeId;
    this.employeeName = employeeName;
    this.resourceEnumValue = resourceEnumValue;
    this.resourceId = resourceId;
    this.resourceName = resourceName;
    this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
    this.isDefault = isDefault;
    this.enabled = enabled;
  }

}
