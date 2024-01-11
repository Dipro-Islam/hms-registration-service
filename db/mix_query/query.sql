
/*
SELECT rr.id, rr.name FROM public.reg_role rr where
lower(rr.name) like lower('%Requisition%')
or lower(rr.name) like lower('%Requisition Admin%')
or lower(rr.name) like lower('%Sr. Store Officer%')
or lower(rr.name) like lower('%Store Admin%')
or lower(rr.name) like lower('%Store User%')
or lower(rr.name) like lower('%Billing%')
or lower(rr.name) like lower('%Billing Admin%')
or lower(rr.name) like lower('%Registration%')
or lower(rr.name) like lower('%OPD Ticket%')
or lower(rr.name) like lower('%OPD Appointment%')
or lower(rr.name) like lower('%LAB User%')
or lower(rr.name) like lower('%RIS User%')
or lower(rr.name) like lower('%BB User%')
or lower(rr.name) like lower('%Emergency User%')
or lower(rr.name) like lower('%Registration Admin%')
or lower(rr.name) like lower('%OPD ALL%')
or lower(rr.name) like lower('%Prescription%')
or lower(rr.name) like lower('%Emergency Prescription%')
or lower(rr.name) like lower('%Pathology User%');
or lower(rr.name) like lower('%System admin%');
or lower(rr.name) like lower('%patientr%');
*/

/*
9c7cdb34-5ea0-4eb6-befe-1c392e407e55	REGISTRATION ADMIN
c5e00e2d-2b67-42af-bc2d-5268873898de	REGISTRATION
0d676252-480f-46c9-9ebc-39c905f7bd54	OPD Appointment
ad113e0a-0536-46bd-add9-351e5fe0be30	OPD Ticket
9c6e45cc-8dc2-4891-82f6-77157d69387c	Emergency User
a7d34963-659a-4de8-8f81-1a055950df96	Store User
5d2e367a-08aa-4cdd-a3c9-4493c7c0a1d7	Prescription
964b4220-727a-4d11-aa13-71cae811af1e	BB User
e002beb7-cf90-462c-b35f-8c6cfde8485b	Emergency Prescription
b4dadda0-904f-4b3b-bbfd-29d0982b0433	Pathology User
575300af-a4a3-47fd-8cff-5667e28efb64	RIS USER
9df0cd2b-40d3-4083-a831-4fa9ac847d87	OPD ALL
21078a1b-3c53-4b2f-b053-fd47dbf12e24	Billing
0e391fe0-cf88-48f0-89fb-62ba0ea67073	BILLING ADMIN
804c21be-bd96-4079-940d-eada6b8807f9	Sr. Store Officer
7d4876a2-c337-4e3c-8552-42e892aabed8	REQUISITION
d03346dd-1d9b-4288-9ce1-b24d6f167b34	LAB User
ea1ebd0e-5c50-47dc-88c7-9d4c6119b1a8	Store Admin
7faf11f5-d29c-4b64-a132-ff03134f4bc3	REQUISITION ADMIN
*/

SELECT rr.id, rr.name FROM public.reg_role rr where rr.id not in
('9c7cdb34-5ea0-4eb6-befe-1c392e407e55', 'c5e00e2d-2b67-42af-bc2d-5268873898de',
'0d676252-480f-46c9-9ebc-39c905f7bd54', 'ad113e0a-0536-46bd-add9-351e5fe0be30',
'9c6e45cc-8dc2-4891-82f6-77157d69387c', 'a7d34963-659a-4de8-8f81-1a055950df96',
'5d2e367a-08aa-4cdd-a3c9-4493c7c0a1d7', '964b4220-727a-4d11-aa13-71cae811af1e',
'e002beb7-cf90-462c-b35f-8c6cfde8485b', 'b4dadda0-904f-4b3b-bbfd-29d0982b0433',
'575300af-a4a3-47fd-8cff-5667e28efb64', '9df0cd2b-40d3-4083-a831-4fa9ac847d87',
'21078a1b-3c53-4b2f-b053-fd47dbf12e24', '0e391fe0-cf88-48f0-89fb-62ba0ea67073',
'804c21be-bd96-4079-940d-eada6b8807f9', '7d4876a2-c337-4e3c-8552-42e892aabed8',
'd03346dd-1d9b-4288-9ce1-b24d6f167b34', 'ea1ebd0e-5c50-47dc-88c7-9d4c6119b1a8',
'7faf11f5-d29c-4b64-a132-ff03134f4bc3');


SELECT rrai.id, rrai.api_info_id ,rrai.role_id  FROM public.reg_role_api_info rrai
where rrai.role_id not in
      ('9c7cdb34-5ea0-4eb6-befe-1c392e407e55', 'c5e00e2d-2b67-42af-bc2d-5268873898de',
       '0d676252-480f-46c9-9ebc-39c905f7bd54', 'ad113e0a-0536-46bd-add9-351e5fe0be30',
       '9c6e45cc-8dc2-4891-82f6-77157d69387c', 'a7d34963-659a-4de8-8f81-1a055950df96',
       '5d2e367a-08aa-4cdd-a3c9-4493c7c0a1d7', '964b4220-727a-4d11-aa13-71cae811af1e',
       'e002beb7-cf90-462c-b35f-8c6cfde8485b', 'b4dadda0-904f-4b3b-bbfd-29d0982b0433',
       '575300af-a4a3-47fd-8cff-5667e28efb64', '9df0cd2b-40d3-4083-a831-4fa9ac847d87',
       '21078a1b-3c53-4b2f-b053-fd47dbf12e24', '0e391fe0-cf88-48f0-89fb-62ba0ea67073',
       '804c21be-bd96-4079-940d-eada6b8807f9', '7d4876a2-c337-4e3c-8552-42e892aabed8',
       'd03346dd-1d9b-4288-9ce1-b24d6f167b34', 'ea1ebd0e-5c50-47dc-88c7-9d4c6119b1a8',
       '7faf11f5-d29c-4b64-a132-ff03134f4bc3');


select * from reg_employee_role rer where rer.role_id not in
      ('9c7cdb34-5ea0-4eb6-befe-1c392e407e55', 'c5e00e2d-2b67-42af-bc2d-5268873898de',
       '0d676252-480f-46c9-9ebc-39c905f7bd54', 'ad113e0a-0536-46bd-add9-351e5fe0be30',
       '9c6e45cc-8dc2-4891-82f6-77157d69387c', 'a7d34963-659a-4de8-8f81-1a055950df96',
       '5d2e367a-08aa-4cdd-a3c9-4493c7c0a1d7', '964b4220-727a-4d11-aa13-71cae811af1e',
       'e002beb7-cf90-462c-b35f-8c6cfde8485b', 'b4dadda0-904f-4b3b-bbfd-29d0982b0433',
       '575300af-a4a3-47fd-8cff-5667e28efb64', '9df0cd2b-40d3-4083-a831-4fa9ac847d87',
       '21078a1b-3c53-4b2f-b053-fd47dbf12e24', '0e391fe0-cf88-48f0-89fb-62ba0ea67073',
       '804c21be-bd96-4079-940d-eada6b8807f9', '7d4876a2-c337-4e3c-8552-42e892aabed8',
       'd03346dd-1d9b-4288-9ce1-b24d6f167b34', 'ea1ebd0e-5c50-47dc-88c7-9d4c6119b1a8',
       '7faf11f5-d29c-4b64-a132-ff03134f4bc3');