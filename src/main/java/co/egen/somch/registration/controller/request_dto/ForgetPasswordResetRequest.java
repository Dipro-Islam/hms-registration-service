package co.egen.somch.registration.controller.request_dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ForgetPasswordResetRequest {

    @NotBlank
    private String email;
}
