package co.egen.somch.registration.controller.request_dto;

import lombok.*;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class ForgetPasswordResetRequest {

    @NotBlank
    private String email;
}
