
call insert_reg_api_info('post_/api/v1/ris/patient-test/save-billing-invoice', 'post', '/api/v1/ris/patient-test/save-billing-invoice', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/patient-test/get-billing-invoice', 'post', '/api/v1/ris/patient-test/get-billing-invoice', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/patient-test/patient-test-detail-for-ehr', 'post', '/api/v1/ris/patient-test/patient-test-detail-for-ehr', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/patient-test-detail/search', 'post', '/api/v1/ris/patient-test-detail/search', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/patient-test-detail/search/with-radiology-test', 'post', '/api/v1/ris/patient-test-detail/search/with-radiology-test', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/report/show-detail', 'post', '/api/v1/ris/report/show-detail', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/report/show-summary', 'post', '/api/v1/ris/report/show-summary', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/report-delivery/get-test-report', 'post', '/api/v1/ris/report-delivery/get-test-report', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/report-delivery/confirm-auto', 'put', '/api/v1/ris/report-delivery/confirm-auto', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/report-delivery/update-report-status', 'put', '/api/v1/ris/report-delivery/update-report-status', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/report-delivery/confirm', 'put', '/api/v1/ris/report-delivery/confirm', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/report-print/get-patient-test', 'post', '/api/v1/ris/report-print/get-patient-test', 'Radiology');
call insert_reg_api_info('get_/api/v1/ris/report-print/print', 'get', '/api/v1/ris/report-print/print', 'Radiology');

call insert_reg_api_info('get_/api/v1/ris/report-template/get-item-department', 'get', '/api/v1/ris/report-template/get-item-department', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/report-template/save', 'post', '/api/v1/ris/report-template/save', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/report-template/get', 'post', '/api/v1/ris/report-template/get', 'Radiology');
call insert_reg_api_info('get_/api/v1/ris/report-template/get', 'get', '/api/v1/ris/report-template/get', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/resource-wise-access/get', 'post', '/api/v1/ris/resource-wise-access/get', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/resource-wise-access/room', 'post', '/api/v1/ris/resource-wise-access/room', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/room/save', 'post', '/api/v1/ris/room/save', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/room/get', 'post', '/api/v1/ris/room/get', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/test-appointment/get-pending-patient-test', 'post', '/api/v1/ris/test-appointment/get-pending-patient-test', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test-appointment/get-patient-test-with-detail', 'post', '/api/v1/ris/test-appointment/get-patient-test-with-detail', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test-appointment/get-appointment-serial', 'post', '/api/v1/ris/test-appointment/get-appointment-serial', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/test-appointment/confirm-booking', 'put', '/api/v1/ris/test-appointment/confirm-booking', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/test-appointment/cancel-booking', 'put', '/api/v1/ris/test-appointment/cancel-booking', 'Radiology');
call insert_reg_api_info('get_/api/v1/ris/test-appointment/serial-slip-print', 'get', '/api/v1/ris/test-appointment/serial-slip-print', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test-appointment/get-appointment-list', 'post', '/api/v1/ris/test-appointment/get-appointment-list', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/test/save', 'post', '/api/v1/ris/test/save', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/test/update', 'put', '/api/v1/ris/test/update', 'Radiology');
call insert_reg_api_info('delete_/api/v1/ris/test/delete', 'delete', '/api/v1/ris/test/delete', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test/get', 'post', '/api/v1/ris/test/get', 'Radiology');
call insert_reg_api_info('get_/api/v1/ris/test/get', 'get', '/api/v1/ris/test/get', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test/get-by-name-for-prescription', 'post', '/api/v1/ris/test/get-by-name-for-prescription', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test/get-test', 'post', '/api/v1/ris/test/get-test', 'Radiology');
call insert_reg_api_info('get_/api/v1/ris/test/get-test', 'get', '/api/v1/ris/test/get-test', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test/search', 'post', '/api/v1/ris/test/search', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test/test-detail-for-billing', 'post', '/api/v1/ris/test/test-detail-for-billing', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test/test-detail-for-ipd-billing', 'post', '/api/v1/ris/test/test-detail-for-ipd-billing', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/test-image-taken/get-patient-test', 'post', '/api/v1/ris/test-image-taken/get-patient-test', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/test-image-taken/confirm', 'put', '/api/v1/ris/test-image-taken/confirm', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/test-integral/save', 'post', '/api/v1/ris/test-integral/save', 'Radiology');
call insert_reg_api_info('delete_/api/v1/ris/test-integral/delete', 'delete', '/api/v1/ris/test-integral/delete', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test-integral/search', 'post', '/api/v1/ris/test-integral/search', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test-integral/get', 'post', '/api/v1/ris/test-integral/get', 'Radiology');
call insert_reg_api_info('get_/api/v1/ris/test-integral/get', 'get', '/api/v1/ris/test-integral/get', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/test-integral-request/save', 'post', '/api/v1/ris/test-integral-request/save', 'Radiology');

call insert_reg_api_info('post_/api/v1/ris/test-reporting/get-patient-test', 'post', '/api/v1/ris/test-reporting/get-patient-test', 'Radiology');
call insert_reg_api_info('get_/api/v1/ris/test-reporting/get-patient-test', 'get', '/api/v1/ris/test-reporting/get-patient-test', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/test-reporting/image-recapture', 'put', '/api/v1/ris/test-reporting/image-recapture', 'Radiology');
call insert_reg_api_info('put_/api/v1/ris/test-reporting/save-test-report', 'put', '/api/v1/ris/test-reporting/save-test-report', 'Radiology');
call insert_reg_api_info('post_/api/v1/ris/test-integral/search-for-billing-without-prescription', 'post', '/api/v1/ris/test-integral/search-for-billing-without-prescription', 'Radiology');

