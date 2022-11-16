INSERT INTO reg_api_info (id, method, uri, moduleEnumKey) VALUES
('post_/api/v1/registration/api-info/search', 'post', '/api/v1/registration/api-info/search', 'Registration'),
('post_/api/v1/registration/api-info/search/by-role-api-info', 'post', '/api/v1/registration/api-info/search/by-role-api-info', 'Registration'),

('post_/api/v1/registration/queue-display-room', 'post', '/api/v1/registration/queue-display-room', 'Registration'),
('post_/api/v1/registration/queue-display-room/getQueueDisplayWithDepartment', 'post', '/api/v1/registration/queue-display-room/getQueueDisplayWithDepartment', 'Registration'),

('post_/api/v1/registration/branch', 'post', '/api/v1/registration/branch', 'Registration'),
('put_/api/v1/registration/branch', 'put', '/api/v1/registration/branch', 'Registration'),
('delete_/api/v1/registration/branch', 'delete', '/api/v1/registration/branch', 'Registration'),
('post_/api/v1/registration/branch/search', 'post', '/api/v1/registration/branch/search', 'Registration'),

('post_/api/v1/registration/department', 'post', '/api/v1/registration/department', 'Registration'),
('put_/api/v1/registration/department', 'put', '/api/v1/registration/department', 'Registration'),
('delete_/api/v1/registration/department', 'delete', '/api/v1/registration/department', 'Registration'),
('post_/api/v1/registration/department/search', 'post', '/api/v1/registration/department/search', 'Registration'),
('post_/api/v1/registration/department/patient/search', 'post', '/api/v1/registration/department/patient/search', 'Registration'),

('post_/api/v1/registration/department-room', 'post', '/api/v1/registration/department-room', 'Registration'),
('post_/api/v1/registration/department-room/search', 'post', '/api/v1/registration/department-room/search', 'Registration'),
('get_/api/v1/registration/department-room/getByCurrentEmployee', 'get', '/api/v1/registration/department-room/getByCurrentEmployee', 'Registration'),
('get_/api/v1/registration/department-room/department', 'get', '/api/v1/registration/department-room/department', 'Registration'),

('post_/api/v1/registration/employee', 'post', '/api/v1/registration/employee', 'Registration'),
('put_/api/v1/registration/employee', 'put', '/api/v1/registration/employee', 'Registration'),
('delete_/api/v1/registration/employee', 'delete', '/api/v1/registration/employee', 'Registration'),
('get_/api/v1/registration/employee', 'get', '/api/v1/registration/employee', 'Registration'),
('post_/api/v1/registration/employee/search', 'post', '/api/v1/registration/employee/search', 'Registration'),
('get_/api/v1/registration/employee/employeeTypeList', 'get', '/api/v1/registration/employee/employeeTypeList', 'Registration'),

('post_/api/v1/registration/employee-resource-wise-access/save', 'post', '/api/v1/registration/employee-resource-wise-access/save', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/search', 'post', '/api/v1/registration/employee-resource-wise-access/search', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/store-access-save', 'post', '/api/v1/registration/employee-resource-wise-access/store-access-save', 'Registration'),
('put_/api/v1/registration/employee-resource-wise-access/store-access-update', 'put', '/api/v1/registration/employee-resource-wise-access/store-access-update', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/search-by-resource', 'post', '/api/v1/registration/employee-resource-wise-access/search-by-resource', 'Registration'),
('get_/api/v1/registration/employee-resource-wise-access/branchListByCurrentEmployee', 'get', '/api/v1/registration/employee-resource-wise-access/branchListByCurrentEmployee', 'Registration'),
('get_/api/v1/registration/employee-resource-wise-access/employeeListByBranchList', 'get', '/api/v1/registration/employee-resource-wise-access/employeeListByBranchList', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/departmentListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/departmentListByCurrentEmployee', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/employeeListByDepartmentList', 'post', '/api/v1/registration/employee-resource-wise-access/employeeListByDepartmentList', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployeeAndDepartment', 'post', '/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployeeAndDepartment', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployee', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/employee-wise-room', 'post', '/api/v1/registration/employee-resource-wise-access/employee-wise-room', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/employeeListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/employeeListByCurrentEmployee', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/employee-wise-employee', 'post', '/api/v1/registration/employee-resource-wise-access/employee-wise-employee', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/storeListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/storeListByCurrentEmployee', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/employee-wise-store', 'post', '/api/v1/registration/employee-resource-wise-access/employee-wise-store', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/authority-transfer-save', 'post', '/api/v1/registration/employee-resource-wise-access/authority-transfer-save', 'Registration'),
('post_/api/v1/registration/employee-resource-wise-access/authority-transfer-update', 'post', '/api/v1/registration/employee-resource-wise-access/authority-transfer-update', 'Registration'),
('get_/api/v1/registration/employee-resource-wise-access/id', 'get', '/api/v1/registration/employee-resource-wise-access/id', 'Registration'),


('post_/api/v1/registration/employee-role', 'post', '/api/v1/registration/employee-role', 'Registration'),
('post_/api/v1/registration/employee-role/saveEmployeeWithSystemAdminRole', 'post', '/api/v1/registration/employee-role/saveEmployeeWithSystemAdminRole', 'Registration'),
('delete_/api/v1/registration/employee-role', 'delete', '/api/v1/registration/employee-role', 'Registration'),
('post_/api/v1/registration/employee-role/search/with-employee-and-role', 'post', '/api/v1/registration/employee-role/search/with-employee-and-role', 'Registration'),

('post_/api/v1/registration/forget-password', 'post', '/api/v1/registration/forget-password', 'Registration'),
('post_/api/v1/registration/forget-password/code-verify', 'post', '/api/v1/registration/forget-password/code-verify', 'Registration'),
('post_/api/v1/registration/forget-password/reset-password', 'post', '/api/v1/registration/forget-password/reset-password', 'Registration'),

('post_/api/v1/registration/lookup-detail', 'post', '/api/v1/registration/lookup-detail', 'Registration'),
('put_/api/v1/registration/lookup-detail', 'put', '/api/v1/registration/lookup-detail', 'Registration'),
('delete_/api/v1/registration/lookup-detail', 'delete', '/api/v1/registration/lookup-detail', 'Registration'),
('post_/api/v1/registration/lookup-detail/byEnumKeyList', 'post', '/api/v1/registration/lookup-detail/byEnumKeyList', 'Registration'),
('post_/api/v1/registration/lookup-detail/patient/byEnumKeyList', 'post', '/api/v1/registration/lookup-detail/patient/byEnumKeyList', 'Registration'),
('post_/api/v1/registration/lookup-detail/search', 'post', '/api/v1/registration/lookup-detail/search', 'Registration'),

('post_/api/v1/registration/lookup-detail-relation', 'post', '/api/v1/registration/lookup-detail-relation', 'Registration'),
('put_/api/v1/registration/lookup-detail-relation', 'put', '/api/v1/registration/lookup-detail-relation', 'Registration'),
('delete_/api/v1/registration/lookup-detail-relation', 'delete', '/api/v1/registration/lookup-detail-relation', 'Registration'),
('post_/api/v1/registration/lookup-detail-relation/search', 'post', '/api/v1/registration/lookup-detail-relation/search', 'Registration'),

('get_/api/v1/registration/lookup-enum', 'get', '/api/v1/registration/lookup-enum', 'Registration'),

('post_/api/v1/registration/lookup-enum-relation-enum/search', 'post', '/api/v1/registration/lookup-enum-relation-enum/search', 'Registration'),

('post_/api/v1/registration/patient-account', 'post', '/api/v1/registration/patient-account', 'Registration'),
('get/api/v1/registration/patient-account', 'get', '/api/v1/registration/patient-account', 'Registration'),
('post_/api/v1/registration/patient-account/login', 'post', '/api/v1/registration/patient-account/login', 'Registration'),
('post_/api/v1/registration/patient-account/is-exist', 'post', '/api/v1/registration/patient-account/is-exist', 'Registration'),
('post_/api/v1/registration/patient-account/send-otp', 'post', '/api/v1/registration/patient-account/send-otp', 'Registration'),
('post_/api/v1/registration/patient-account/verify-otp', 'post', '/api/v1/registration/patient-account/verify-otp', 'Registration'),
('post_/api/v1/registration/patient-account/update-password', 'post', '/api/v1/registration/patient-account/update-password', 'Registration'),
('get_/api/v1/registration/patient-account/search-patient-reg-info', 'get', '/api/v1/registration/patient-account/search-patient-reg-info', 'Registration'),
('post_/api/v1/registration/patient-account/reset-password', 'post', '/api/v1/registration/patient-account/reset-password', 'Registration'),

('delete_/api/v1/registration/patient-reg-doc', 'delete', '/api/v1/registration/patient-reg-doc', 'Registration'),

('post_/api/v1/registration/patient-reg-info', 'post', '/api/v1/registration/patient-reg-info', 'Registration'),
('put_/api/v1/registration/patient-reg-info', 'put', '/api/v1/registration/patient-reg-info', 'Registration'),
('put_/api/v1/registration/patient-reg-info/privilege-status', 'put', '/api/v1/registration/patient-reg-info/privilege-status', 'Registration'),
('delete_/api/v1/registration/patient-reg-info', 'delete', '/api/v1/registration/patient-reg-info', 'Registration'),
('get_/api/v1/registration/patient-reg-info', 'get', '/api/v1/registration/patient-reg-info', 'Registration'),
('post_/api/v1/registration/patient-reg-info/findOne', 'post', '/api/v1/registration/patient-reg-info/findOne', 'Registration'),
('post_/api/v1/registration/patient-reg-info/search', 'post', '/api/v1/registration/patient-reg-info/search', 'Registration'),
('post_/api/v1/registration/patient-reg-info/patient/search', 'post', '/api/v1/registration/patient-reg-info/patient/search', 'Registration'),
('post_/api/v1/registration/patient-reg-info/search-with-account', 'post', '/api/v1/registration/patient-reg-info/search-with-account', 'Registration'),
('post_/api/v1/registration/patient-reg-info/search-with-account-doc', 'post', '/api/v1/registration/patient-reg-info/search-with-account-doc', 'Registration'),
('post_/api/v1/registration/patient-reg-info/search-with-doc', 'post', '/api/v1/registration/patient-reg-info/search-with-doc', 'Registration'),
('get_/api/v1/registration/patient-reg-info/registrationTypeList', 'get', '/api/v1/registration/patient-reg-info/registrationTypeList', 'Registration'),
('get_/api/v1/registration/patient-reg-info/patient/registrationTypeList', 'get', '/api/v1/registration/patient-reg-info/patient/registrationTypeList', 'Registration'),
('get_/api/v1/registration/patient-reg-info/patientRelationTypeList', 'get', '/api/v1/registration/patient-reg-info/patientRelationTypeList', 'Registration'),
('get_/api/v1/registration/patient-reg-info/patient/patientRelationTypeList', 'get', '/api/v1/registration/patient-reg-info/patient/patientRelationTypeList', 'Registration'),
('get_/api/v1/registration/patient-reg-info/patientTypeList', 'get', '/api/v1/registration/patient-reg-info/patientTypeList', 'Registration'),
('get_/api/v1/registration/patient-reg-info/patient/patientTypeList', 'get', '/api/v1/registration/patient-reg-info/patient/patientTypeList', 'Registration'),
('post_/api/v1/registration/patient-reg-info/profile-image', 'post', '/api/v1/registration/patient-reg-info/profile-image', 'Registration'),
('get_/api/v1/registration/patient-reg-info/profile-image', 'get', '/api/v1/registration/patient-reg-info/profile-image', 'Registration'),

('post_/api/v1/registration/patient-reg-info/registration-doc', 'post', '/api/v1/registration/patient-reg-info/registration-doc', 'Registration'),
('get_/api/v1/registration/patient-reg-info/registration-doc', 'get', '/api/v1/registration/patient-reg-info/registration-doc', 'Registration'),
('get_/api/v1/registration/patient-reg-info/registration-doc', 'get', '/api/v1/registration/patient-reg-info/registration-doc', 'Registration'),
('get_/api/v1/registration/patient-reg-info/download-id-card', 'get', '/api/v1/registration/patient-reg-info/download-id-card', 'Registration'),
('get_/api/v1/registration/patient-reg-info/download-id-card-laser', 'get', '/api/v1/registration/patient-reg-info/download-id-card-laser', 'Registration'),
('put_/api/v1/registration/patient-reg-info/update-patient-reg-info-account', 'put', '/api/v1/registration/patient-reg-info/update-patient-reg-info-account', 'Registration'),

('post_/api/v1/registration/role-api-info/save/list', 'post', '/api/v1/registration/role-api-info/save/list', 'Registration'),
('post_/api/v1/registration/role-api-info', 'post', '/api/v1/registration/role-api-info', 'Registration'),
('put_/api/v1/registration/role-api-info', 'put', '/api/v1/registration/role-api-info', 'Registration'),
('delete_/api/v1/registration/role-api-info', 'delete', '/api/v1/registration/role-api-info', 'Registration'),
('post_/api/v1/registration/role-api-info/search', 'post', '/api/v1/registration/role-api-info/search', 'Registration'),

('post_/api/v1/registration/role', 'post', '/api/v1/registration/role', 'Registration'),
('put_/api/v1/registration/role', 'put', '/api/v1/registration/role', 'Registration'),
('delete_/api/v1/registration/role', 'delete', '/api/v1/registration/role', 'Registration'),
('post_/api/v1/registration/role/search', 'post', '/api/v1/registration/role/search', 'Registration'),
('post_/api/v1/registration/role/current-employee-role', 'post', '/api/v1/registration/role/current-employee-role', 'Registration'),

('post_/api/v1/registration/room', 'post', '/api/v1/registration/room', 'Registration'),
('put_/api/v1/registration/room', 'put', '/api/v1/registration/room', 'Registration'),
('delete_/api/v1/registration/room', 'delete', '/api/v1/registration/room', 'Registration'),
('get_/api/v1/registration/room', 'get', '/api/v1/registration/room', 'Registration'),
('post_/api/v1/registration/room/search', 'post', '/api/v1/registration/room/search', 'Registration'),
('post_/api/v1/registration/room/searchWithDepartment', 'post', '/api/v1/registration/room/searchWithDepartment', 'Registration'),
('post_/api/v1/registration/room/department', 'post', '/api/v1/registration/room/department', 'Registration')
;


INSERT INTO reg_api_info (id, method, uri, moduleEnumKey) VALUES
('post_/api/v1/opd/appointment', 'post', '/api/v1/opd/appointment', 'OPD'),
('put_/api/v1/opd/appointment/updateStatus', 'put', '/api/v1/opd/appointment/updateStatus', 'OPD'),
('post_/api/v1/opd/appointment/search', 'post', '/api/v1/opd/appointment/search', 'OPD'),
('post_/api/v1/opd/appointment/patient/search', 'post', '/api/v1/opd/appointment/patient/search', 'OPD'),
('post_/api/v1/opd/appointment/search/currentEmployee', 'post', '/api/v1/opd/appointment/search/currentEmployee', 'OPD'),
('get_/api/v1/opd/appointment/appointmentRoomSummery/department', 'get', '/api/v1/opd/appointment/appointmentRoomSummery/department', 'OPD'),
('post_/api/v1/opd/appointment/download-department-serial-slip', 'post', '/api/v1/opd/appointment/download-department-serial-slip', 'OPD'),
('post_/api/v1/opd/appointment/download-ticket-appointment-slip', 'post', '/api/v1/opd/appointment/download-ticket-appointment-slip', 'OPD'),

('post_/api/v1/opd/appointment-queue/search', 'post', '/api/v1/opd/appointment-queue/search', 'OPD'),

('post_/api/v1/opd/appointment-report/generate-ticket-appointment-detail-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-appointment-detail-report', 'OPD'),
('post_/api/v1/opd/appointment-report/generate-ticket-collection-summary-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-collection-summary-report', 'OPD'),
('post_/api/v1/opd/appointment-report/generate-ticket-appointment-summary-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-appointment-summary-report', 'OPD'),
('post_/api/v1/opd/appointment-report/generate-ticket-collection-detail-report', 'post', '/api/v1/opd/appointment-report/generate-ticket-collection-detail-report', 'OPD'),

('post_/api/v1/opd/doctor-desk', 'post', '/api/v1/opd/doctor-desk', 'OPD'),

('post_/api/v1/opd/favorite-investigation', 'post', '/api/v1/opd/favorite-investigation', 'OPD'),
('post_/api/v1/opd/favorite-investigation/search', 'post', '/api/v1/opd/favorite-investigation/search', 'OPD'),
('delete_/api/v1/opd/favorite-investigation', 'delete', '/api/v1/opd/favorite-investigation/search', 'OPD'),

('post_/api/v1/opd/favorite-medication', 'post', '/api/v1/opd/favorite-medication', 'OPD'),
('delete_/api/v1/opd/favorite-medication', 'delete', '/api/v1/opd/favorite-medication', 'OPD'),
('post_/api/v1/opd/favorite-medication/search', 'post', '/api/v1/opd/favorite-medication/search', 'OPD'),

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
('delete_/api/v1/opd/prescription', 'delete', '/api/v1/opd/prescription/update', 'OPD'),
('post_/api/v1/opd/prescription/search', 'post', '/api/v1/opd/prescription/search', 'OPD'),
('post_/api/v1/opd/prescription/findOne', 'post', '/api/v1/opd/prescription/findOne', 'OPD'),
('post_/api/v1/opd/prescription/search-with-eye', 'post', '/api/v1/opd/prescription/search-with-eye', 'OPD'),
('post_/api/v1/opd/prescription/search-with-dental-clinical-finding', 'post', '/api/v1/opd/prescription/search-with-dental-clinical-finding', 'OPD'),
('post_/api/v1/opd/prescription/search-with-dental-treatment-plan', 'post', '/api/v1/opd/prescription/search-with-dental-treatment-plan', 'OPD'),

('post_/api/v1/opd/prescription-diagnosis/search', 'post', '/api/v1/opd/prescription-diagnosis/search', 'OPD'),

('post_/api/v1/opd/prescription-investigation/search', 'post', '/api/v1/opd/prescription-investigation/search', 'OPD'),

('post_/api/v1/opd/prescription-past-history/search', 'post', '/api/v1/opd/prescription-past-history/search', 'OPD'),

('post_/api/v1/opd/prescription-procedure/search', 'post', '/api/v1/opd/prescription-procedure/search', 'OPD'),

('get_/api/v1/opd/prescription-report/print-general-prescription', 'get', '/api/v1/opd/prescription-report/print-general-prescription', 'OPD'),

('post_/api/v1/opd/prescription-template', 'post', '/api/v1/opd/prescription-template', 'OPD'),
('put_/api/v1/opd/prescription-template', 'put', '/api/v1/opd/prescription-template', 'OPD'),
('delete_/api/v1/opd/prescription-template', 'delete', '/api/v1/opd/prescription-template', 'OPD'),
('post_/api/v1/opd/prescription-template/search', 'post', '/api/v1/opd/prescription-template/search', 'OPD'),
('post_/api/v1/opd/prescription-template/findOne', 'post', '/api/v1/opd/prescription-template/findOne', 'OPD'),

('post_/api/v1/opd/prescription-treatment', 'post', '/api/v1/opd/prescription-treatment', 'OPD'),
('post_/api/v1/opd/prescription-treatment/search', 'post', '/api/v1/opd/prescription-treatment/search', 'OPD'),

('post_/api/v1/opd/prescription-vital/search', 'post', '/api/v1/opd/prescription-vital/search', 'OPD'),

('post_/api/v1/opd/referred-patient', 'post', '/api/v1/opd/referred-patient', 'OPD'),
('post_/api/v1/opd/referred-patient/search', 'post', '/api/v1/opd/referred-patient/search', 'OPD'),
('post_/api/v1/opd/referred-patient/search/currentEmployee', 'post', '/api/v1/opd/referred-patient/search/currentEmployee', 'OPD'),
('post_/api/v1/opd/referred-patient/search-with-detail', 'post', '/api/v1/opd/referred-patient/search-with-detail', 'OPD'),
('put_/api/v1/opd/referred-patient/update-appointment-status', 'put', '/api/v1/opd/referred-patient/update-appointment-status', 'OPD'),

('post_/api/v1/opd/ticket', 'post', '/api/v1/opd/ticket', 'OPD'),
('put_/api/v1/opd/ticket', 'put', '/api/v1/opd/ticket', 'OPD'),
('post_/api/v1/opd/ticket/search', 'post', '/api/v1/opd/ticket/search', 'OPD'),
('post_/api/v1/opd/ticket/patient/search', 'post', '/api/v1/opd/ticket/search', 'OPD'),
('post_/api/v1/opd/ticket/download-registration-ticket', 'post', '/api/v1/opd/ticket/download-registration-ticket', 'OPD')
;



INSERT INTO reg_api_info (id, method, uri, moduleEnumKey) VALUES
('post_/api/v1/pharmacy/company', 'post', '/api/v1/pharmacy/company', 'Pharmacy'),
('post_/api/v1/pharmacy/company/search', 'post', '/api/v1/pharmacy/company/search', 'Pharmacy'),

('post_/api/v1/pharmacy/demand/save-demand', 'post', '/api/v1/pharmacy/demand/save-demand', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/sub-store-demand-master-list', 'post', '/api/v1/pharmacy/demand/sub-store-demand-master-list', 'Pharmacy'),
('get_/api/v1/pharmacy/demand/demand-detail-list', 'get', '/api/v1/pharmacy/demand/sub-store-demand-master-list', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/update-demand', 'post', '/api/v1/pharmacy/demand/update-demand', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/search-by-demand', 'post', '/api/v1/pharmacy/demand/search-by-demand', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/save-yearly-sub-store-demand', 'post', '/api/v1/pharmacy/demand/save-yearly-sub-store-demand', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/update-sub-store-demand', 'post', '/api/v1/pharmacy/demand/update-sub-store-demand', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/sub-store-demand-approve', 'post', '/api/v1/pharmacy/demand/sub-store-demand-approve', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/sub-store-wise-cumulative-demand-list', 'post', '/api/v1/pharmacy/demand/sub-store-wise-cumulative-demand-list', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/sub-store-wise-demand-detail-list', 'post', '/api/v1/pharmacy/demand/sub-store-wise-demand-detail-list', 'Pharmacy'),
('post_/api/v1/pharmacy/demand/central-approve-demand', 'post', '/api/v1/pharmacy/demand/central-approve-demand', 'Pharmacy'),

('get_/api/v1/pharmacy/department-store/department', 'get', '/api/v1/pharmacy/department-store/department', 'Pharmacy'),
('post_/api/v1/pharmacy/department-store', 'post', '/api/v1/pharmacy/department-store', 'Pharmacy'),
('put_/api/v1/pharmacy/department-store/id', 'put', '/api/v1/pharmacy/department-store/id', 'Pharmacy'),
('post_/api/v1/pharmacy/department-store/search', 'post', '/api/v1/pharmacy/department-store/search', 'Pharmacy'),
('delete_/api/v1/pharmacy/department-store/id', 'delete', '/api/v1/pharmacy/department-store/id', 'Pharmacy'),

('post_/api/v1/pharmacy/fiscal-year', 'post', '/api/v1/pharmacy/fiscal-year', 'Pharmacy'),
('post_/api/v1/pharmacy/fiscal-year/search', 'post', '/api/v1/pharmacy/fiscal-year/search', 'Pharmacy'),
('get_/api/v1/pharmacy/fiscal-year/current-fiscal-year', 'get', '/api/v1/pharmacy/fiscal-year/current-fiscal-year', 'Pharmacy'),
('post_/api/v1/pharmacy/fiscal-year/current-year', 'post', '/api/v1/pharmacy/fiscal-year/current-year', 'Pharmacy'),
('put_/api/v1/pharmacy/fiscal-year', 'put', '/api/v1/pharmacy/fiscal-year', 'Pharmacy'),
('delete_/api/v1/pharmacy/fiscal-year/id', 'delete', '/api/v1/pharmacy/fiscal-year/id', 'Pharmacy'),

('post_/api/v1/pharmacy/inventory-item', 'post', '/api/v1/pharmacy/inventory-item', 'Pharmacy'),
('put_/api/v1/pharmacy/inventory-item/id', 'put', '/api/v1/pharmacy/inventory-item/id', 'Pharmacy'),
('get_/api/v1/pharmacy/inventory-item/id', 'get', '/api/v1/pharmacy/inventory-item/id', 'Pharmacy'),
('delete_/api/v1/pharmacy/inventory-item/id', 'delete', '/api/v1/pharmacy/inventory-item/id', 'Pharmacy'),
('post_/api/v1/pharmacy/inventory-item/global-search', 'post', '/api/v1/pharmacy/inventory-item/global-search', 'Pharmacy'),
('post_/api/v1/pharmacy/inventory-item/item-wise-batch', 'post', '/api/v1/pharmacy/inventory-item/item-wise-batch', 'Pharmacy'),
('post_/api/v1/pharmacy/inventory-item/search', 'post', '/api/v1/pharmacy/inventory-item/search', 'Pharmacy'),
('post_/api/v1/pharmacy/inventory-item/search-with-stock', 'post', '/api/v1/pharmacy/inventory-item/search-with-stock', 'Pharmacy'),
('post_/api/v1/pharmacy/inventory-item/search-by-item', 'post', '/api/v1/pharmacy/inventory-item/search-by-item', 'Pharmacy'),

('post_/api/v1/pharmacy/item-issue', 'post', '/api/v1/pharmacy/item-issue', 'Pharmacy'),
('post_/api/v1/pharmacy/item-issue/search', 'post', '/api/v1/pharmacy/item-issue/search', 'Pharmacy'),

('get_/api/v1/pharmacy/item-issue-detail/item-issue', 'get', '/api/v1/pharmacy/item-issue-detail/item-issue', 'Pharmacy'),

('post_/api/v1/pharmacy/item-receive/central-pharmacy-item-receive', 'post', '/api/v1/pharmacy/item-receive/central-pharmacy-item-receive', 'Pharmacy'),
('post_/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-master-list', 'post', '/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-master-list', 'Pharmacy'),
('get_/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-detail-list', 'get', '/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-detail-list', 'Pharmacy'),
('post_/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-approve', 'post', '/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-approve', 'Pharmacy'),
('post_/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-update', 'post', '/api/v1/pharmacy/item-receive/central-pharmacy-item-receive-update', 'Pharmacy'),
('post_/api/v1/pharmacy/item-receive/sub-store-item-receive', 'post', '/api/v1/pharmacy/item-receive/sub-store-item-receive', 'Pharmacy'),
('post_/api/v1/pharmacy/item-receive/challan-list', 'post', '/api/v1/pharmacy/item-receive/challan-list', 'Pharmacy'),

('post_/api/v1/pharmacy/item-requisition', 'post', '/api/v1/pharmacy/item-requisition', 'Pharmacy'),
('get_/api/v1/pharmacy/item-requisition', 'get', '/api/v1/pharmacy/item-requisition', 'Pharmacy'),
('put_/api/v1/pharmacy/item-requisition', 'put', '/api/v1/pharmacy/item-requisition', 'Pharmacy'),
('delete_/api/v1/pharmacy/item-requisition/id', 'delete', '/api/v1/pharmacy/item-requisition/id', 'Pharmacy'),
('put_/api/v1/pharmacy/item-requisition/submit', 'put', '/api/v1/pharmacy/item-requisition/submit', 'Pharmacy'),
('put_/api/v1/pharmacy/item-requisition/approve', 'put', '/api/v1/pharmacy/item-requisition/approve', 'Pharmacy'),
('put_/api/v1/pharmacy/item-requisition/received/id', 'put', '/api/v1/pharmacy/item-requisition/received/id', 'Pharmacy'),
('post_/api/v1/pharmacy/item-requisition/search', 'post', '/api/v1/pharmacy/item-requisition/search', 'Pharmacy'),
('get_/api/v1/pharmacy/item-requisition/issued-detail', 'get', '/api/v1/pharmacy/item-requisition/issued-detail', 'Pharmacy'),

('post_/api/v1/pharmacy/item-requisition-template', 'post', '/api/v1/pharmacy/item-requisition-template', 'Pharmacy'),
('get_/api/v1/pharmacy/item-requisition-template/id', 'get', '/api/v1/pharmacy/item-requisition-template/id', 'Pharmacy'),
('put_/api/v1/pharmacy/item-requisition-template/id', 'put', '/api/v1/pharmacy/item-requisition-template/id', 'Pharmacy'),
('delete_/api/v1/pharmacy/item-requisition-template/id', 'delete', '/api/v1/pharmacy/item-requisition-template/id', 'Pharmacy'),
('get_/api/v1/pharmacy/item-requisition-template/user-template', 'get', '/api/v1/pharmacy/item-requisition-template/user-template', 'Pharmacy'),

('post_/api/v1/pharmacy/stock/save-stock', 'post', '/api/v1/pharmacy/stock/save-stock', 'Pharmacy'),
('post_/api/v1/pharmacy/stock/item-stock-master-list', 'post', '/api/v1/pharmacy/stock/item-stock-master-list', 'Pharmacy'),
('post_/api/v1/pharmacy/stock/item-stock-detail-list', 'post', '/api/v1/pharmacy/stock/item-stock-detail-list', 'Pharmacy'),
('post_/api/v1/pharmacy/stock/item-stock-approve-list', 'post', '/api/v1/pharmacy/stock/item-stock-approve-list', 'Pharmacy'),
('get_/api/v1/pharmacy/stock/item-stock-detail-list-by-receive-id', 'get', '/api/v1/pharmacy/stock/item-stock-detail-list-by-receive-id', 'Pharmacy'),
('post_/api/v1/pharmacy/stock/item-stock-approve', 'post', '/api/v1/pharmacy/stock/item-stock-approve', 'Pharmacy'),
('post_/api/v1/pharmacy/stock/store-item-stock', 'post', '/api/v1/pharmacy/stock/store-item-stock', 'Pharmacy'),
('post_/api/v1/pharmacy/stock/search-stock', 'post', '/api/v1/pharmacy/stock/search-stock', 'Pharmacy'),

('post_/api/v1/pharmacy/medicine-delivery/save/with-medicine-delivery-dto', 'post', '/api/v1/pharmacy/medicine-delivery/save/with-medicine-delivery-dto', 'Pharmacy'),
('put_/api/v1/pharmacy/medicine-delivery', 'put', '/api/v1/pharmacy/medicine-delivery', 'Pharmacy'),
('delete_/api/v1/pharmacy/medicine-delivery', 'delete', '/api/v1/pharmacy/medicine-delivery', 'Pharmacy'),
('post_/api/v1/pharmacy/medicine-delivery/search', 'post', '/api/v1/pharmacy/medicine-delivery/search', 'Pharmacy'),
('post_/api/v1/pharmacy/medicine-delivery/with-medicine-delivery-detail-list/search', 'post', '/api/v1/pharmacy/medicine-delivery/with-medicine-delivery-detail-list/search', 'Pharmacy'),

('post_/api/v1/pharmacy/medicine-delivery-detail', 'post', '/api/v1/pharmacy/medicine-delivery-detail', 'Pharmacy'),
('delete_/api/v1/pharmacy/medicine-delivery-detail', 'delete', '/api/v1/pharmacy/medicine-delivery-detail', 'Pharmacy'),
('post_/api/v1/pharmacy/medicine-delivery-detail/search', 'post', '/api/v1/pharmacy/medicine-delivery-detail/search', 'Pharmacy'),
('post_/api/v1/pharmacy/medicine-delivery-detail/with-medicine-delivery/search', 'post', '/api/v1/pharmacy/medicine-delivery-detail/with-medicine-delivery/search', 'Pharmacy'),


('post_/api/v1/pharmacy/medicine-delivery-detail-partial', 'post', '/api/v1/pharmacy/medicine-delivery-detail-partial', 'Pharmacy'),
('put_/api/v1/pharmacy/medicine-delivery-detail-partial', 'put', '/api/v1/pharmacy/medicine-delivery-detail-partial', 'Pharmacy'),
('delete_/api/v1/pharmacy/medicine-delivery-detail-partial', 'delete', '/api/v1/pharmacy/medicine-delivery-detail-partial', 'Pharmacy'),
('post_/api/v1/pharmacy/medicine-delivery-detail-partial/search', 'post', '/api/v1/pharmacy/medicine-delivery-detail-partial', 'Pharmacy'),

('post_/api/v1/pharmacy/medicine-delivery-policy-setup', 'post', '/api/v1/pharmacy/medicine-delivery-policy-setup', 'Pharmacy'),

('post_/api/v1/pharmacy/inventory-lookup-detail', 'post', '/api/v1/pharmacy/inventory-lookup-detail', 'Pharmacy'),
('get_/api/v1/pharmacy/inventory-lookup-detail', 'get', '/api/v1/pharmacy/inventory-lookup-detail', 'Pharmacy'),
('put_/api/v1/pharmacy/inventory-lookup-detail', 'put', '/api/v1/pharmacy/inventory-lookup-detail', 'Pharmacy'),
('delete_/api/v1/pharmacy/inventory-lookup-detail', 'delete', '/api/v1/pharmacy/inventory-lookup-detail', 'Pharmacy'),
('post_/api/v1/pharmacy/inventory-lookup-detail/search', 'post', '/api/v1/pharmacy/inventory-lookup-detail/search', 'Pharmacy'),
('post_/api/v1/pharmacy/inventory-lookup-detail/byEnumKeyList', 'post', '/api/v1/pharmacy/inventory-lookup-detail/byEnumKeyList', 'Pharmacy'),

('get_/api/v1/pharmacy/pharmacy-lookup-enum/pack-type', 'get', '/api/v1/pharmacy/pharmacy-lookup-enum/pack-type','Pharmacy'),
('get_/api/v1/pharmacy/pharmacy-lookup-enum/lookup-enum', 'get', '/api/v1/pharmacy/pharmacy-lookup-enum/lookup-enum','Pharmacy'),

('get_/api/v1/pharmacy/pharmacy-report/print-medicine-delivery-slip/prescriptionId', 'get', '/api/v1/pharmacy/pharmacy-report/print-medicine-delivery-slip/prescriptionId','Pharmacy'),
('get_/api/v1/pharmacy/pharmacy-report/print-medicine-requisition-slip', 'get', '/api/v1/pharmacy/pharmacy-report/print-medicine-requisition-slip','Pharmacy'),
('get_/api/v1/pharmacy/pharmacy-report/opening-balance-report', 'get', '/api/v1/pharmacy/pharmacy-report/opening-balance-report','Pharmacy'),
('get_/api/v1/pharmacy/pharmacy-report/reconciliation-workList-report', 'get', '/api/v1/pharmacy/pharmacy-report/reconciliation-workList-report','Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-requisition-report', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-requisition-report','Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-expired-report', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-expired-report','Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-issue-report', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-issue-report','Pharmacy'),
('get_/api/v1/pharmacy/pharmacy-report/print-medicine-issue-slip/id', 'get', '/api/v1/pharmacy/pharmacy-report/print-medicine-issue-slip/id','Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-delivery-summary', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-delivery-summary','Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-delivery-detail', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-delivery-detail','Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-opening-balance-challan', 'post', '/api/v1/pharmacy/pharmacy-report/print-opening-balance-challan','Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-monthly-receive-stock-report', 'post', '/api/v1/pharmacy/pharmacy-report/print-monthly-receive-stock-report', 'Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-batch-wise-stock', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-batch-wise-stock', 'Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-stock-ledger-detail', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-stock-ledger-detail', 'Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-item-wise-current-stock', 'post', '/api/v1/pharmacy/pharmacy-report/print-item-wise-current-stock', 'Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-store-wise-reconciliation-report', 'post', '/api/v1/pharmacy/pharmacy-report/print-store-wise-reconciliation-report', 'Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-store-wise-monthly-demand-report', 'post', '/api/v1/pharmacy/pharmacy-report/print-store-wise-monthly-demand-report', 'Pharmacy'),
('post_/api/v1/pharmacy/pharmacy-report/print-medicine-stock-ledger-summary', 'post', '/api/v1/pharmacy/pharmacy-report/print-medicine-stock-ledger-summary', 'Pharmacy'),

('post_/api/v1/pharmacy/stock-delivery-policy-setup', 'post', '/api/v1/pharmacy/stock-delivery-policy-setup', 'Pharmacy'),

('post_/api/v1/pharmacy/stock-reconciliation', 'post', '/api/v1/pharmacy/stock-reconciliation', 'Pharmacy'),
('put_/api/v1/pharmacy/stock-reconciliation/submit', 'put', '/api/v1/pharmacy/stock-reconciliation/submit', 'Pharmacy'),
('post_/api/v1/pharmacy/stock-reconciliation/search', 'post', '/api/v1/pharmacy/stock-reconciliation/search', 'Pharmacy'),
('get_/api/v1/pharmacy/stock-reconciliation/reconciliation-detail/reconciliation-id', 'get', '/api/v1/pharmacy/stock-reconciliation/reconciliation-detail/reconciliation-id', 'Pharmacy'),

('post_/api/v1/pharmacy/store', 'post', '/api/v1/pharmacy/store', 'Pharmacy'),
('put_/api/v1/pharmacy/store', 'put', '/api/v1/pharmacy/store', 'Pharmacy'),
('delete_/api/v1/pharmacy/store', 'delete', '/api/v1/pharmacy/store', 'Pharmacy'),
('post_/api/v1/pharmacy/store/search', 'post', '/api/v1/pharmacy/store/search', 'Pharmacy'),
('post_/api/v1/pharmacy/store/search-list', 'post', '/api/v1/pharmacy/store/search-list', 'Pharmacy'),
('post_/api/v1/pharmacy/store/current-employee-store-list', 'post', '/api/v1/pharmacy/store/current-employee-store-list', 'Pharmacy')
;

INSERT INTO reg_api_info (id, method, uri, moduleEnumKey) VALUES
('post_/api/v1/billing/lookup-detail/byEnumKeyList', 'post', '/api/v1/billing/lookup-detail/byEnumKeyList', 'Billing'),

('post_/api/v1/billing/privilege-patient-type', 'post', '/api/v1/billing/privilege-patient-type', 'Billing'),
('put_/api/v1/billing/privilege-patient-type', 'put', '/api/v1/billing/privilege-patient-type', 'Billing'),
('post_/api/v1/billing/privilege-patient-type/search', 'post', '/api/v1/billing/privilege-patient-type/search', 'Billing'),

('post_/api/v1/billing/department-discount', 'post', '/api/v1/billing/department-discount', 'Billing'),
('put_/api/v1/billing/department-discount', 'put', '/api/v1/billing/department-discount', 'Billing'),
('delete_/api/v1/billing/department-discount', 'delete', '/api/v1/billing/department-discount', 'Billing'),
('get_/api/v1/billing/department-discount', 'get', '/api/v1/billing/department-discount', 'Billing'),
('post_/api/v1/billing/department-discount/search', 'post', '/api/v1/billing/department-discount/search', 'Billing'),

('post_/api/v1/billing/discount-authority', 'post', '/api/v1/billing/discount-authority', 'Billing'),
('put_/api/v1/billing/discount-authority', 'put', '/api/v1/billing/discount-authority', 'Billing'),
('delete_/api/v1/billing/discount-authority', 'delete', '/api/v1/billing/discount-authority', 'Billing'),
('get_/api/v1/billing/discount-authority', 'get', '/api/v1/billing/discount-authority', 'Billing'),
('post_/api/v1/billing/discount-authority/search', 'post', '/api/v1/billing/discount-authority/search', 'Billing'),
('post_/api/v1/billing/discount-authority/search-list', 'post', '/api/v1/billing/discount-authority/search-list', 'Billing'),

('get_/api/v1/billing/discount-type', 'get', '/api/v1/billing/discount-type', 'Billing'),

('post_/api/v1/billing/investigation-discount', 'post', '/api/v1/billing/investigation-discount', 'Billing'),
('put_/api/v1/billing/investigation-discount', 'put', '/api/v1/billing/investigation-discount', 'Billing'),
('delete_/api/v1/billing/investigation-discount', 'delete', '/api/v1/billing/investigation-discount', 'Billing'),
('get/api/v1/billing/investigation-discount', 'get', '/api/v1/billing/investigation-discount', 'Billing'),
('post_/api/v1/billing/investigation-discount/search', 'post', '/api/v1/billing/investigation-discount/search', 'Billing'),

('post_/api/v1/billing/invoice', 'post', '/api/v1/billing/invoice', 'Billing'),
('post_/api/v1/billing/invoice/invoice-for-ticket', 'post', '/api/v1/billing/invoice/invoice-for-ticket', 'Billing'),
('get_/api/v1/billing/invoice', 'get', '/api/v1/billing/invoice', 'Billing'),
('get_/api/v1/billing/invoice/with-free-refund', 'get', '/api/v1/billing/invoice/with-free-refund', 'Billing'),
('post_/api/v1/billing/invoice/search', 'post', '/api/v1/billing/invoice/search', 'Billing'),
('post_/api/v1/billing/invoice/search/draft', 'post', '/api/v1/billing/invoice/search/draft', 'Billing'),

('post_/api/v1/billing/invoice-detail/cancel-and-refund-items', 'post', '/api/v1/billing/invoice-detail/cancel-and-refund-items', 'Billing'),
('post_/api/v1/billing/invoice-detail/approve-draft-items', 'post', '/api/v1/billing/invoice-detail/approve-draft-items', 'Billing'),
('post_/api/v1/billing/invoice-detail/mark-performed-items', 'post', '/api/v1/billing/invoice-detail/mark-performed-items', 'Billing'),
('post_/api/v1/billing/invoice-detail/search/billed/items', 'post', '/api/v1/billing/invoice-detail/search/billed/items', 'Billing'),

('post_/api/v1/billing/invoice-file/upload-cancel-refund-item-file', 'post', '/api/v1/billing/invoice-file/upload-cancel-refund-item-file', 'Billing'),
('post_/api/v1/billing/invoice-file/upload-free-item-file', 'post', '/api/v1/billing/invoice-file/upload-free-item-file', 'Billing'),

('post_/api/v1/billing/invoice-free-refund/free-refund-items', 'post', '/api/v1/billing/invoice-free-refund/free-refund-items', 'Billing'),

('get_/api/v1/billing/invoice-report/print-invoice', 'get', '/api/v1/billing/invoice-report/print-invoice', 'Billing'),
('post_/api/v1/billing/invoice-report/search', 'post', '/api/v1/billing/invoice-report/search', 'Billing'),

('post_/api/v1/billing/laboratory-support/billing/test-item/by-name', 'post', '/api/v1/billing/laboratory-support/billing/test-item/by-name', 'Billing'),
('post_/api/v1/billing/laboratory-support/billing/test-item/by-id-list', 'post', '/api/v1/billing/laboratory-support/billing/test-item/by-id-list', 'Billing'),

('get_/api/v1/billing/opd-support/prescription-current-investigation-list', 'get', '/api/v1/billing/opd-support/prescription-current-investigation-list', 'Billing'),

('post_/api/v1/billing/radiology-support/billing/test-item/by-name', 'post', '/api/v1/billing/radiology-support/billing/test-item/by-name', 'Billing'),
('post_/api/v1/billing/radiology-support/billing/test-item/by-id-list', 'post', '/api/v1/billing/radiology-support/billing/test-item/by-id-list', 'Billing'),

('get_/api/v1/billing/registration-support/patient-reg-info/search', 'get', '/api/v1/billing/registration-support/patient-reg-info/search', 'Billing');




INSERT INTO reg_api_info (id, method, uri, moduleEnumKey) VALUES
('post_/api/v1/ris/patient-test/save-billing-invoice', 'post', '/api/v1/ris/patient-test/save-billing-invoice', 'Radiology'),
('post_/api/v1/ris/patient-test/get-billing-invoice', 'post', '/api/v1/ris/patient-test/get-billing-invoice', 'Radiology'),

('post_/api/v1/ris/report/show-detail', 'post', '/api/v1/ris/report/show-detail', 'Radiology'),
('post_/api/v1/ris/report/show-summary', 'post', '/api/v1/ris/report/show-summary', 'Radiology'),

('post_/api/v1/ris/report-delivery/get-test-report', 'post', '/api/v1/ris/report-delivery/get-test-report', 'Radiology'),
('put_/api/v1/ris/report-delivery/confirm-auto', 'put', '/api/v1/ris/report-delivery/confirm-auto', 'Radiology'),
('put_/api/v1/ris/report-delivery/confirm', 'put', '/api/v1/ris/report-delivery/confirm', 'Radiology'),

('post_/api/v1/ris/report-print/get-patient-test', 'post', '/api/v1/ris/report-print/get-patient-test', 'Radiology'),
('get_/api/v1/ris/report-print/print', 'get', '/api/v1/ris/report-print/print', 'Radiology'),

('get_/api/v1/ris/report-template/get-item-department', 'get', '/api/v1/ris/report-template/get-item-department', 'Radiology'),
('post_/api/v1/ris/report-template/save', 'post', '/api/v1/ris/report-template/save', 'Radiology'),
('post_/api/v1/ris/report-template/get', 'post', '/api/v1/ris/report-template/get', 'Radiology'),
('get_/api/v1/ris/report-template/get', 'get', '/api/v1/ris/report-template/get', 'Radiology'),

('post_/api/v1/ris/resource-wise-access/get', 'post', '/api/v1/ris/resource-wise-access/get', 'Radiology'),
('post_/api/v1/ris/resource-wise-access/room', 'post', '/api/v1/ris/resource-wise-access/room', 'Radiology'),

('post_/api/v1/ris/room/save', 'post', '/api/v1/ris/room/save', 'Radiology'),
('post_/api/v1/ris/room/get', 'post', '/api/v1/ris/room/get', 'Radiology'),

('post_/api/v1/ris/test-appointment/get-pending-patient-test', 'post', '/api/v1/ris/test-appointment/get-pending-patient-test', 'Radiology'),
('post_/api/v1/ris/test-appointment/get-patient-test', 'post', '/api/v1/ris/test-appointment/get-patient-test', 'Radiology'),
('post_/api/v1/ris/test-appointment/get-appointment-serial', 'post', '/api/v1/ris/test-appointment/get-appointment-serial', 'Radiology'),
('put_/api/v1/ris/test-appointment/confirm-booking', 'put', '/api/v1/ris/test-appointment/confirm-booking', 'Radiology'),
('put_/api/v1/ris/test-appointment/cancel-booking', 'put', '/api/v1/ris/test-appointment/cancel-booking', 'Radiology'),
('get_/api/v1/ris/test-appointment/serial-slip-print', 'get', '/api/v1/ris/test-appointment/serial-slip-print', 'Radiology'),
('post_/api/v1/ris/test-appointment/get-appointment-list', 'post', '/api/v1/ris/test-appointment/get-appointment-list', 'Radiology'),

('post_/api/v1/ris/test-image-taken/get-patient-test', 'post', '/api/v1/ris/test-image-taken/get-patient-test', 'Radiology'),
('put_/api/v1/ris/test-image-taken/confirm', 'put', '/api/v1/ris/test-image-taken/confirm', 'Radiology'),

('post_/api/v1/ris/test-integral/save', 'post', '/api/v1/ris/test-integral/save', 'Radiology'),
('delete_/api/v1/ris/test-integral/delete', 'delete', '/api/v1/ris/test-integral/delete', 'Radiology'),
('post_/api/v1/ris/test-integral/get', 'post', '/api/v1/ris/test-integral/get', 'Radiology'),
('get_/api/v1/ris/test-integral/get', 'get', '/api/v1/ris/test-integral/get', 'Radiology'),

('post_/api/v1/ris/test-integral-request/save', 'post', '/api/v1/ris/test-integral-request/save', 'Radiology'),

('post_/api/v1/ris/test-item/save', 'post', '/api/v1/ris/test-item/save', 'Radiology'),
('put_/api/v1/ris/test-item/update', 'put', '/api/v1/ris/test-item/update', 'Radiology'),
('delete_/api/v1/ris/test-item/delete', 'delete', '/api/v1/ris/test-item/delete', 'Radiology'),
('post_/api/v1/ris/test-item/get', 'post', '/api/v1/ris/test-item/get', 'Radiology'),
('get_/api/v1/ris/test-item/get', 'get', '/api/v1/ris/test-item/get', 'Radiology'),
('post_/api/v1/ris/test-item/get-by-ids-for-billing', 'post', '/api/v1/ris/test-item/get-by-ids-for-billing', 'Radiology'),
('post_/api/v1/ris/test-item/get-by-name-for-billing', 'post', '/api/v1/ris/test-item/get-by-name-for-billing', 'Radiology'),
('post_/api/v1/ris/test-item/get-by-name-for-prescription', 'post', '/api/v1/ris/test-item/get-by-name-for-prescription', 'Radiology'),
('post_/api/v1/ris/test-item/get-test', 'post', '/api/v1/ris/test-item/get-test', 'Radiology'),
('get_/api/v1/ris/test-item/get-test', 'get', '/api/v1/ris/test-item/get-test', 'Radiology'),
('post_/api/v1/ris/test-item/get-by-department-for-billing', 'post', '/api/v1/ris/test-item/get-by-department-for-billing', 'Radiology'),
('post_/api/v1/ris/test-item/search', 'post', '/api/v1/ris/test-item/search', 'Radiology'),

('post_/api/v1/ris/test-reporting/get-patient-test', 'post', '/api/v1/ris/test-reporting/get-patient-test', 'Radiology'),
('get_/api/v1/ris/test-reporting/get-patient-test', 'get', '/api/v1/ris/test-reporting/get-patient-test', 'Radiology'),
('put_/api/v1/ris/test-reporting/image-recapture', 'put', '/api/v1/ris/test-reporting/image-recapture', 'Radiology'),
('post_/api/v1/ris/test-reporting/save-test-report', 'post', '/api/v1/ris/test-reporting/save-test-report', 'Radiology');

INSERT INTO reg_api_info (id, method, uri, moduleEnumKey) VALUES
('post_/api/v1/lis/analyzer-attribute-aligning', 'post', '/api/v1/lis/analyzer-attribute-aligning', 'Pathology'),
('put_/api/v1/lis/analyzer-attribute-aligning', 'put', '/api/v1/lis/analyzer-attribute-aligning', 'Pathology'),
('delete_/api/v1/lis/analyzer-attribute-aligning', 'delete', '/api/v1/lis/analyzer-attribute-aligning', 'Pathology'),
('get_/api/v1/lis/analyzer-attribute-aligning', 'get', '/api/v1/lis/analyzer-attribute-aligning', 'Pathology'),
('post_/api/v1/lis/analyzer-attribute-aligning/search', 'post', '/api/v1/lis/analyzer-attribute-aligning/search', 'Pathology'),

('post_/api/v1/lis/analyzer-attribute', 'post', '/api/v1/lis/analyzer-attribute', 'Pathology'),
('put_/api/v1/lis/analyzer-attribute', 'put', '/api/v1/lis/analyzer-attribute', 'Pathology'),
('delete_/api/v1/lis/analyzer-attribute', 'delete', '/api/v1/lis/analyzer-attribute', 'Pathology'),
('get_/api/v1/lis/analyzer-attribute', 'get', '/api/v1/lis/analyzer-attribute', 'Pathology'),
('get_/api/v1/lis/analyzer-attribute', 'get', '/api/v1/lis/analyzer-attribute', 'Pathology'),
('get_/api/v1/lis/analyzer-attribute/find-by-analyzer/{id}', 'get', '/api/v1/lis/analyzer-attribute/find-by-analyzer/{id}', 'Pathology'),
('post_/api/v1/lis/analyzer-attribute/search', 'post', '/api/v1/lis/analyzer-attribute/search', 'Pathology'),
('get_/api/v1/lis/analyzer-attribute/all', 'get', '/api/v1/lis/analyzer-attribute/all', 'Pathology'),

('post_/api/v1/lis/analyzer', 'post', '/api/v1/lis/analyzer', 'Pathology'),
('put_/api/v1/lis/analyzer', 'put', '/api/v1/lis/analyzer', 'Pathology'),
('delete_/api/v1/lis/analyzer', 'delete', '/api/v1/lis/analyzer', 'Pathology'),
('get_/api/v1/lis/analyzer', 'get', '/api/v1/lis/analyzer', 'Pathology'),
('post_/api/v1/lis/analyzer/search', 'post', '/api/v1/lis/analyzer/search', 'Pathology'),
('get_/api/v1/lis/analyzer/all', 'get', '/api/v1/lis/analyzer/all', 'Pathology'),

('post_/api/v1/lis/employee-privilege/get-by-privilege', 'post', '/api/v1/lis/employee-privilege/get-by-privilege', 'Pathology'),

('post_/api/v1/lis/microbiology-misc-setup', 'post', '/api/v1/lis/microbiology-misc-setup', 'Pathology'),
('put_/api/v1/lis/microbiology-misc-setup', 'put', '/api/v1/lis/microbiology-misc-setup', 'Pathology'),
('get_/api/v1/lis/microbiology-misc-setup', 'get', '/api/v1/lis/microbiology-misc-setup', 'Pathology'),
('get_/api/v1/lis/microbiology-misc-setup/all', 'get', '/api/v1/lis/microbiology-misc-setup/all', 'Pathology'),
('get_/api/v1/lis/microbiology-misc-setup/by-key', 'get', '/api/v1/lis/microbiology-misc-setup/by-key', 'Pathology'),
('get_/api/v1/lis/microbiology-misc-setup/by-indicator', 'get', '/api/v1/lis/microbiology-misc-setup/by-indicator', 'Pathology'),
('get_/api/v1/lis/microbiology-misc-setup/by-key-indicator', 'get', '/api/v1/lis/microbiology-misc-setup/by-key-indicator', 'Pathology'),
('delete_/api/v1/lis/microbiology-misc-setup', 'delete', '/api/v1/lis/microbiology-misc-setup', 'Pathology'),
('post_/api/v1/lis/microbiology-misc-setup/search', 'post', '/api/v1/lis/microbiology-misc-setup/search', 'Pathology'),

('post_/api/v1/lis/microbiology-result', 'post', '/api/v1/lis/microbiology-result', 'Pathology'),
('put_/api/v1/lis/microbiology-result', 'put', '/api/v1/lis/microbiology-result', 'Pathology'),
('get_/api/v1/lis/microbiology-result/by-patient-test-detail', 'get', '/api/v1/lis/microbiology-result/by-patient-test-detail', 'Pathology'),

('post_/api/v1/lis/patient-test', 'post', '/api/v1/lis/patient-test', 'Pathology'),
('put_/api/v1/lis/patient-test', 'put', '/api/v1/lis/patient-test', 'Pathology'),
('delete_/api/v1/lis/patient-test', 'delete', '/api/v1/lis/patient-test', 'Pathology'),
('get_/api/v1/lis/patient-test', 'get', '/api/v1/lis/patient-test', 'Pathology'),
('get_/api/v1/lis/patient-test/by-test-detail-id', 'get', '/api/v1/lis/patient-test/by-test-detail-id', 'Pathology'),
('post_/api/v1/lis/patient-test/search-patient-test', 'post', '/api/v1/lis/patient-test/search-patient-test', 'Pathology'),

('post_/api/v1/lis/patient-test-detail', 'post', '/api/v1/lis/patient-test-detail', 'Pathology'),
('put_/api/v1/lis/patient-test-detail', 'put', '/api/v1/lis/patient-test-detail', 'Pathology'),
('delete_/api/v1/lis/patient-test-detail', 'delete', '/api/v1/lis/patient-test-detail', 'Pathology'),
('get_/api/v1/lis/patient-test-detail', 'get', '/api/v1/lis/patient-test-detail', 'Pathology'),
('post_/api/v1/lis/patient-test-detail/search-patient-test-detail', 'post', '/api/v1/lis/patient-test-detail/search-patient-test-detail', 'Pathology'),
('post_/api/v1/lis/patient-test-detail/list-search', 'post', '/api/v1/lis/patient-test-detail/list-search', 'Pathology'),
('post_/api/v1/lis/patient-test-detail/list-search-radiology', 'post', '/api/v1/lis/patient-test-detail/list-search-radiology', 'Pathology'),
('post_/api/v1/lis/patient-test-detail/generate-test-sample-barcode', 'post', '/api/v1/lis/patient-test-detail/generate-test-sample-barcode', 'Pathology'),
('put_/api/v1/lis/patient-test-detail/update-print', 'put', '/api/v1/lis/patient-test-detail/update-print', 'Pathology'),

('post_/api/v1/lis/patient-test-result', 'post', '/api/v1/lis/patient-test-result', 'Pathology'),
('put_/api/v1/lis/patient-test-result', 'put', '/api/v1/lis/patient-test-result', 'Pathology'),
('delete_/api/v1/lis/patient-test-result', 'delete', '/api/v1/lis/patient-test-result', 'Pathology'),
('get_/api/v1/lis/patient-test-result', 'get', '/api/v1/lis/patient-test-result', 'Pathology'),
('get_/api/v1/lis/patient-test-result/get-all', 'get', '/api/v1/lis/patient-test-result/get-all', 'Pathology'),
('post_/api/v1/lis/patient-test-result/result-entry', 'post', '/api/v1/lis/patient-test-result/result-entry', 'Pathology'),
('post_/api/v1/lis/patient-test-result/result-entry-addendum', 'post', '/api/v1/lis/patient-test-result/result-entry-addendum', 'Pathology'),
('post_/api/v1/lis/patient-test-result/generate-pathology-hematology-report', 'post', '/api/v1/lis/patient-test-result/generate-pathology-hematology-report', 'Pathology'),
('post_/api/v1/lis/patient-test-result/generate-pathology-hematology-report-preview', 'post', '/api/v1/lis/patient-test-result/generate-pathology-hematology-report-preview', 'Pathology'),
('post_/api/v1/lis/patient-test-result/generate-pathology-hematology-report-by-patient-test-detail-id', 'post', '/api/v1/lis/patient-test-result/generate-pathology-hematology-report-by-patient-test-detail-id', 'Pathology'),

('post_/api/v1/lis/patient-test-result-detail/get-reports', 'post', '/api/v1/lis/patient-test-result-detail/get-reports', 'Pathology'),
('post_/api/v1/lis/patient-test-result-detail/get-reports/microbiology', 'post', '/api/v1/lis/patient-test-result-detail/get-reports/microbiology', 'Pathology'),
('post_/api/v1/lis/patient-test-result-detail/update-test-status', 'post', '/api/v1/lis/patient-test-result-detail/update-test-status', 'Pathology'),
('post_/api/v1/lis/patient-test-result-detail/update-report-status', 'post', '/api/v1/lis/patient-test-result-detail/update-report-status', 'Pathology'),
('post_/api/v1/lis/patient-test-result-detail/save-entry', 'post', '/api/v1/lis/patient-test-result-detail/save-entry', 'Pathology'),

('get_/api/v1/lis/report-entry/get-report-detail', 'get', '/api/v1/lis/report-entry/get-report-detail', 'Pathology'),
('put_/api/v1/lis/report-entry/save-report-detail', 'put', '/api/v1/lis/report-entry/save-report-detail', 'Pathology'),

('get_/api/v1/lis/report-print/get', 'get', '/api/v1/lis/report-print/get', 'Pathology'),

('get_/api/v1/lis/report-template/get-test-department', 'get', '/api/v1/lis/report-template/get-test-department', 'Pathology'),
('get_/api/v1/lis/report-template/get-test', 'get', '/api/v1/lis/report-template/get-test', 'Pathology'),
('post_/api/v1/lis/report-template/save', 'post', '/api/v1/lis/report-template/save', 'Pathology'),
('post_/api/v1/lis/report-template/get', 'post', '/api/v1/lis/report-template/get', 'Pathology'),
('get_/api/v1/lis/report-template/get', 'get', '/api/v1/lis/report-template/get', 'Pathology'),

('post_/api/v1/lis/resource-wise-access', 'post', '/api/v1/lis/resource-wise-access', 'Pathology'),

('post_/api/v1/lis/room', 'post', '/api/v1/lis/room', 'Pathology'),
('put_/api/v1/lis/room', 'put', '/api/v1/lis/room', 'Pathology'),
('get_/api/v1/lis/room', 'get', '/api/v1/lis/room', 'Pathology'),
('post_/api/v1/lis/room/search', 'post', '/api/v1/lis/room/search', 'Pathology'),
('delete_/api/v1/lis/room', 'delete', '/api/v1/lis/room', 'Pathology'),
('post_/api/v1/lis/room/page', 'post', '/api/v1/lis/room/page', 'Pathology'),

('post_/api/v1/lis/sample-collection', 'post', '/api/v1/lis/sample-collection', 'Pathology'),
('post_/api/v1/lis/sample-collection/save', 'post', '/api/v1/lis/sample-collection/save', 'Pathology'),
('put_/api/v1/lis/sample-collection', 'put', '/api/v1/lis/sample-collection', 'Pathology'),
('delete_/api/v1/lis/sample-collection', 'delete', '/api/v1/lis/sample-collection', 'Pathology'),
('get_/api/v1/lis/sample-collection', 'get', '/api/v1/lis/sample-collection', 'Pathology'),
('post_/api/v1/lis/sample-collection/search', 'post', '/api/v1/lis/sample-collection/search', 'Pathology'),
('get_/api/v1/lis/sample-collection/sample-received', 'get', '/api/v1/lis/sample-collection/sample-received', 'Pathology'),
('get_/api/v1/lis/sample-collection/sample-recollect', 'get', '/api/v1/lis/sample-collection/sample-recollect', 'Pathology'),

('post_/api/v1/lis/test-item-attribute', 'post', '/api/v1/lis/test-item-attribute', 'Pathology'),
('put_/api/v1/lis/test-item-attribute', 'put', '/api/v1/lis/test-item-attribute', 'Pathology'),
('get_/api/v1/lis/test-item-attribute', 'get', '/api/v1/lis/test-item-attribute', 'Pathology'),
('post_/api/v1/lis/test-item-attribute/search', 'post', '/api/v1/lis/test-item-attribute/search', 'Pathology'),
('get_/api/v1/lis/test-item-attribute/get-all', 'get', '/api/v1/lis/test-item-attribute/get-all', 'Pathology'),
('get_/api/v1/lis/test-item-attribute/get-all/by-test-item-id', 'get', '/api/v1/lis/test-item-attribute/get-all/by-test-item-id', 'Pathology'),
('delete_/api/v1/lis/test-item-attribute', 'delete', '/api/v1/lis/test-item-attribute', 'Pathology'),

('post_/api/v1/lis/test-item-attribute-group', 'post', '/api/v1/lis/test-item-attribute-group', 'Pathology'),
('put_/api/v1/lis/test-item-attribute-group', 'put', '/api/v1/lis/test-item-attribute-group', 'Pathology'),
('get_/api/v1/lis/test-item-attribute-group', 'get', '/api/v1/lis/test-item-attribute-group', 'Pathology'),
('post_/api/v1/lis/test-item-attribute-group/search', 'post', '/api/v1/lis/test-item-attribute-group/search', 'Pathology'),
('get_/api/v1/lis/test-item-attribute-group/get-all', 'get', '/api/v1/lis/test-item-attribute-group/get-all', 'Pathology'),
('get_/api/v1/lis/test-item-attribute-group/get-all-enabled', 'get', '/api/v1/lis/test-item-attribute-group/get-all-enabled', 'Pathology'),
('delete_/api/v1/lis/test-item-attribute-group', 'delete', '/api/v1/lis/test-item-attribute-group', 'Pathology'),

('post_/api/v1/lis/test-item-setup', 'post', '/api/v1/lis/test-item-setup', 'Pathology'),
('post_/api/v1/lis/test-item-setup/search-for-billing', 'post', '/api/v1/lis/test-item-setup/search-for-billing', 'Pathology'),
('post_/api/v1/lis/test-item-setup/get-all-by-ids-for-billing', 'post', '/api/v1/lis/test-item-setup/get-all-by-ids-for-billing', 'Pathology'),
('put_/api/v1/lis/test-item-setup', 'put', '/api/v1/lis/test-item-setup', 'Pathology'),
('get_/api/v1/lis/test-item-setup', 'get', '/api/v1/lis/test-item-setup', 'Pathology'),
('post_/api/v1/lis/test-item-setup/search', 'post', '/api/v1/lis/test-item-setup/search', 'Pathology'),
('post_/api/v1/lis/test-item-setup/search/by-name', 'post', '/api/v1/lis/test-item-setup/search/by-name', 'Pathology'),
('get_/api/v1/lis/test-item-setup/get-all', 'get', '/api/v1/lis/test-item-setup/get-all', 'Pathology'),
('post_/api/v1/lis/test-item-setup/search/all-enabled', 'post', '/api/v1/lis/test-item-setup/search/all-enabled', 'Pathology'),
('delete_/api/v1/lis/test-item-setup', 'delete', '/api/v1/lis/test-item-setup', 'Pathology'),
('post_/api/v1/lis/test-item-setup/search-test-item-for-prescription', 'post', '/api/v1/lis/test-item-setup/search-test-item-for-prescription', 'Pathology'),
('post_/api/v1/lis/test-item-setup/search-by-prescription', 'post', '/api/v1/lis/test-item-setup/search-by-prescription', 'Pathology'),

('post_/api/v1/lis/test-reference-value', 'post', '/api/v1/lis/test-reference-value', 'Pathology'),
('put_/api/v1/lis/test-reference-value', 'put', '/api/v1/lis/test-reference-value', 'Pathology'),
('delete_/api/v1/lis/test-reference-value', 'delete', '/api/v1/lis/test-reference-value', 'Pathology'),
('get_/api/v1/lis/test-reference-value', 'get', '/api/v1/lis/test-reference-value', 'Pathology'),
('post_/api/v1/lis/test-reference-value/search', 'post', '/api/v1/lis/test-reference-value/search', 'Pathology'),
('get_/api/v1/lis/test-reference-value/all', 'get', '/api/v1/lis/test-reference-value/all', 'Pathology'),
('get_/api/v1/lis/test-reference-value/all-by-test-item_attribute-id', 'get', '/api/v1/lis/test-reference-value/all-by-test-item_attribute-id', 'Pathology'),

('post_/api/v1/lis/test-sample-container-setup', 'post', '/api/v1/lis/test-sample-container-setup', 'Pathology'),
('put_/api/v1/lis/test-sample-container-setup', 'put', '/api/v1/lis/test-sample-container-setup', 'Pathology'),
('get_/api/v1/lis/test-sample-container-setup', 'get', '/api/v1/lis/test-sample-container-setup', 'Pathology'),
('post_/api/v1/lis/test-sample-container-setup/search', 'post', '/api/v1/lis/test-sample-container-setup/search', 'Pathology'),
('get_/api/v1/lis/test-sample-container-setup/get-all', 'get', '/api/v1/lis/test-sample-container-setup/get-all', 'Pathology'),
('delete_/api/v1/lis/test-sample-container-setup', 'delete', '/api/v1/lis/test-sample-container-setup', 'Pathology'),

('post_/api/v1/lis/test-sample-setup', 'post', '/api/v1/lis/test-sample-setup', 'Pathology'),
('put_/api/v1/lis/test-sample-setup', 'put', '/api/v1/lis/test-sample-setup', 'Pathology'),
('get_/api/v1/lis/test-sample-setup', 'get', '/api/v1/lis/test-sample-setup', 'Pathology'),
('get_/api/v1/lis/test-sample-setup/all', 'get', '/api/v1/lis/test-sample-setup/all', 'Pathology'),
('get_/api/v1/lis/test-sample-setup/all-enabled', 'get', '/api/v1/lis/test-sample-setup/all-enabled', 'Pathology'),
('post_/api/v1/lis/test-sample-setup/search', 'post', '/api/v1/lis/test-sample-setup/search', 'Pathology'),
('delete_/api/v1/lis/test-sample-setup', 'delete', '/api/v1/lis/test-sample-setup', 'Pathology'),

('post_/api/v1/lis/test-template-setup', 'post', '/api/v1/lis/test-template-setup', 'Pathology'),
('put_/api/v1/lis/test-template-setup', 'put', '/api/v1/lis/test-template-setup', 'Pathology'),
('get_/api/v1/lis/test-template-setup', 'get', '/api/v1/lis/test-template-setup', 'Pathology'),
('post_/api/v1/lis/test-template-setup/search', 'post', '/api/v1/lis/test-template-setup/search', 'Pathology'),
('get_/api/v1/lis/test-template-setup/get-all', 'get', '/api/v1/lis/test-template-setup/get-all', 'Pathology'),
('get_/api/v1/lis/test-template-setup/get-all-parent', 'get', '/api/v1/lis/test-template-setup/get-all-parent', 'Pathology'),
('get_/api/v1/lis/test-template-setup/get-all-enabled', 'get', '/api/v1/lis/test-template-setup/get-all-enabled', 'Pathology'),
('delete_/api/v1/lis/test-template-setup', 'delete', '/api/v1/lis/test-template-setup', 'Pathology');

