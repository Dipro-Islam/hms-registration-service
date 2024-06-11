call insert_reg_api_info('post_/api/v1/clinical/icu-request/search', 'post', '/api/v1/clinical/icu-request/search', 'Clinical');
call insert_reg_api_info('post_/api/v1/opd/ipd-referred-info/search', 'post', '/api/v1/opd/ipd-referred-info/search', 'OPD');

call insert_reg_api_info('post_/api/v1/billing/opd-invoice-without-prescription/laboratory', 'post', '/api/v1/billing/opd-invoice-without-prescription/laboratory', 'Billing');
call insert_reg_api_info('post_/api/v1/ris/test-integral/search-for-billing-without-prescription', 'post', '/api/v1/ris/test-integral/search-for-billing-without-prescription', 'Radiology');

call insert_reg_api_info('post_/api/v1/billing/opd-invoice-without-prescription/other-invoice', 'post', '/api/v1/billing/opd-invoice-without-prescription/other-invoice', 'Billing');
call insert_reg_api_info('post_/api/v1/ris/test-integral/search-for-billing-without-prescription', 'post', '/api/v1/ris/test-integral/search-for-billing-without-prescription', 'Radiology');

call insert_reg_api_info('put_/api/v1/clinical/ot-requisition/update-ot-confirmed','put','/api/v1/clinical/ot-requisition/update-ot-confirmed','Clinical');
call insert_reg_api_info('put_/api/v1/clinical/ot-requisition/update-ot-reject','put','/api/v1/clinical/ot-requisition/update-ot-reject','Clinical');
call insert_reg_api_info('post_/api/v1/clinical/ot-anaesthesia-consent-form/search','post','/api/v1/clinical/ot-anaesthesia-consent-form/search','Clinical');
call insert_reg_api_info('get_/api/v1/clinical/ot-anaesthesia-consent-form/print-ot-anaesthesia-consent-form','get','/api/v1/clinical/ot-anaesthesia-consent-form/print-ot-anaesthesia-consent-form','Clinical');
call insert_reg_api_info('post_/api/v1/clinical/ot-pre-anaesthesia-check/search','post','/api/v1/clinical/ot-pre-anaesthesia-check/search','Clinical');
call insert_reg_api_info('get_/api/v1/clinical/ot-pre-anaesthesia-check/print-anaesthetic-record','get','/api/v1/clinical/ot-pre-anaesthesia-check/print-anaesthetic-record','Clinical');
call insert_reg_api_info('put_/api/v1/clinical/ot-requisition/update-ot-fit-and-unfit','put','/api/v1/clinical/ot-requisition/update-ot-fit-and-unfit','Clinical');
call insert_reg_api_info('put_/api/v1/clinical/ot-requisition/update-ot-ongoing','put','/api/v1/clinical/ot-requisition/update-ot-ongoing','Clinical');
call insert_reg_api_info('put_/api/v1/clinical/ot-requisition/update-ot-requisition-for-ot-reception-completed','put','/api/v1/clinical/ot-requisition/update-ot-requisition-for-ot-reception-completed','Clinical');
call insert_reg_api_info('post_/api/v1/clinical/transfer-request/ot-transfer-request-aggregating','post','/api/v1/clinical/transfer-request/ot-transfer-request-aggregating','Clinical');
call insert_reg_api_info('put_/api/v1/clinical/minor-ot-queue/update-result','put','/api/v1/clinical/minor-ot-queue/update-result','Clinical');
call insert_reg_api_info('post_/api/v1/clinical/death-declaration-info/search','post','/api/v1/clinical/death-declaration-info/search','Clinical');
call insert_reg_api_info('post_/api/v1/clinical/patient-death-registration','post','/api/v1/clinical/patient-death-registration','Clinical');
call insert_reg_api_info('get_/api/v1/registration/patient-reg-info','get','/api/v1/registration/patient-reg-info','Registration');
call insert_reg_api_info('post_/api/v1/registration/file-upload-download/death-declaration-file-upload','post','/api/v1/registration/file-upload-download/death-declaration-file-upload','Registration');
call insert_reg_api_info('post_/api/v1/file/file-upload/patient-ipd-register-file-upload','post','/api/v1/file/file-upload/patient-ipd-register-file-upload','File');
call insert_reg_api_info('post_/api/v1/clinical/record-room-patient-registration','post','/api/v1/clinical/record-room-patient-registration','Clinical');
call insert_reg_api_info('post_/api/v1/clinical/record-room-patient-registration/search','post','/api/v1/clinical/record-room-patient-registration/search','Clinical');
call insert_reg_api_info('post_/api/v1/file/file-upload/document-record-file-upload','post','/api/v1/file/file-upload/document-record-file-upload','File');

call insert_reg_api_info('post_/api/v1/billing/invoice-report/category-wise-sell-report-summary','post','/api/v1/billing/invoice-report/category-wise-sell-report-detail','Billing');
call insert_reg_api_info('post_/api/v1/billing/invoice-report/category-wise-sell-report-detail','post','/api/v1/billing/invoice-report/category-wise-sell-report-detail','Billing');

call insert_reg_api_info('post_/api/v1/pharmacy/store-dashboard/item-wise-current-stock', 'post', '/api/v1/pharmacy/store-dashboard/item-wise-current-stock', 'Pharmacy');

call insert_reg_api_info('post_/api/v1/billing/budget-setup/search', 'post', '/api/v1/billing/budget-setup/search', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/account-setup/search', 'post', '/api/v1/billing/account-setup/search', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/expense/search', 'post', '/api/v1/billing/expense/search', 'Billing');

call insert_reg_api_info('post_/api/v1/billing/budget-setup', 'post', '/api/v1/billing/budget-setup', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/account-setup', 'post', '/api/v1/billing/account-setup', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/expense', 'post', '/api/v1/billing/expense', 'Billing');
call insert_reg_api_info('get_/api/v1/billing/expense', 'get', '/api/v1/billing/expense', 'Billing');

call insert_reg_api_info('delete_/api/v1/billing/account-setup', 'delete', '/api/v1/billing/account-setup', 'Billing');
call insert_reg_api_info('put_/api/v1/billing/account-setup', 'put', '/api/v1/billing/account-setup', 'Billing');
call insert_reg_api_info('put_/api/v1/billing/budget-setup', 'put', '/api/v1/billing/budget-setup', 'Billing');
call insert_reg_api_info('delete_/api/v1/billing/budget-setup', 'delete', '/api/v1/billing/budget-setup', 'Billing');
call insert_reg_api_info('delete_/api/v1/billing/expense', 'delete', '/api/v1/billing/expense', 'Billing');

call insert_reg_api_info('put_/api/v1/billing/expense', 'put', '/api/v1/billing/expense', 'Billing');
call insert_reg_api_info('delete_/api/v1/billing/challan-account-aligning', 'delete', '/api/v1/billing/challan-account-aligning', 'Billing');
call insert_reg_api_info('delete_/api/v1/billing/challan-account', 'delete', '/api/v1/billing/challan-account', 'Billing');


call insert_reg_api_info('post_/api/v1/clinical/record-room-file-retrieval-request/search', 'post', '/api/v1/clinical/record-room-file-retrieval-request/search', 'Clinical');
call insert_reg_api_info('get_/api/v1/clinical/record-room-patient-registration/print-barcode', 'get', '/api/v1/clinical/record-room-patient-registration/print-barcode', 'Clinical');
call insert_reg_api_info('post_/api/v1/clinical/discharge-request/patient-discharged-with-house-keeping-clearance-and-bill-settled', 'post',
    '/api/v1/clinical/discharge-request/patient-discharged-with-house-keeping-clearance-and-bill-settled', 'Clinical');

all insert_reg_api_info('post_/api/v1/billing/ipd-invoice-without-prescription/apply-discount-for-added-test', 'post', '/api/v1/billing/ipd-invoice-without-prescription/apply-discount-for-added-test', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/ipd-invoice-without-prescription/radiology', 'post', '/api/v1/billing/ipd-invoice-without-prescription/radiology', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/ipd-invoice-without-prescription/laboratory', 'post', '/api/v1/billing/ipd-invoice-without-prescription/laboratory', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/ipd-invoice-without-prescription/pathology', 'post', '/api/v1/billing/ipd-invoice-without-prescription/pathology', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/ipd-invoice-without-prescription/blood-bank', 'post', '/api/v1/billing/ipd-invoice-without-prescription/blood-bank', 'Billing');
call insert_reg_api_info('post_/api/v1/billing/ipd-invoice-without-prescription/other-invoice', 'post', '/api/v1/billing/ipd-invoice-without-prescription/other-invoice', 'Billing');

call insert_reg_api_info('post_/api/v1/registration/patient-reg-info-for-nid-verify/check-healthid-already-exist', 'post', '/api/v1/registration/patient-reg-info-for-nid-verify/check-healthid-already-exist', 'Registration');
