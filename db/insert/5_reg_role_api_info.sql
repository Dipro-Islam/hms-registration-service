INSERT INTO reg_role_api_info (id, created_by, created_at, enabled, apiinfoid, roleid)
VALUES
('role-api-info-0', 'employee-0', NOW(), true, 'post_/api/v1/registration/employee-resource-wise-access/save', 'role-1'),
('role-api-info-1', 'employee-0', NOW(), true, 'post_/api/v1/registration/employee-resource-wise-access/store-access-save', 'role-1'),
('role-api-info-2', 'employee-0', NOW(), true, 'put_/api/v1/registration/employee-resource-wise-access/store-access-update', 'role-1'),
('role-api-info-3', 'employee-0', NOW(), true, 'post_/api/v1/registration/employee-resource-wise-access/search-by-resource', 'role-1'),
('role-api-info-4', 'employee-0', NOW(), true, 'get_/api/v1/registration/employee-resource-wise-access/branchListByCurrentEmployee', 'role-1'),
('role-api-info-5', 'employee-0', NOW(), true, 'get_/api/v1/registration/employee-resource-wise-access/employeeListByBranchList', 'role-1'),
('role-api-info-6', 'employee-0', NOW(), true, 'post_/api/v1/registration/employee-resource-wise-access/departmentListByCurrentEmployee', 'role-1'),
('role-api-info-8', 'employee-0', NOW(), true, 'post_/api/v1/registration/employee-resource-wise-access/employeeListByDepartmentList', 'role-1');
