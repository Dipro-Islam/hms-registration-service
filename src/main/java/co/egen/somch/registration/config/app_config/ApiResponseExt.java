package co.egen.somch.registration.config.app_config;

import co.egen.somch.common.model.ApiResponse;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ApiResponseExt<T> extends ApiResponse<T> {

  private String androidAppLocation;
  private String iosAppLocation;

  public ApiResponseExt(T data,
                        String apiResponseCode,
                        Integer httpStatusCode,
                        Boolean status,
                        String message,
                        String androidAppLocation,
                        String iosAppLocation) {
    super(data, apiResponseCode, httpStatusCode, status, message);
    this.androidAppLocation = androidAppLocation;
    this.iosAppLocation = iosAppLocation;
  }

}
