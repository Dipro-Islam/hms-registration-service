INSERT INTO reg_api_info (id, method, uri, module_enum_key) VALUES
('post_/api/v1/opd/appointment', 'post', '/api/v1/opd/appointment', 'OPD'),
('put_/api/v1/opd/appointment/updateStatus', 'put', '/api/v1/opd/appointment/updateStatus', 'OPD'),
('post_/api/v1/opd/appointment/search', 'post', '/api/v1/opd/appointment/search', 'OPD'),
('post_/api/v1/opd/appointment/patient/search', 'post', '/api/v1/opd/appointment/patient/search', 'OPD'),
('post_/api/v1/opd/appointment/search/currentEmployee', 'post', '/api/v1/opd/appointment/search/currentEmployee', 'OPD'),
('get_/api/v1/opd/appointment/appointmentRoomSummery/department', 'get', '/api/v1/opd/appointment/appointmentRoomSummery/department', 'OPD'),
('post_/api/v1/opd/appointment/download-department-serial-slip', 'post', '/api/v1/opd/appointment/download-department-serial-slip', 'OPD'),
('post_/api/v1/opd/appointment/download-ticket-appointment-slip', 'post', '/api/v1/opd/appointment/download-ticket-appointment-slip', 'OPD'),
('post_/api/v1/opd/appointment/download-emergency-department-serial-slip', 'post', '/api/v1/opd/appointment/download-emergency-department-serial-slip', 'OPD'),
('post_/api/v1/opd/appointment/download-ticket-appointment-slip-privileged', 'post', '/api/v1/opd/appointment/download-ticket-appointment-slip-privileged', 'OPD'),
('post_/api/v1/opd/appointment/download-daily-patient-list', 'post', '/api/v1/opd/appointment/download-daily-patient-list', 'OPD'),

('post_/api/v1/opd/appointment-queue/search', 'post', '/api/v1/opd/appointment-queue/search', 'OPD'),

('post_/api/v1/opd/appointment-report/generate-ticket-appointment-detail-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-appointment-detail-report', 'OPD'),
('post_/api/v1/opd/appointment-report/generate-ticket-collection-summary-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-collection-summary-report', 'OPD'),
('post_/api/v1/opd/appointment-report/generate-ticket-appointment-summary-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-appointment-summary-report', 'OPD'),
('post_/api/v1/opd/appointment-report/generate-ticket-collection-detail-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-collection-detail-report', 'OPD'),
('post_/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-detail-report', 'post', '/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-detail-report', 'OPD'),
('post_/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-summary-report', 'post', '/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-summary-report', 'OPD'),
('post_/api/v1/opd/appointment-report/print-emergency-ticket-collection-detail-report', 'post', '/api/v1/opd/appointment-report/print-emergency-ticket-collection-detail-report', 'OPD'),

('post_/api/v1/opd/doctor-desk', 'post', '/api/v1/opd/doctor-desk', 'OPD'),

('post_/api/v1/opd/doctor-queue-display', 'post', '/api/v1/opd/doctor-queue-display', 'OPD'),
('put_/api/v1/opd/doctor-queue-display', 'put', '/api/v1/opd/doctor-queue-display', 'OPD'),
('post_/api/v1/opd/doctor-queue-display/search', 'post', '/api/v1/opd/doctor-queue-display/search', 'OPD'),

('post_/api/v1/opd/queue-display', 'post', '/api/v1/opd/queue-display', 'OPD'),

('post_/api/v1/opd/favorite-investigation', 'post', '/api/v1/opd/favorite-investigation', 'OPD'),
('post_/api/v1/opd/favorite-investigation/search', 'post', '/api/v1/opd/favorite-investigation/search', 'OPD'),
('delete_/api/v1/opd/favorite-investigation', 'delete', '/api/v1/opd/favorite-investigation', 'OPD'),

('post_/api/v1/opd/favorite-therapy', 'post', '/api/v1/opd/favorite-therapy', 'OPD'),
('delete_/api/v1/opd/favorite-therapy', 'delete', '/api/v1/opd/favorite-therapy', 'OPD'),
('post_/api/v1/opd/favorite-therapy/search', 'post', '/api/v1/opd/favorite-therapy/search', 'OPD'),

('post_/api/v1/opd/favorite-treatment', 'post', '/api/v1/opd/favorite-treatment', 'OPD'),
('delete_/api/v1/opd/favorite-treatment', 'delete', '/api/v1/opd/favorite-treatment', 'OPD'),
('post_/api/v1/opd/favorite-treatment/search', 'post', '/api/v1/opd/favorite-treatment/search', 'OPD'),

('get_/api/v1/opd/lookup-enum', 'get', '/api/v1/opd/lookup-enum', 'OPD'),

('post_/api/v1/opd/opd-favorite', 'post', '/api/v1/opd/opd-favorite', 'OPD'),
('post_/api/v1/opd/opd-favorite/byEnumKeyList', 'post', '/api/v1/opd/opd-favorite/byEnumKeyList', 'OPD'),
('post_/api/v1/opd/opd-favorite/search', 'post', '/api/v1/opd/opd-favorite/search', 'OPD'),
('delete_/api/v1/opd/opd-favorite', 'delete', '/api/v1/opd/opd-favorite', 'OPD'),

('post_/api/v1/opd/lookup-detail', 'post', '/api/v1/opd/lookup-detail', 'OPD'),
('put_/api/v1/opd/lookup-detail', 'put', '/api/v1/opd/lookup-detail', 'OPD'),
('delete_/api/v1/opd/lookup-detail', 'delete', '/api/v1/opd/lookup-detail', 'OPD'),
('post_/api/v1/opd/lookup-detail/byEnumKeyList', 'post', '/api/v1/opd/lookup-detail/byEnumKeyList', 'OPD'),
('post_/api/v1/opd/lookup-detail/search', 'post', '/api/v1/opd/lookup-detail/search', 'OPD'),

('post_/api/v1/opd/prescription-advice/search', 'post', '/api/v1/opd/prescription-advice/search', 'OPD'),

('post_/api/v1/opd/prescription-allergy/search', 'post', '/api/v1/opd/prescription-allergy/search', 'OPD'),

('post_/api/v1/opd/prescription-chief-complaint/search', 'post', '/api/v1/opd/prescription-chief-complaint/search', 'OPD'),

('post_/api/v1/opd/prescription-chronic-disease/search', 'post', '/api/v1/opd/prescription-chronic-disease/search', 'OPD'),

('post_/api/v1/opd/prescription', 'post', '/api/v1/opd/prescription', 'OPD'),
('put_/api/v1/opd/prescription/update', 'put', '/api/v1/opd/prescription/update', 'OPD'),
('delete_/api/v1/opd/prescription', 'delete', '/api/v1/opd/prescription', 'OPD'),
('post_/api/v1/opd/prescription/search', 'post', '/api/v1/opd/prescription/search', 'OPD'),
('post_/api/v1/opd/prescription/findOne', 'post', '/api/v1/opd/prescription/findOne', 'OPD'),
('post_/api/v1/opd/prescription/findOne-for-discharge"', 'post', '/api/v1/opd/prescription/findOne-for-discharge"', 'OPD'),
('post_/api/v1/opd/prescription/findOne/PrescribeByAnyone', 'post', '/api/v1/opd/prescription/findOne/PrescribeByAnyone', 'OPD'),
('post_/api/v1/opd/prescription/findOne/by-patient', 'post', '/api/v1/opd/prescription/findOne/by-patient', 'OPD'),
('post_/api/v1/opd/prescription/search-with-eye', 'post', '/api/v1/opd/prescription/search-with-eye', 'OPD'),
('post_/api/v1/opd/prescription/search-with-dental-clinical-finding', 'post', '/api/v1/opd/prescription/search-with-dental-clinical-finding', 'OPD'),
('post_/api/v1/opd/prescription/search-with-dental-treatment-plan', 'post', '/api/v1/opd/prescription/search-with-dental-treatment-plan', 'OPD'),
('post_/api/v1/opd/prescription/search-with-prescription-treatment', 'post', '/api/v1/opd/prescription/search-with-prescription-treatment', 'OPD'),

('post_/api/v1/opd/prescription-dental-treatment-plan/search', 'post', '/api/v1/opd/prescription-dental-treatment-plan/search', 'OPD'),

('post_/api/v1/opd/prescription-diagnosis/search', 'post', '/api/v1/opd/prescription-diagnosis/search', 'OPD'),

('post_/api/v1/opd/prescription-investigation/search', 'post', '/api/v1/opd/prescription-investigation/search', 'OPD'),

('post_/api/v1/opd/prescription-medical-history/search', 'post', '/api/v1/opd/prescription-medical-history/search', 'OPD'),

('post_/api/v1/opd/prescription-past-history/search', 'post', '/api/v1/opd/prescription-past-history/search', 'OPD'),

('post_/api/v1/opd/prescription-procedure/search', 'post', '/api/v1/opd/prescription-procedure/search', 'OPD'),

('get_/api/v1/opd/prescription-report/print-general-prescription', 'get', '/api/v1/opd/prescription-report/print-general-prescription', 'OPD'),
('get_/api/v1/opd/prescription-report/print-emergency-prescription', 'get', '/api/v1/opd/prescription-report/print-emergency-prescription', 'OPD'),
('get_/api/v1/opd/prescription-report/print-eye-prescription', 'get', '/api/v1/opd/prescription-report/print-eye-prescription', 'OPD'),
('get_/api/v1/opd/prescription-report/print-eye-prescription/spectacles', 'get', '/api/v1/opd/prescription-report/print-eye-prescription/spectacles', 'OPD'),
('get_/api/v1/opd/prescription-report/print-dental-prescription', 'get', '/api/v1/opd/prescription-report/print-dental-prescription', 'OPD'),
('get_/api/v1/opd/prescription-report/print-therapy-prescription', 'get', '/api/v1/opd/prescription-report/print-therapy-prescription', 'OPD'),
('get_/api/v1/opd/prescription-report/generate-emergency-prescription-list-report', 'get', '/api/v1/opd/prescription-report/generate-emergency-prescription-list-report', 'OPD'),

('post_/api/v1/opd/prescription-template', 'post', '/api/v1/opd/prescription-template', 'OPD'),
('put_/api/v1/opd/prescription-template', 'put', '/api/v1/opd/prescription-template', 'OPD'),
('delete_/api/v1/opd/prescription-template', 'delete', '/api/v1/opd/prescription-template', 'OPD'),
('post_/api/v1/opd/prescription-template/search', 'post', '/api/v1/opd/prescription-template/search', 'OPD'),
('post_/api/v1/opd/prescription-template/findOne', 'post', '/api/v1/opd/prescription-template/findOne', 'OPD'),

('post_/api/v1/opd/prescription-therapy/search', 'post', '/api/v1/opd/prescription-therapy/search', 'OPD'),

('post_/api/v1/opd/prescription-treatment/search', 'post', '/api/v1/opd/prescription-treatment/search', 'OPD'),

('post_/api/v1/opd/prescription-vital/search', 'post', '/api/v1/opd/prescription-vital/search', 'OPD'),

('post_/api/v1/opd/referred-patient/search', 'post', '/api/v1/opd/referred-patient/search', 'OPD'),
('post_/api/v1/opd/referred-patient/search/currentEmployee', 'post', '/api/v1/opd/referred-patient/search/currentEmployee', 'OPD'),
('post_/api/v1/opd/referred-patient/search-with-detail', 'post', '/api/v1/opd/referred-patient/search-with-detail', 'OPD'),
('put_/api/v1/opd/referred-patient/update-appointment-status', 'put', '/api/v1/opd/referred-patient/update-appointment-status', 'OPD'),

('post_/api/v1/opd/ticket/save-from-walkin-for-general', 'post', '/api/v1/opd/ticket/save-from-walkin-for-general', 'OPD'),
('post_/api/v1/opd/ticket/save-from-walkin-for-privilege', 'post', '/api/v1/opd/ticket/save-from-walkin-for-privilege', 'OPD'),
('post_/api/v1/opd/ticket/save/by-patient', 'post', '/api/v1/opd/ticket/save/by-patient', 'OPD'),
('post_/api/v1/opd/ticket/on-pay/by-patient', 'post', '/api/v1/opd/ticket/on-pay/by-patient', 'OPD'),
('put_/api/v1/opd/ticket/on-retry/by-patient', 'put', '/api/v1/opd/ticket/on-retry/by-patient', 'OPD'),
('put_/api/v1/opd/ticket/update', 'put', '/api/v1/opd/ticket/update', 'OPD'),
('post_/api/v1/opd/ticket/search', 'post', '/api/v1/opd/ticket/search', 'OPD'),
('post_/api/v1/opd/ticket/patient/search', 'post', '/api/v1/opd/ticket/patient/search', 'OPD'),
('post_/api/v1/opd/ticket/download-registration-ticket', 'post', '/api/v1/opd/ticket/download-registration-ticket', 'OPD'),
('post_/api/v1/opd/ticket/generate-emergency-ticket-collection-summary-report', 'post', '/api/v1/opd/ticket/generate-emergency-ticket-collection-summary-report', 'OPD'),
('post_/api/v1/opd/ticket/download-emergency-registration-ticket', 'post', '/api/v1/opd/ticket/download-emergency-registration-ticket', 'OPD'),

('post_/api/v1/opd/ehr/search', 'post', '/api/v1/opd/ehr/search', 'OPD'),
('post_/api/v1/opd/ehr/search/by-patient', 'post', '/api/v1/opd/ehr/search/by-patient', 'OPD'),
('post_/api/v1/opd/ehr/patient-timeline', 'post', '/api/v1/opd/ehr/patient-timeline', 'OPD')
;


