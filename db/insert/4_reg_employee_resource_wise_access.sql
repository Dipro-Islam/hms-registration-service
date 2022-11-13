INSERT INTO reg_employee_resource_wise_access (id, created_by, created_at, enabled, employeeid, isdefault, resourceenumkey,
resourceenumvalue, resourceid, resourcewiseaccessenumkey, resourcewiseaccessenumvalue, resourcename)
VALUES
('employee-resource-wise-access-0', 'employee-0', NOW(), true, 'employee-1', true,  'DEPARTMENT', 'department', '341d2f16-f03a-4615-a035-8c56a93fba20', 'CAN_DELIVERY_REPORT', 'Can Delivery Report', null),
('employee-resource-wise-access-1', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', '245d681c-c14c-4ff8-8f4f-ddf679a66c98', 'CAN_SELL_TICKET_IN_OPD', 'CAN_SELL_TICKET_IN_OPD', null),
('employee-resource-wise-access-2', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', '245d681c-c14c-4ff8-8f4f-ddf679a66c98', 'CAN_MAKE_APPOINTMENT_IN_OPD', 'CAN_MAKE_APPOINTMENT_IN_OPD', null),
('employee-resource-wise-access-3', 'employee-0', NOW(), true, 'employee-0', false, 'ROOM',       'room',       'fc8bb39c-edc4-45e9-bcb7-aa2b3d600244', 'CAN_PRESCRIBE_IN_ROOM', 'CAN_PRESCRIBE_IN_ROOM', null),
('employee-resource-wise-access-4', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', '341d2f16-f03a-4615-a035-8c56a93fba22', 'CAN_ADDENDUM_REPORT_IN_RADIOLOGY', 'Can Addendum Report in Radiology', null),
('employee-resource-wise-access-5', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', '341d2f16-f03a-4615-a035-8c56a93fba23', 'CAN_VERIFY_REPORT_IN_RADIOLOGY', 'Can Verify Report in Radiology', null),
('employee-resource-wise-access-6', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', '341d2f16-f03a-4615-a035-8c56a93fba22', 'CAN_PRINT_REPORT_IN_RADIOLOGY', 'Can Print Report in Radiology', null),
('employee-resource-wise-access-7', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', '341d2f16-f03a-4615-a035-8c56a93fba21', 'CAN_PRINT_REPORT_IN_RADIOLOGY', 'Can Print Report in Radiology', null),
('employee-resource-wise-access-8', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', 'a653cb59-0f2a-460c-bcb3-ae8594342e82', 'CAN_COLLECT_SAMPLE_IN_PATHOLOGY', 'Can Collect Sample in Pathology', null),
('employee-resource-wise-access-9', 'employee-0', NOW(), true, 'employee-0', false, 'DEPARTMENT', 'department', 'a653cb59-0f2a-460c-bcb3-ae8594342e82', 'CAN_RECEIVE_SAMPLE_IN_PATHOLOGY', 'Can Receive Sample in Pathology', null);
