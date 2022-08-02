
INSERT INTO reg_employee_resource_wise_access (id,employeeid, resourceid, resourceenumkey, resourceenumvalue,
resourcewiseaccessenumkey,resourcewiseaccessenumvalue,
enabled,created_by,created_at)
VALUES
('1','d88373cf-383f-46cc-8d08-5471b7f8a062','310b4618-2f3b-4b94-87c5-c31ec5f1ab28','DEPARTMENT','department',
'CAN_MAKE_APPOINTMENT_IN_OPD','CAN_MAKE_APPOINTMENT_IN_OPD'
,true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),

('2','d88373cf-383f-46cc-8d08-5471b7f8a062','9904c2cb-22b9-46f2-9b8f-f4a6812ec1ec','DEPARTMENT','department',
'CAN_MAKE_APPOINTMENT_IN_OPD','CAN_MAKE_APPOINTMENT_IN_OPD'
,true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),

('3','d88373cf-383f-46cc-8d08-5471b7f8a062','28ee1ec2-b563-4a38-9120-5ddbabde7fc8','DEPARTMENT','department',
'CAN_MAKE_APPOINTMENT_IN_OPD','CAN_MAKE_APPOINTMENT_IN_OPD'
,true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),

('4','d88373cf-383f-46cc-8d08-5471b7f8a062','c0275f3b-3559-420c-b234-d51cf9953986','DEPARTMENT','department',
'CAN_MAKE_APPOINTMENT_IN_OPD','CAN_MAKE_APPOINTMENT_IN_OPD'
,true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860');


insert into reg_employee (id, full_name, employee_type_enum_key,employee_type_enum_value,
enabled, created_by, created_at )
values
('1','Ferdous Wahid','DOCTOR','Doctor', true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2','Mizahidul Islam','DOCTOR','Doctor', true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('3','Mahua Majid','DOCTOR','Doctor', true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('4','Mehedi Hasan Tamim','DOCTOR','Doctor', true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('5','Mohammad Mahadi Hasan','DOCTOR','Doctor', true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860');


INSERT INTO reg_employee_resource_wise_access (id,employeeid, resourceid, resourceenumkey, resourceenumvalue,
                                               resourcewiseaccessenumkey,resourcewiseaccessenumvalue,
                                               enabled,created_by,created_at)
VALUES

('0-2','d88373cf-383f-46cc-8d08-5471b7f8a062','5879490a-4fda-4be9-b2e6-c90190293ee1','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-3','d88373cf-383f-46cc-8d08-5471b7f8a062','b3fec541-9baa-47a0-8671-2e7f08dfc4e7','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-4','d88373cf-383f-46cc-8d08-5471b7f8a062','f06de804-916d-43c5-9671-ce76d445a8ff','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-5','d88373cf-383f-46cc-8d08-5471b7f8a062','0f712a10-0df2-4289-93c6-ed8184c4dd0f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-6','d88373cf-383f-46cc-8d08-5471b7f8a062','a07cb518-ee76-488b-a370-29d158a7b8ea','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-7','d88373cf-383f-46cc-8d08-5471b7f8a062','0f712a10-0df2-4289-93c6-ed8184c4dd0f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-8','d88373cf-383f-46cc-8d08-5471b7f8a062','7813d899-02ce-4a3e-85b8-95640511ca9f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-9','d88373cf-383f-46cc-8d08-5471b7f8a062','246c268d-70be-4baa-8e60-ae4fd6c50126','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-10','d88373cf-383f-46cc-8d08-5471b7f8a062','b24e3f21-e8b6-49a1-a641-99278388587d','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-11','d88373cf-383f-46cc-8d08-5471b7f8a062','e202786b-a98e-431c-95f3-420c82561813','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-12','d88373cf-383f-46cc-8d08-5471b7f8a062','a07cb518-ee76-488b-a370-29d158a7b8ea','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-13','d88373cf-383f-46cc-8d08-5471b7f8a062','f06de804-916d-43c5-9671-ce76d445a8ff','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-14','d88373cf-383f-46cc-8d08-5471b7f8a062','1074712e-bd86-4bb3-884a-adbc63067afb','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-15','d88373cf-383f-46cc-8d08-5471b7f8a062','95cb2fde-9852-4edb-8207-0223f9e7a657','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('0-16','d88373cf-383f-46cc-8d08-5471b7f8a062','422654a9-0df4-4dc3-bc14-d51a26a1a136','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),

('1-2','1','5879490a-4fda-4be9-b2e6-c90190293ee1','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-3','1','b3fec541-9baa-47a0-8671-2e7f08dfc4e7','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-4','1','f06de804-916d-43c5-9671-ce76d445a8ff','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-5','1','0f712a10-0df2-4289-93c6-ed8184c4dd0f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-6','1','a07cb518-ee76-488b-a370-29d158a7b8ea','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-7','1','0f712a10-0df2-4289-93c6-ed8184c4dd0f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-8','1','7813d899-02ce-4a3e-85b8-95640511ca9f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-9','1','246c268d-70be-4baa-8e60-ae4fd6c50126','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-10','1','b24e3f21-e8b6-49a1-a641-99278388587d','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-11','1','e202786b-a98e-431c-95f3-420c82561813','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-12','1','a07cb518-ee76-488b-a370-29d158a7b8ea','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-13','1','f06de804-916d-43c5-9671-ce76d445a8ff','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-14','1','1074712e-bd86-4bb3-884a-adbc63067afb','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-15','1','95cb2fde-9852-4edb-8207-0223f9e7a657','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('1-16','1','422654a9-0df4-4dc3-bc14-d51a26a1a136','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),

('2-1','2','480d130b-27fa-472c-ba7c-bd3c63362b7f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-2','2','5879490a-4fda-4be9-b2e6-c90190293ee1','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-3','2','b3fec541-9baa-47a0-8671-2e7f08dfc4e7','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-4','2','f06de804-916d-43c5-9671-ce76d445a8ff','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-5','2','0f712a10-0df2-4289-93c6-ed8184c4dd0f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-6','2','a07cb518-ee76-488b-a370-29d158a7b8ea','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-7','2','0f712a10-0df2-4289-93c6-ed8184c4dd0f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-8','2','7813d899-02ce-4a3e-85b8-95640511ca9f','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-9','2','246c268d-70be-4baa-8e60-ae4fd6c50126','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-10','2','b24e3f21-e8b6-49a1-a641-99278388587d','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-11','2','e202786b-a98e-431c-95f3-420c82561813','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-12','2','a07cb518-ee76-488b-a370-29d158a7b8ea','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-13','2','f06de804-916d-43c5-9671-ce76d445a8ff','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-14','2','1074712e-bd86-4bb3-884a-adbc63067afb','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-15','2','95cb2fde-9852-4edb-8207-0223f9e7a657','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860'),
('2-16','2','422654a9-0df4-4dc3-bc14-d51a26a1a136','ROOM','room', 'CAN_PRESCRIBE_IN_ROOM','can prescribe in room',true,'d88373cf-383f-46cc-8d08-5471b7f8a062','2022-05-18 11:04:43.436860')

;













