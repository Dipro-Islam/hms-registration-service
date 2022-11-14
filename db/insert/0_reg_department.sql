INSERT INTO reg_department (id, created_by, created_at, enabled, dental, department_head, eye, ipd, name,
                            pathology, radiology, report_header, defaultflag, laboratory, opd, emergency, bloodbank)
VALUES
('department-0', 'employee-0', NOW(), true, false, null, false, false, 'Histopathology', true, false, null, false, false, true, false, null),
('department-1', 'employee-0', NOW(), true, false, null, false, false, 'Emergency', false, false, null, false, false, false, true, null),
('department-2', 'employee-0', NOW(), true, true, null, false, false, 'Dental', false, false, null, false, false, true, false, null),
('department-3', 'employee-0', NOW(), true, false, null, false, false, 'Test 1', false, false, null, false, false, true, false, null),
('department-4', 'employee-0', NOW(), true, false, null, false, false, 'Laboratory', true, false, null, false, false, true, false, null),
('department-5', 'employee-0', NOW(), true, false, null, false, false, 'Biochemistry', true, false, null, false, false, true, false, null),
('department-6', 'employee-0', NOW(), true, false, null, false, false, 'Microbiology', true, false, null, false, false, true, false, null),
('department-7', 'employee-0', NOW(), true, false, null, false, false, 'CT', false, true, null, false, false, true, false, null),
('department-8', 'employee-0', NOW(), true, false, null, false, false, 'Xray', false, true, null, false, false, true, false, null);
