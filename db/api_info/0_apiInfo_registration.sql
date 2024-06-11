
call insert_reg_api_info('post_/api/v1/registration/registration-dashboard/total-registration', 'post', '/api/v1/registration/registration-dashboard/total-registration', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/registration-dashboard/patient-type/total-registration', 'post', '/api/v1/registration/registration-dashboard/patient-type/total-registration', 'Registration');
call insert_reg_api_info('post_/api/v1/opd/ticket-dashboard/total-ticket', 'post', '/api/v1/opd/ticket-dashboard/total-ticket', 'Registration');
call insert_reg_api_info('post_/api/v1/opd/ticket-dashboard/department/total-ticket', 'post', '/api/v1/opd/ticket-dashboard/department/total-ticket', 'Registration');
call insert_reg_api_info('post_/api/v1/opd/appointment-dashboard/total-appointment', 'post', '/api/v1/opd/appointment-dashboard/total-appointment', 'Registration');
call insert_reg_api_info('post_/api/v1/opd/appointment-dashboard/department/total-appointment', 'post', '/api/v1/opd/appointment-dashboard/department/total-appointment', 'Registration');
call insert_reg_api_info('post_/api/v1/opd/prescription-dashboard/total-prescription', 'post', '/api/v1/opd/prescription-dashboard/total-prescription', 'Registration');
call insert_reg_api_info('post_/api/v1/opd/prescription-dashboard/doctor/total-prescription', 'post', '/api/v1/opd/prescription-dashboard/doctor/total-prescription', 'Registration');
call insert_reg_api_info('post_/api/v1/opd/prescription-dashboard/department/total-prescription', 'post', '/api/v1/opd/prescription-dashboard/department/total-prescription', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/api-info/search', 'post', '/api/v1/registration/api-info/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/api-info/search/by-role-api-info', 'post', '/api/v1/registration/api-info/search/by-role-api-info', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/api-info/save-list', 'post', '/api/v1/registration/api-info/save-list', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/queue-display-doctor', 'post', '/api/v1/registration/queue-display-doctor', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/queue-display-doctor', 'put', '/api/v1/registration/queue-display-doctor', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/queue-display-doctor/search', 'post', '/api/v1/registration/queue-display-doctor/search', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/queue-display-room', 'post', '/api/v1/registration/queue-display-room', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/queue-display-room/getQueueDisplayWithDepartment', 'post', '/api/v1/registration/queue-display-room/getQueueDisplayWithDepartment', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/branch', 'post', '/api/v1/registration/branch', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/branch', 'put', '/api/v1/registration/branch', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/branch', 'delete', '/api/v1/registration/branch', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/branch/search', 'post', '/api/v1/registration/branch/search', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/department', 'post', '/api/v1/registration/department', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/department', 'put', '/api/v1/registration/department', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/department', 'delete', '/api/v1/registration/department', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/department/search', 'post', '/api/v1/registration/department/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/department/patient/search', 'post', '/api/v1/registration/department/patient/search', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/department-room', 'post', '/api/v1/registration/department-room', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/department-room/search-with-department-room', 'post', '/api/v1/registration/department-room/search-with-department-room', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/department-room/search', 'post', '/api/v1/registration/department-room/search', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/department-room/getByCurrentEmployee', 'get', '/api/v1/registration/department-room/getByCurrentEmployee', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/department-room/department', 'get', '/api/v1/registration/department-room/department', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/employee', 'post', '/api/v1/registration/employee', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/employee', 'put', '/api/v1/registration/employee', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/employee', 'delete', '/api/v1/registration/employee', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/employee', 'get', '/api/v1/registration/employee', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee/search', 'post', '/api/v1/registration/employee/search', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/employee/employeeTypeList', 'get', '/api/v1/registration/employee/employeeTypeList', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/employee/profile', 'put', '/api/v1/registration/employee/profile', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/employee-department', 'post', '/api/v1/registration/employee-department', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/employee-department', 'delete', '/api/v1/registration/employee-department', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-department/search/with-employee-and-department', 'post', '/api/v1/registration/employee-department/search/with-employee-and-department', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/save', 'post', '/api/v1/registration/employee-resource-wise-access/save', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/employee-resource-wise-access/update', 'put', '/api/v1/registration/employee-resource-wise-access/update', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/employee-resource-wise-access/update-default', 'put', '/api/v1/registration/employee-resource-wise-access/update-default', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/delete', 'post', '/api/v1/registration/employee-resource-wise-access/delete', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/search', 'post', '/api/v1/registration/employee-resource-wise-access/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/search-by-resource', 'post', '/api/v1/registration/employee-resource-wise-access/search-by-resource', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/employee-resource-wise-access/branchListByCurrentEmployee', 'get', '/api/v1/registration/employee-resource-wise-access/branchListByCurrentEmployee', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/employee-resource-wise-access/employeeListByBranchList', 'get', '/api/v1/registration/employee-resource-wise-access/employeeListByBranchList', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/departmentListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/departmentListByCurrentEmployee', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/employeeListByDepartmentList', 'post', '/api/v1/registration/employee-resource-wise-access/employeeListByDepartmentList', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployeeAndDepartment', 'post', '/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployeeAndDepartment', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/roomListByCurrentEmployee', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/employee-wise-room', 'post', '/api/v1/registration/employee-resource-wise-access/employee-wise-room', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/employeeListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/employeeListByCurrentEmployee', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/employee-wise-employee', 'post', '/api/v1/registration/employee-resource-wise-access/employee-wise-employee', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/storeListByCurrentEmployee', 'post', '/api/v1/registration/employee-resource-wise-access/storeListByCurrentEmployee', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/employee-wise-store', 'post', '/api/v1/registration/employee-resource-wise-access/employee-wise-store', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-resource-wise-access/authority-transfer-save', 'post', '/api/v1/registration/employee-resource-wise-access/authority-transfer-save', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/employee-resource-wise-access/authority-transfer-update', 'put', '/api/v1/registration/employee-resource-wise-access/authority-transfer-update', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/employee-resource-wise-access/id', 'get', '/api/v1/registration/employee-resource-wise-access/id', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/employee-role', 'post', '/api/v1/registration/employee-role', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-role/saveEmployeeWithSystemAdminRole', 'post', '/api/v1/registration/employee-role/saveEmployeeWithSystemAdminRole', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/employee-role', 'delete', '/api/v1/registration/employee-role', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-role/search/with-employee-and-role', 'post', '/api/v1/registration/employee-role/search/with-employee-and-role', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/file-upload-download/prescription-file-upload', 'post', '/api/v1/registration/file-upload-download/prescription-file-upload', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/employee-signature-upload', 'post', '/api/v1/registration/file-upload-download/employee-signature-upload', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/invoice-refund-document-upload', 'post', '/api/v1/registration/file-upload-download/invoice-refund-document-upload', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/patient-police-case-file-upload', 'post', '/api/v1/registration/file-upload-download/patient-police-case-file-upload', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/patient-icu-consent-file', 'post', '/api/v1/registration/file-upload-download/patient-icu-consent-file', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/opd-bill-collection-file', 'post', '/api/v1/registration/file-upload-download/opd-bill-collection-file', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/file-upload-download/download', 'get', '/api/v1/registration/file-upload-download/download', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/employee-profile-image-upload', 'post', '/api/v1/registration/file-upload-download/employee-profile-image-upload', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/patient-death-registration-nid_verify-file-upload', 'post', '/api/v1/registration/file-upload-download/patient-death-registration-nid_verify-file-upload', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/out-sample-file-upload', 'post', '/api/v1/registration/file-upload-download/out-sample-file-upload', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/death-declaration-file-upload', 'post', '/api/v1/registration/file-upload-download/death-declaration-file-upload', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/file-upload-download/employee-profile-image-download', 'get', '/api/v1/registration/file-upload-download/death-declaration-file-upload', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/forget-password', 'post', '/api/v1/registration/forget-password', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/forget-password/code-verify', 'post', '/api/v1/registration/forget-password/code-verify', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/forget-password/reset-password', 'post', '/api/v1/registration/forget-password/reset-password', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/lookup-detail', 'post', '/api/v1/registration/lookup-detail', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/lookup-detail', 'put', '/api/v1/registration/lookup-detail', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/lookup-detail', 'delete', '/api/v1/registration/lookup-detail', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/lookup-detail/byEnumKeyList', 'post', '/api/v1/registration/lookup-detail/byEnumKeyList', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/lookup-detail/patient/byEnumKeyList', 'post', '/api/v1/registration/lookup-detail/patient/byEnumKeyList', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/lookup-detail/search', 'post', '/api/v1/registration/lookup-detail/search', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/lookup-detail-relation', 'post', '/api/v1/registration/lookup-detail-relation', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/lookup-detail-relation', 'put', '/api/v1/registration/lookup-detail-relation', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/lookup-detail-relation', 'delete', '/api/v1/registration/lookup-detail-relation', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/lookup-detail-relation/search', 'post', '/api/v1/registration/lookup-detail-relation/search', 'Registration');

call insert_reg_api_info('get_/api/v1/registration/lookup-enum', 'get', '/api/v1/registration/lookup-enum', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/lookup-enum-relation-enum/search', 'post', '/api/v1/registration/lookup-enum-relation-enum/search', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/patient-account', 'post', '/api/v1/registration/patient-account', 'Registration');
call insert_reg_api_info('get/api/v1/registration/patient-account', 'get', '/api/v1/registration/patient-account', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-account/is-exist', 'post', '/api/v1/registration/patient-account/is-exist', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-account/send-otp', 'post', '/api/v1/registration/patient-account/send-otp', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-account/send-forget-password-otp', 'post', '/api/v1/registration/patient-account/send-forget-password-otp', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-account/verify-otp', 'post', '/api/v1/registration/patient-account/verify-otp', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-account/verify-forget-password-otp', 'post', '/api/v1/registration/patient-account/verify-forget-password-otp', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-account/forget-password-update', 'post', '/api/v1/registration/patient-account/forget-password-update', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-account/update-password', 'post', '/api/v1/registration/patient-account/update-password', 'Registration');

call insert_reg_api_info('delete_/api/v1/registration/patient-reg-doc', 'delete', '/api/v1/registration/patient-reg-doc', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/patient-reg-info-for-nid-verify', 'post', '/api/v1/registration/patient-reg-info-for-nid-verify', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info', 'post', '/api/v1/registration/patient-reg-info', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/patient-reg-info', 'put', '/api/v1/registration/patient-reg-info', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/patient-reg-info/privilege-status', 'put', '/api/v1/registration/patient-reg-info/privilege-status', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/patient-reg-info', 'delete', '/api/v1/registration/patient-reg-info', 'Registration');

call insert_reg_api_info('get_/api/v1/registration/patient-reg-info', 'get', '/api/v1/registration/patient-reg-info', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/findOne', 'post', '/api/v1/registration/patient-reg-info/findOne', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/search', 'post', '/api/v1/registration/patient-reg-info/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/patient/search', 'post', '/api/v1/registration/patient-reg-info/patient/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/search-with-account', 'post', '/api/v1/registration/patient-reg-info/search-with-account', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/search-with-account-doc', 'post', '/api/v1/registration/patient-reg-info/search-with-account-doc', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/search-with-doc', 'post', '/api/v1/registration/patient-reg-info/search-with-doc', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/registrationTypeList', 'get', '/api/v1/registration/patient-reg-info/registrationTypeList', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/patient/registrationTypeList', 'get', '/api/v1/registration/patient-reg-info/patient/registrationTypeList', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/patientRelationTypeList', 'get', '/api/v1/registration/patient-reg-info/patientRelationTypeList', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/patient/patientRelationTypeList', 'get', '/api/v1/registration/patient-reg-info/patient/patientRelationTypeList', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/patientTypeList', 'get', '/api/v1/registration/patient-reg-info/patientTypeList', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/profile-image', 'post', '/api/v1/registration/patient-reg-info/profile-image', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/profile-image', 'get', '/api/v1/registration/patient-reg-info/profile-image', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/registration-doc', 'post', '/api/v1/registration/patient-reg-info/registration-doc', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/registration-doc', 'get', '/api/v1/registration/patient-reg-info/registration-doc', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/download-id-card', 'get', '/api/v1/registration/patient-reg-info/download-id-card', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/download-id-card-laser', 'get', '/api/v1/registration/patient-reg-info/download-id-card-laser', 'Registration');


call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/by-patient', 'post', '/api/v1/registration/patient-reg-info/by-patient', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/patient-reg-info/by-patient', 'put', '/api/v1/registration/patient-reg-info/by-patient', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/patient-reg-info/update-relationship/by-patient', 'put', '/api/v1/registration/patient-reg-info/update-relationship/by-patient', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/by-patient/search', 'post', '/api/v1/registration/patient-reg-info/by-patient/search', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/by-patient/registrationTypeList', 'get', '/api/v1/registration/patient-reg-info/by-patient/registrationTypeList', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/by-patient/patientRelationTypeList', 'get', '/api/v1/registration/patient-reg-info/by-patient/patientRelationTypeList', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info/by-patient/patientTypeList', 'get', '/api/v1/registration/patient-reg-info/by-patient/patientTypeList', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/patient-reg-info/emergency-registered-patient-list', 'post', '/api/v1/registration/patient-reg-info/emergency-registered-patient-list', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/role-api-info/save/list', 'post', '/api/v1/registration/role-api-info/save/list', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/role-api-info', 'post', '/api/v1/registration/role-api-info', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/role-api-info', 'put', '/api/v1/registration/role-api-info', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/role-api-info', 'delete', '/api/v1/registration/role-api-info', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/role-api-info/search', 'post', '/api/v1/registration/role-api-info/search', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/role', 'post', '/api/v1/registration/role', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/role', 'put', '/api/v1/registration/role', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/role', 'delete', '/api/v1/registration/role', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/role/search', 'post', '/api/v1/registration/role/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/role/current-employee-role', 'post', '/api/v1/registration/role/current-employee-role', 'Registration');

call insert_reg_api_info('post_/api/v1/registration/room', 'post', '/api/v1/registration/room', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/room', 'put', '/api/v1/registration/room', 'Registration');
call insert_reg_api_info('delete_/api/v1/registration/room', 'delete', '/api/v1/registration/room', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/room', 'get', '/api/v1/registration/room', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/room/search', 'post', '/api/v1/registration/room/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/room/searchWithDepartment', 'post', '/api/v1/registration/room/searchWithDepartment', 'Registration');
call insert_reg_api_info('get_/api/v1/registration/room/department', 'get', '/api/v1/registration/room/department', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/shift/search', 'post', '/api/v1/registration/shift/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/shift', 'post', '/api/v1/registration/shift', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-roaster/search', 'post', '/api/v1/registration/employee-roaster/search', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/employee-roaster', 'post', '/api/v1/registration/employee-roaster', 'Registration');
call insert_reg_api_info('put_/api/v1/registration/employee-roaster', 'put', '/api/v1/registration/employee-roaster', 'Registration');
call insert_reg_api_info('post_/api/v1/registration/dghs-employee/update-single-employee-info', 'post', '/api/v1/registration/dghs-employee/update-single-employee-info', 'Registration');


call insert_reg_api_info('post_/api/v1/registration/registration-report/employee-roaster', 'post', '/api/v1/registration/registration-report/employee-roaster', 'Registration');
