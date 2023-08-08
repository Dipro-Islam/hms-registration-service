
INSERT INTO reg_api_info (id, method, uri, module_enum_key) VALUES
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

('get_/api/v1/billing/discount-type', 'get', '/api/v1/billing/discount-type', 'Billing'),

('post_/api/v1/billing/investigation-discount', 'post', '/api/v1/billing/investigation-discount', 'Billing'),
('put_/api/v1/billing/investigation-discount', 'put', '/api/v1/billing/investigation-discount', 'Billing'),
('delete_/api/v1/billing/investigation-discount', 'delete', '/api/v1/billing/investigation-discount', 'Billing'),
('get/api/v1/billing/investigation-discount', 'get', '/api/v1/billing/investigation-discount', 'Billing'),
('post_/api/v1/billing/investigation-discount/search', 'post', '/api/v1/billing/investigation-discount/search', 'Billing'),

('post_/api/v1/billing/invoice/radiology', 'post', '/api/v1/billing/invoice/radiology', 'Billing'),
('post_/api/v1/billing/invoice/laboratory', 'post', '/api/v1/billing/invoice/laboratory', 'Billing'),
('post_/api/v1/billing/invoice/pathology', 'post', '/api/v1/billing/invoice/pathology', 'Billing'),
('post_/api/v1/billing/invoice/blood-bank', 'post', '/api/v1/billing/invoice/blood-bank', 'Billing'),

('post_/api/v1/billing/invoice/invoice-for-ticket', 'post', '/api/v1/billing/invoice/invoice-for-ticket', 'Billing'),
('get_/api/v1/billing/invoice', 'get', '/api/v1/billing/invoice', 'Billing'),
('get_/api/v1/billing/invoice/with-free-refund', 'get', '/api/v1/billing/invoice/with-free-refund', 'Billing'),
('post_/api/v1/billing/invoice/search', 'post', '/api/v1/billing/invoice/search', 'Billing'),
('post_/api/v1/billing/invoice/search/draft', 'post', '/api/v1/billing/invoice/search/draft', 'Billing'),
('post_/api/v1/billing/invoice/radiology-investigations', 'post', '/api/v1/billing/invoice/radiology-investigations', 'Billing'),
('post_/api/v1/billing/invoice/get-invoice-with-detail', 'post', '/api/v1/billing/invoice/get-invoice-with-detail', 'Billing'),
('post_/api/v1/billing/invoice/get-invoice-detail-list', 'post', '/api/v1/billing/invoice/get-invoice-detail-list', 'Billing'),
('post_/api/v1/billing/invoice/cancel-invoice', 'post', '/api/v1/billing/invoice/cancel-invoice', 'Billing'),
('post_/api/v1/billing/invoice/rediscount-invoice', 'post', '/api/v1/billing/invoice/rediscount-invoice', 'Billing'),
('post_/api/v1/billing/invoice/apply-rediscount', 'post', '/api/v1/billing/invoice/apply-rediscount', 'Billing'),
('post_/api/v1/billing/invoice/apply-discount-policy', 'post', '/api/v1/billing/invoice/apply-discount-policy', 'Billing'),

('post_/api/v1/billing/invoice/prepare-invoice-with-discount', 'post', '/api/v1/billing/invoice/prepare-invoice-with-discount', 'Billing'),

('post_/api/v1/billing/invoice-detail/cancel-and-refund-items', 'post', '/api/v1/billing/invoice-detail/cancel-and-refund-items', 'Billing'),
('post_/api/v1/billing/invoice-detail/performed-items', 'post', '/api/v1/billing/invoice-detail/performed-items', 'Billing'),
('post_/api/v1/billing/invoice-detail/search/billed/items', 'post', '/api/v1/billing/invoice-detail/search/billed/items', 'Billing'),
('post_/api/v1/billing/invoice-detail/approve-draft-items', 'post', '/api/v1/billing/invoice-detail/approve-draft-items', 'Billing'),

('post_/api/v1/billing/invoice-file/upload-cancel-refund-item-file', 'post', '/api/v1/billing/invoice-file/upload-cancel-refund-item-file', 'Billing'),
('post_/api/v1/billing/invoice-file/upload-free-item-file', 'post', '/api/v1/billing/invoice-file/upload-free-item-file', 'Billing'),

('post_/api/v1/billing/invoice-free-refund/free-refund-items', 'post', '/api/v1/billing/invoice-free-refund/free-refund-items', 'Billing'),

('get_/api/v1/billing/invoice-report/print-invoice', 'get', '/api/v1/billing/invoice-report/print-invoice', 'Billing'),
('post_/api/v1/billing/invoice-report/search', 'post', '/api/v1/billing/invoice-report/search', 'Billing'),
('post_/api/v1/billing/invoice-report/collection-report-summary', 'post', '/api/v1/billing/invoice-report/collection-report-summary', 'Billing'),
('post_/api/v1/billing/invoice-report/collection-report-detail', 'post', '/api/v1/billing/invoice-report/collection-report-detail', 'Billing'),
('post_/api/v1/billing/invoice-report/hospital-collection-summary', 'post', '/api/v1/billing/invoice-report/hospital-collection-summary', 'Billing'),
('post_/api/v1/billing/invoice-report/hospital-collection-detail', 'post', '/api/v1/billing/invoice-report/hospital-collection-detail', 'Billing'),
('post_/api/v1/billing/invoice-report/refund-detail', 'post', '/api/v1/billing/invoice-report/refund-detail', 'Billing'),
('post_/api/v1/billing/invoice-report/investigation-list-with-price', 'post', '/api/v1/billing/invoice-report/investigation-list-with-price', 'Billing'),
('post_/api/v1/billing/invoice-report/department-wise-collection-report-summary', 'post', '/api/v1/billing/invoice-report/department-wise-collection-report-summary', 'Billing'),
('post_/api/v1/billing/invoice-report/department-wise-collection-report-detail', 'post', '/api/v1/billing/invoice-report/department-wise-collection-report-detail', 'Billing'),

('post_/api/v1/billing/laboratory-support/billing/test-item/by-name', 'post', '/api/v1/billing/laboratory-support/billing/test-item/by-name', 'Billing'),
('post_/api/v1/billing/laboratory-support/billing/test-item/by-id-list', 'post', '/api/v1/billing/laboratory-support/billing/test-item/by-id-list', 'Billing'),

('get_/api/v1/billing/opd-support/prescription-current-investigation-list', 'get', '/api/v1/billing/opd-support/prescription-current-investigation-list', 'Billing'),

('post_/api/v1/billing/radiology-support/billing/test-item/by-name', 'post', '/api/v1/billing/radiology-support/billing/test-item/by-name', 'Billing'),
('post_/api/v1/billing/radiology-support/billing/test-item/by-id-list', 'post', '/api/v1/billing/radiology-support/billing/test-item/by-id-list', 'Billing'),

('get_/api/v1/billing/registration-support/patient-reg-info/search', 'get', '/api/v1/billing/registration-support/patient-reg-info/search', 'Billing'),


('post_/api/v1/billing/ipd-invoice/advance-collection', 'post', '/api/v1/billing/ipd-invoice/advance-collection', 'Billing'),
('post_/api/v1/billing/ipd-invoice/search-advance-collection', 'post', '/api/v1/billing/ipd-invoice/search-advance-collection', 'Billing'),
('post_/api/v1/billing/ipd-invoice/prepare-invoice-with-discount', 'post', '/api/v1/billing/ipd-invoice/prepare-invoice-with-discount', 'Billing'),
('post_/api/v1/billing/ipd-invoice/add-manual-invoice-detail', 'post', '/api/v1/billing/ipd-invoice/add-manual-invoice-detail', 'Billing'),
('post_/api/v1/billing/ipd-invoice/radiology', 'post', '/api/v1/billing/ipd-invoice/radiology', 'Billing'),
('post_/api/v1/billing/ipd-invoice/laboratory', 'post', '/api/v1/billing/ipd-invoice/laboratory', 'Billing'),
('post_/api/v1/billing/ipd-invoice/pathology', 'post', '/api/v1/billing/ipd-invoice/pathology', 'Billing'),
('post_/api/v1/billing/ipd-invoice/blood-bank', 'post', '/api/v1/billing/ipd-invoice/blood-bank', 'Billing'),
('post_/api/v1/billing/ipd-invoice/cancel-invoice', 'post', '/api/v1/billing/ipd-invoice/cancel-invoice', 'Billing'),
('post_/api/v1/billing/ipd-invoice/search', 'post', '/api/v1/billing/ipd-invoice/search', 'Billing'),
('post_/api/v1/billing/ipd-invoice/bill-settlement-info', 'post', '/api/v1/billing/ipd-invoice/bill-settlement-info', 'Billing'),
('post_/api/v1/billing/ipd-invoice/bill-settlement', 'post', '/api/v1/billing/ipd-invoice/bill-settlement', 'Billing'),

('post_/api/v1/billing/invoice/prepare-invoice-with-discount', 'post', '/api/v1/billing/invoice/prepare-invoice-with-discount', 'Billing'),
('post_/api/v1/billing/invoice/get-invoice-detail-list-with-discount', 'post', '/api/v1/billing/invoice/get-invoice-detail-list-with-discount', 'Billing'),

('post_/api/v1/billing/given-investigation-discount', 'post', '/api/v1/billing/given-investigation-discount', 'Billing'),
('post_/api/v1/billing/given-investigation-discount/search', 'post', '/api/v1/billing/given-investigation-discount/search', 'Billing'),
('post_/api/v1/billing/given-investigation-discount/invoice-given-investigation-discount', 'post', '/api/v1/billing/given-investigation-discount/invoice-given-investigation-discount', 'Billing'),
('post_/api/v1/billing/given-investigation-discount/apply-discount-policy', 'post', '/api/v1/billing/given-investigation-discount/apply-discount-policy', 'Billing'),

('post_/api/v1/registration/file-upload-download/opd-bill-collection-file', 'post', '/api/v1/registration/file-upload-download/opd-bill-collection-file', 'Billing');

