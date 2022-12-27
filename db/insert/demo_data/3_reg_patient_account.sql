INSERT INTO reg_patient_account (id, created_by, created_at, enabled, email, mobile, os_type, otp, otp_expire_time, otp_no, otp_verified,
password, registration_type_enum_key)
VALUES
('patient-account-0', 'system-generated', NOW(), true,'email', '01798098365', null, null, null, null, null, '$2a$10$Md.Mf/GLXukiyWOU8Kjs5uN2WiOTdXV6KcfoL/P4d9LjWVFbilNue', 'WEB_PORTAL'),
('patient-account-1', 'system-generated', NOW(), true,'email', '01798098098', null, null, null, null, null, '$2a$10$Md.Mf/GLXukiyWOU8Kjs5uN2WiOTdXV6KcfoL/P4d9LjWVFbilNue', 'WEB_PORTAL');