
delete from file_info f where filecategoryenumkey ='InjuryCertificate';

select filecategoryenumkey, count(distinct id) from file_info group by filecategoryenumkey;


e28ae8df-a1e6-46be-804e-89c648043bec,
c94ad229-b097-4e93-90db-624da04911ad,
7f3c4585-5624-456c-95ef-a7633b44f454,Accounts
77bcd615-0223-4f8b-8892-0ce74fbfcd7f,Admin
97c61a38-3817-447a-9506-1c4eaeb2a53d,Admin.Faria
1e268be5-8662-4114-9db2-8e90c15a706e,Admission User
fd7bcc10-f7f2-4b91-a525-903b148ac086,Anesthesia User
bc02ee43-4533-4939-b0c2-74c958f422b0,App.Faria.OPD
06602314-ec0d-4b4a-b920-9cbf46d150ec,BB BILLING (ADMIN)
976e8b0c-566b-4498-9e19-186de05dbbf4,BB Doctor
13d57a12-8c09-49d5-b0b1-97f0da9bb49f,BB Report Delivery
d3bbaad2-3e69-4bcd-b8b0-2bbe8731c5fc,BB Reporting
931cbaf2-5fa5-4d83-9392-35e2c4ec3c41,BB Sample Collection
6657a999-e4a8-4e0c-8e31-dc78e9a54678,Billing User
6338308c-10d6-4fc1-b50b-beb14994ad47,Delivery report.Faria
b43a89bd-dbdf-4d9e-8e04-d44bb1319795,Delivery.Faria
09d07b7e-ea88-4d81-8984-2c1f261b1005,Dispensary
d5394e14-9e3e-4483-b57f-757f08f03b9f,Doctor
ac51d899-b7b6-456c-bdfb-a5a88e74c081,Doctor (EMO)
8bd06557-d552-41cd-a5f5-bbce1d2d9ad3,Doctor (ICU)
2d7d18ff-2a65-4f69-8f08-2f2b483fcb08,Doctor (IPD)
646c117e-c84b-4947-be8c-9785ab3af7e9,Doctor (Labor)
40f6cbed-3836-49f6-a1ae-d40c6eca947c,Emergency 19
16d2602b-cc5a-4a24-967a-0b893bba154e,Emg
cc82a982-2d7a-44d0-885b-9d7a1187051a,Emr.opd
53020bcf-494f-4502-b4c5-fd860d3c195f,Emr.reg
5ac62a3e-26ef-4aa2-b45d-a9894c6de77c,Emr.reg1
2ca78434-4292-48c8-ab98-d5190b08b59e,FariaB.Bank
9658efa3-26c5-44d8-918a-c2dabd58e481,FariaLab
d28dc805-ad95-4fa0-a84b-550b28a0faff,FariaPath
55a4f4ee-7d64-4525-9099-97b5872fc967,HIS ADMIN
ba7df6b6-05c9-49b7-9baa-844e7c3313a6,LIS 20
93c28676-c58a-4dee-b491-23d7039f019f,LIS BILLING (ADMIN)
2bef6f23-1042-41b7-8205-7a80ec518e20,LIS Doctor
9fa31793-f297-4fe7-89e1-78d4bd49d29d,LIS Pathologist
a3f6a48e-9568-46f3-af98-1337303f805b,LIS Report Delivery
ae892373-9cc9-4269-a8d6-42857083cdd2,LIS Sample Collection
f35fd69d-6121-4212-8c61-759aa987a1f4,LIS USER
40bcfa4c-3644-4281-8435-b74a72a78ec9,Lab
1ef223f9-3d8b-4870-8375-37bf4ed996c6,Laboratory Admin
71ef94ee-b64a-4d56-a6a6-1fb19c9fbc00,Laboratory.Faria
529ea26d-731d-4d1f-b9d2-496980c39a15,LaboratoryAdmin
095b6b42-1673-4d34-afba-397bf3926e89,LaboratoryDoc1
e8c314af-c278-4726-b0ba-e1206baf66d2,LaboratoryDoc2
751e8e7e-cbd1-45bb-b774-95c4e75d583f,LaboratoryDoc3
16a1b0d0-1e8c-4f7e-9743-68d4369dde1a,LaboratoryDoc4
38f2512e-11b0-4315-b813-8530c694d4b0,LaboratoryDoc5
a8bf2a5c-e5a9-4a0a-9a50-231c90c4c086,MEDICINE DELIVERY
53394b98-1154-4b45-b37f-6d3db817cd28,Main Store Admin
582aa405-949d-432e-81a7-96e0666f4bbb,NIGAR-OPD-ADMIN
043e8bed-bfe4-45c1-819a-b99fbc61be45,NIGAR-RADIO-ADMIN
d954964e-9eba-47e1-b4c4-7d7c096c9f71,NIGAR-RES-ADMIN
9d3f8eed-1d61-46b2-907f-e322fd01456d,New Gendr
692b3d9c-56e1-4006-95a8-ec8da7a51429,Nur_Laboratory
7f81e37e-7e54-4d6c-84a4-df9785000b11,Nur_Radiology
cbc17524-3770-438e-8cda-2acd68c19b72,Nurse (EMO)
3733c634-10ec-432c-94c8-fd625991869e,Nurse (ICU)
a83b4a9e-6384-4cfe-b837-ede67538a831,Nurse (IPD)
07a1cebe-ee73-400e-9dce-cc7b8d34c5f7,Nurse (Labor)
10906242-cf46-496c-9b16-4fdff4db336b,OPD
c2ec1124-df8b-40eb-a774-28c43ae11dd8,OPD 18th Dec SKR
380203ce-b3a7-4f3c-90f7-6e8a05778ce8,OPD 19th OPD
fd9af7c9-2844-4d63-ae76-b6d4acf07ffd,OPD and Reg
128bb314-715a-41b4-bcbb-23b4c966b2a5,OPDAdmin
1e6d3bd9-a2d7-4e4a-bf69-4eb6a7d4b7f1,OT User
34993198-2453-4442-a30f-fd05b35f047e,Opd ticket.Faria
71bc4f57-6e1f-4f3c-92c2-568dcc044262,Option Role. Faria. rad
be801a9d-b37b-439d-b4d8-97991c1ad86e,PATH BILLING (ADMIN)
6b668f2c-4718-49cf-aecd-b01fecf77b85,PHARMACY ADMIN
b908f8e8-253b-4836-8c63-642ba38eb886,PHARMACY CENTRAL
38395e2f-7fad-47ae-bb6e-24b88e1f0471,Path
69974b42-2c32-44be-85c7-c3be69954664,Path.new
00617716-27fe-44a4-9cf0-ca735da07b01,Pathology 20
99088a06-a748-4ac5-a7da-b17fbdd4903f,Pathology Doctor
5149b134-7260-435b-8a56-d6542904442a,Pathology Report Delivery
13ba3875-7ea2-4b14-92f7-19271493c04d,Pathology Reporting
7ba8da17-2797-4a51-9484-d342a8958494,Pathology Sample Collection
a9f5aa42-c1b4-461d-bc4e-6bfa50babe93,Pharmacy Delivery
6102bb9e-c29b-4561-99d0-11d532225846,Pharmacy1.Faria
f86624f0-2166-4501-b545-dd6c47404e7f,Pharmacy2.Faria
9098cf83-bb06-441e-aa33-8334dc2e123d,PharmacyMDAdmin
276cc72f-27a0-4400-b981-2dac99e85c86,Prescription New
86d1e8b3-89cb-42b6-923b-a10194bdff09,Prescription.Faria
3fb1e687-f500-462c-840f-8be6845cf213,RAD.new
54e0d99f-66c0-4eb9-b9f2-3a78b8b6759d,REG-112
c04dbdd0-4605-40ac-94cb-4aeeed1490df,RIS APPOINTMENT
072e4567-3843-4fa3-8f17-f2f5b5ef636b,RIS BILLING (ADMIN)
d7e90389-1542-43fa-9bcf-611a3e398dcf,RIS Doctor
c004755b-5cea-43be-961c-6512be86f44e,RIS FINALIZING
13d468ac-dddb-4a6a-a805-acbecfb56efc,RIS PREPARING
b6bce3e1-1570-418c-99ba-9e61b2bfff83,RIS VERIFYING
e254ffaf-7748-4365-bf6d-65c603f5ac52,Rad Admin
4695dc54-c656-4964-a8ed-0a786261b760,Rad Appointment
3e0b0e9c-83ab-40ff-a911-6a1a5510a897,Rad appointment.Faria
39cf6141-8a45-49ec-bdcb-65fabdcc2af1,Rad. Image.Faria
7bdeeb10-0f72-4edb-bea4-221d7d9f8a36,Rad.Billing.Faria
4aad33e1-2633-422d-b4ae-542a2160ac1e,RadFaria
42493d7b-7c0d-4fa2-921a-10d77b749538,Radiology
b6ea9765-9917-4e9f-b38f-14c0a7a838c4,Radiology.Shohana
6ce1866e-3871-4619-ad61-b67a35e7532a,RadiologyAdmin
4be15a35-0bf2-41b2-abd9-a1759dbffd14,Reg
2eb97b1f-c613-4531-8417-7a9973248d4f,Reg 18th Dec SKR
4f53a726-b521-43e9-a72b-bfcc9660f0e1,Reg 19 SKR
101685da-7c89-4fbf-8ebc-88ab94f6d473,Reg.Faria
2fb0be6f-36bc-4a1c-a6b8-30e223cecb85,Reg.admin.new
47e67461-49dd-49b4-b0bb-db4fdc554d66,Reg18
8dee1c2c-e325-4056-bf7e-5702ffab3dfc,Registration Admin
3c62d4e8-2c85-4e43-a445-3590929e1a91,Report Delivery
b697b199-1b4d-4112-92f5-aa8e13bd9e0d,Report Print. Faria

e2852d06-b1f9-431d-a7f8-dcf7f763c8f6,SOMCH ADMIN
2303b8e0-a623-4ceb-aebd-e4ace6d7277b,Sadman IPD
3479e728-e286-4f3b-be01-96718aa734a0,Sadman store
f8835009-39a1-43fa-b53a-f2b209f3475f,StoreAdmin
af472ea4-c373-42a1-90da-260fb23bdf4b,System

79cfa269-9832-4e54-9f0b-e121469442e8,Test Report.Faria
c91449c0-0d31-490d-9377-fcc27b20d2af,Test Role
d79538e1-8f2a-48f5-a4b3-8f3ad069f18e,bloodbank.shohana
7718d16c-76a7-44f4-aa82-cdd574e445aa,emo
1234hy,jalal
bb13e493-ce2e-482d-81f9-ee0480cf5e34,joyti_billing_Admin
aba01e43-ae8c-4a84-a25b-f79458fbff1a,joyti_blood_bank_Admin
71428749-41d4-4647-8db3-0f7593ab76c7,joyti_ehr_Admin
5af1fff2-87c0-4c4a-8180-4f20b8d8df4b,joyti_emergency_Admin
e43bd8cc-197d-4f2e-8ae0-ea28619f668d,joyti_hr_Admin
bf5690d2-afc8-4e3d-ad4e-c2d6b61dce5c,joyti_laboratory_Admin
e92c907c-a8b0-448b-8a7e-cce16622270a,joyti_opd_Admin
13c66128-7a31-4955-a139-8d65e8db958b,joyti_pathology_Admin
be7c62ca-ffbb-4a38-a323-21e7d5711641,joyti_phrmc_Admin
5d9f8fe1-4463-42e5-b9b2-be7da805f8d4,joyti_radiology_Admin
f7b52b72-edd9-494f-a45a-0c118d0da966,joyti_reg_Admin
d114d82e-ad85-4a34-8bfc-7cfe7a54f586,laborotory.shohana
a8d8dbe9-a577-4a21-9c3b-725c13e98b47,pathology.shohana

7498e7a6-1e7d-4270-8b06-844ebd6ff96b,pharmacy1.Faria
d3f56562-f0a1-4055-96e7-acc69ca5b210,pharmacy2.Faria
464aedb1-dd39-4791-87c9-6819be29b4eb,report
6b052624-6450-48be-ae8d-a9460fa56908,report1

5b0dd414-543c-42d3-9bff-b2457d9e9e87,test
69e34973-af33-48d5-aa23-194b317f6110,test-role-55
26f3d570-0bb9-40f5-85cb-ad49dd6549da,test1

################################################

964b4220-727a-4d11-aa13-71cae811af1e,BB USER
21078a1b-3c53-4b2f-b053-fd47dbf12e24,BILLING
0e391fe0-cf88-48f0-89fb-62ba0ea67073,BILLING ADMIN
8cd135ef-5a84-4856-a1af-d07e866a4f3c,BLOOD BANK BILLING
e002beb7-cf90-462c-b35f-8c6cfde8485b,EMERGENCY PRESCRIPTION
9c6e45cc-8dc2-4891-82f6-77157d69387c,EMERGENCY USER
8e21af92-d471-49c2-b7c3-9f8a7b9590b7,LAB BILLING
d03346dd-1d9b-4288-9ce1-b24d6f167b34,LAB USER

9df0cd2b-40d3-4083-a831-4fa9ac847d87,OPD ALL
0d676252-480f-46c9-9ebc-39c905f7bd54,OPD APPOINTMENT
5559e9b0-20fc-44ae-bc08-bd01381b53b1,OPD PHARMACY
ba78861f-68ad-48e4-82e1-6224d44d2e0b,OPD PHARMACY ADMIN
ad113e0a-0536-46bd-add9-351e5fe0be30,OPD TICKET
2c3f7e2e-2833-49b9-9554-7b82c5c0b51a,OPD TICKET ADMIN

33cd5c7a-3dab-480e-b4b2-bc9d57a374fb,PATHOLOGY BILLING
b4dadda0-904f-4b3b-bbfd-29d0982b0433,Pathology User
5d2e367a-08aa-4cdd-a3c9-4493c7c0a1d7,PRESCRIPTION

487f36bf-2cf0-47f2-9386-d3d546e46750,RADIOLOGY BILLING

c5e00e2d-2b67-42af-bc2d-5268873898de,REGISTRATION
9c7cdb34-5ea0-4eb6-befe-1c392e407e55,REGISTRATION ADMIN
7d4876a2-c337-4e3c-8552-42e892aabed8,REQUISITION
7faf11f5-d29c-4b64-a132-ff03134f4bc3,REQUISITION ADMIN
575300af-a4a3-47fd-8cff-5667e28efb64,RIS USER

804c21be-bd96-4079-940d-eada6b8807f9,SR. STORE OFFICER
ea1ebd0e-5c50-47dc-88c7-9d4c6119b1a8,STORE ADMIN
a7d34963-659a-4de8-8f81-1a055950df96,STORE USER

06ec4f4f-4905-4aff-9454-e75415e37178,system-admin
patient,patient

