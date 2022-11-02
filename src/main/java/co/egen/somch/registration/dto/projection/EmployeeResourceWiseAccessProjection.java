package co.egen.somch.registration.dto.projection;

import co.egen.somch.common.enums.registration_service.ResourceEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class EmployeeResourceWiseAccessProjection {

  private String id;
  private String employeeId;
  private String employeeName;
  private ResourceEnum resourceEnumKey;
  private String resourceEnumValue;
  private String resourceId;
  private String resourceName;
  private ResourceWiseAccessEnum resourceWiseAccessEnumKey;
  private String resourceWiseAccessEnumValue;
  private Boolean isDefault;
  private Boolean enabled;

  public EmployeeResourceWiseAccessProjection() {

  }


  @QueryProjection
  public EmployeeResourceWiseAccessProjection(String id, String employeeId,
                                              String employeeName,
                                              String resourceEnumValue,
                                              String resourceId,
                                              String resourceName,
                                              ResourceWiseAccessEnum resourceWiseAccessEnumKey,
                                              String resourceWiseAccessEnumValue,
                                              Boolean isDefault, Boolean enabled) {
    this.id = id;
    this.employeeId = employeeId;
    this.employeeName = employeeName;
    this.resourceEnumValue = resourceEnumValue;
    this.resourceId = resourceId;
    this.resourceName = resourceName;
    this.resourceWiseAccessEnumKey = resourceWiseAccessEnumKey;
    this.resourceWiseAccessEnumValue = resourceWiseAccessEnumValue;
    this.isDefault = isDefault;
    this.enabled = enabled;
  }

}
