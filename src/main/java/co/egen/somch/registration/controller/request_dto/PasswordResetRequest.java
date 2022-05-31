package co.egen.somch.registration.controller.request_dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class PasswordResetRequest {
    @NotBlank
    private String email;
    @NotBlank
    private String newPassword;
    @NotBlank
    private String newPasswordConfirm;
}
