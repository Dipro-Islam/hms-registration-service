DELETE FROM reg_department_room;
DELETE FROM reg_patient_reg_doc;

DELETE FROM reg_role_api_info;

DELETE FROM reg_lookup_detail;
DELETE FROM lookup_detail_relation;
DELETE FROM reg_room;
DELETE FROM reg_department;
DELETE FROM reg_role;
DELETE FROM reg_employee;
DELETE FROM reg_branch;
DELETE FROM reg_patient_reg_info;
DELETE FROM reg_api_info;
DELETE FROM reg_patient_account;
DELETE FROM reg_employee_resource_wise_access;

DELETE FROM reg_price_setup;
DELETE FROM reg_employee_role;
DELETE FROM reg_appointment_queue_display_room;
DELETE FROM reg_doctor_room_log;

delete from reg_role_api_info where id <> '';
delete from reg_api_info where id <> '';

delete from reg_patient_reg_doc where id <> 'abc';
delete from reg_patient_reg_info where id <> 'abc';
delete from reg_patient_account where id <> 'abc';

delete from reg_role_api_info where roleid = '009e88d1-5fe9-44aa-9b1c-3a5d5ef9feb4';



