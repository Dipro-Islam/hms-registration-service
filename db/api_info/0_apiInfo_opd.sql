
call insert_reg_api_info('post_/api/v1/opd/appointment', 'post', '/api/v1/opd/appointment', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/appointment/updateStatus', 'put', '/api/v1/opd/appointment/updateStatus', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/appointment/updateAppointment', 'put', '/api/v1/opd/appointment/updateAppointment', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/search', 'post', '/api/v1/opd/appointment/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/patient/search', 'post', '/api/v1/opd/appointment/patient/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/search/currentEmployee', 'post', '/api/v1/opd/appointment/search/currentEmployee', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/appointment/appointmentRoomSummery/department', 'get', '/api/v1/opd/appointment/appointmentRoomSummery/department', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/download-department-serial-slip', 'post', '/api/v1/opd/appointment/download-department-serial-slip', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/download-ticket-appointment-slip', 'post', '/api/v1/opd/appointment/download-ticket-appointment-slip', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/download-emergency-department-serial-slip', 'post', '/api/v1/opd/appointment/download-emergency-department-serial-slip', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/download-ticket-appointment-slip-privileged', 'post', '/api/v1/opd/appointment/download-ticket-appointment-slip-privileged', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/download-daily-patient-list', 'post', '/api/v1/opd/appointment/download-daily-patient-list', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/appointment-queue/search', 'post', '/api/v1/opd/appointment-queue/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/ipd-referred-info/search', 'post', '/api/v1/opd/ipd-referred-info/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/appointment-report/generate-ticket-appointment-detail-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-appointment-detail-report', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment-report/generate-ticket-collection-summary-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-collection-summary-report', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment-report/generate-ticket-appointment-summary-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-appointment-summary-report', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment-report/generate-ticket-collection-detail-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-collection-detail-report', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-detail-report', 'post', '/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-detail-report', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-summary-report', 'post', '/api/v1/opd/appointment-report/print-emergency-department-patient-appointment-summary-report', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment-report/print-emergency-ticket-collection-detail-report', 'post', '/api/v1/opd/appointment-report/print-emergency-ticket-collection-detail-report', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/doctor-desk', 'post', '/api/v1/opd/doctor-desk', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/doctor-queue-display', 'post', '/api/v1/opd/doctor-queue-display', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/doctor-queue-display', 'put', '/api/v1/opd/doctor-queue-display', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/doctor-queue-display/search', 'post', '/api/v1/opd/doctor-queue-display/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/queue-display', 'post', '/api/v1/opd/queue-display', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/favorite-investigation', 'post', '/api/v1/opd/favorite-investigation', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/favorite-investigation/search', 'post', '/api/v1/opd/favorite-investigation/search', 'OPD');
call insert_reg_api_info('delete_/api/v1/opd/favorite-investigation', 'delete', '/api/v1/opd/favorite-investigation', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/favorite-therapy', 'post', '/api/v1/opd/favorite-therapy', 'OPD');
call insert_reg_api_info('delete_/api/v1/opd/favorite-therapy', 'delete', '/api/v1/opd/favorite-therapy', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/favorite-therapy/search', 'post', '/api/v1/opd/favorite-therapy/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/favorite-treatment', 'post', '/api/v1/opd/favorite-treatment', 'OPD');
call insert_reg_api_info('delete_/api/v1/opd/favorite-treatment', 'delete', '/api/v1/opd/favorite-treatment', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/favorite-treatment/search', 'post', '/api/v1/opd/favorite-treatment/search', 'OPD');

call insert_reg_api_info('get_/api/v1/opd/lookup-enum', 'get', '/api/v1/opd/lookup-enum', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/opd-favorite', 'post', '/api/v1/opd/opd-favorite', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/opd-favorite/byEnumKeyList', 'post', '/api/v1/opd/opd-favorite/byEnumKeyList', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/opd-favorite/search', 'post', '/api/v1/opd/opd-favorite/search', 'OPD');
call insert_reg_api_info('delete_/api/v1/opd/opd-favorite', 'delete', '/api/v1/opd/opd-favorite', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/lookup-detail', 'post', '/api/v1/opd/lookup-detail', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/lookup-detail', 'put', '/api/v1/opd/lookup-detail', 'OPD');
call insert_reg_api_info('delete_/api/v1/opd/lookup-detail', 'delete', '/api/v1/opd/lookup-detail', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/lookup-detail/byEnumKeyList', 'post', '/api/v1/opd/lookup-detail/byEnumKeyList', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/lookup-detail/search', 'post', '/api/v1/opd/lookup-detail/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-advice/search', 'post', '/api/v1/opd/prescription-advice/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-allergy/search', 'post', '/api/v1/opd/prescription-allergy/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-chief-complaint/search', 'post', '/api/v1/opd/prescription-chief-complaint/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-chronic-disease/search', 'post', '/api/v1/opd/prescription-chronic-disease/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription', 'post', '/api/v1/opd/prescription', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/prescription/update', 'put', '/api/v1/opd/prescription/update', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/update-prescription-with-composition-list-for-admissionInfo', 'post', '/api/v1/opd/prescription/update-prescription-with-composition-list-for-admissionInfo', 'OPD');
call insert_reg_api_info('delete_/api/v1/opd/prescription', 'delete', '/api/v1/opd/prescription', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/search', 'post', '/api/v1/opd/prescription/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/findOne', 'post', '/api/v1/opd/prescription/findOne', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/findOne-for-discharge', 'post', '/api/v1/opd/prescription/findOne-for-discharge', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/findOne/PrescribeByAnyone', 'post', '/api/v1/opd/prescription/findOne/PrescribeByAnyone', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/findOne/by-patient', 'post', '/api/v1/opd/prescription/findOne/by-patient', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/search-with-eye', 'post', '/api/v1/opd/prescription/search-with-eye', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/search-with-dental-clinical-finding', 'post', '/api/v1/opd/prescription/search-with-dental-clinical-finding', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/search-with-dental-treatment-plan', 'post', '/api/v1/opd/prescription/search-with-dental-treatment-plan', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/search-with-prescription-treatment', 'post', '/api/v1/opd/prescription/search-with-prescription-treatment', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription/continue-prescription', 'post', '/api/v1/opd/prescription/continue-prescription', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-dental-treatment-plan/search', 'post', '/api/v1/opd/prescription-dental-treatment-plan/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-diagnosis/search', 'post', '/api/v1/opd/prescription-diagnosis/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-investigation/search', 'post', '/api/v1/opd/prescription-investigation/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-medical-history/search', 'post', '/api/v1/opd/prescription-medical-history/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-past-history/search', 'post', '/api/v1/opd/prescription-past-history/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-procedure/search', 'post', '/api/v1/opd/prescription-procedure/search', 'OPD');

call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-general-prescription', 'get', '/api/v1/opd/prescription-report/print-general-prescription', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-emergency-prescription', 'get', '/api/v1/opd/prescription-report/print-emergency-prescription', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-eye-prescription', 'get', '/api/v1/opd/prescription-report/print-eye-prescription', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-eye-prescription/spectacles', 'get', '/api/v1/opd/prescription-report/print-eye-prescription/spectacles', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-dental-prescription', 'get', '/api/v1/opd/prescription-report/print-dental-prescription', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-therapy-prescription', 'get', '/api/v1/opd/prescription-report/print-therapy-prescription', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/generate-emergency-prescription-list-report', 'get', '/api/v1/opd/prescription-report/generate-emergency-prescription-list-report', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-ipd-prescription', 'get', '/api/v1/opd/prescription-report/print-ipd-prescription', 'OPD');
call insert_reg_api_info('get_/api/v1/opd/prescription-report/print-discharge-summary', 'get', '/api/v1/opd/prescription-report/print-discharge-summary', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-template', 'post', '/api/v1/opd/prescription-template', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/prescription-template', 'put', '/api/v1/opd/prescription-template', 'OPD');
call insert_reg_api_info('delete_/api/v1/opd/prescription-template', 'delete', '/api/v1/opd/prescription-template', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription-template/search', 'post', '/api/v1/opd/prescription-template/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription-template/findOne', 'post', '/api/v1/opd/prescription-template/findOne', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription-template/delete', 'post', '/api/v1/opd/prescription-template/delete', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-therapy/search', 'post', '/api/v1/opd/prescription-therapy/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-treatment/search', 'post', '/api/v1/opd/prescription-treatment/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/prescription-vital/search', 'post', '/api/v1/opd/prescription-vital/search', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/referred-patient/search', 'post', '/api/v1/opd/referred-patient/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/referred-patient/search/currentEmployee', 'post', '/api/v1/opd/referred-patient/search/currentEmployee', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/referred-patient/search-with-detail', 'post', '/api/v1/opd/referred-patient/search-with-detail', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/referred-patient/update-appointment-status', 'put', '/api/v1/opd/referred-patient/update-appointment-status', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/ticket/save-from-walkin-for-general', 'post', '/api/v1/opd/ticket/save-from-walkin-for-general', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/save-from-walkin-for-privilege', 'post', '/api/v1/opd/ticket/save-from-walkin-for-privilege', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/save/by-patient', 'post', '/api/v1/opd/ticket/save/by-patient', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/on-pay/by-patient', 'post', '/api/v1/opd/ticket/on-pay/by-patient', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/ticket/on-retry/by-patient', 'put', '/api/v1/opd/ticket/on-retry/by-patient', 'OPD');
call insert_reg_api_info('put_/api/v1/opd/ticket/update', 'put', '/api/v1/opd/ticket/update', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/search', 'post', '/api/v1/opd/ticket/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/patient/search', 'post', '/api/v1/opd/ticket/patient/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/download-registration-ticket', 'post', '/api/v1/opd/ticket/download-registration-ticket', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/generate-emergency-ticket-collection-summary-report', 'post', '/api/v1/opd/ticket/generate-emergency-ticket-collection-summary-report', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ticket/download-emergency-registration-ticket', 'post', '/api/v1/opd/ticket/download-emergency-registration-ticket', 'OPD');

call insert_reg_api_info('post_/api/v1/opd/ehr/search', 'post', '/api/v1/opd/ehr/search', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ehr/search/by-patient', 'post', '/api/v1/opd/ehr/search/by-patient', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/ehr/patient-timeline', 'post', '/api/v1/opd/ehr/patient-timeline', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/download-opd-ticket-appointment-slip', 'post', '/api/v1/opd/appointment/download-opd-ticket-appointment-slip', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/appointment/download-opd-ticket-appointment-slip-privileged', 'post', '/api/v1/opd/appointment/download-opd-ticket-appointment-slip-privileged', 'OPD');
call insert_reg_api_info('post_/api/v1/opd/prescription-report/print-disease-profile', 'post', '/api/v1/opd/prescription-report/print-disease-profile', 'OPD');


