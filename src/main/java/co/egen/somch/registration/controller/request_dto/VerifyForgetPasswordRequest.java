package co.egen.somch.registration.controller.request_dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class VerifyForgetPasswordRequest {

    @NotBlank
    private String email;
    @NotBlank
    private String code;
}
