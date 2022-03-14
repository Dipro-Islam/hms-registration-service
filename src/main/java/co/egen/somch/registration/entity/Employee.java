package co.egen.somch.registration.entity;

import co.egen.somch.registration.enums.EmployeeTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "reg_employee")
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Employee extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    private String employeeId;

    @Column(name = "username")
    private String username;

    @Column(name = "email")
    private String email;
    
    @Column(name = "designation")
    private String designation;
    
    @Column(name = "salutation")
    private String salutation;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "job_title_id")
    private String jobTitleId;

    @Column(name = "job_title_name")
    private String jobTitleName;

    @Column(name = "job_type_id")
    private String jobTypeId;

    @Column(name = "job_type_name")
    private String jobTypeName;

    @Column(name = "father_name")
    private String fatherName;

    @Column(name = "mother_name")
    private String motherName;

    @Column(name = "spouse_name")
    private String spouseName;

    @Column(name = "gender_name")
    private String genderName;
    
    @Column(name = "gender_id")
    private String genderId;

    @Column(name = "marital_status")
    private String maritalStatus;

    @Column(name = "marital_status_id")
    private String maritalStatusId;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "dob")
    private LocalDate dob;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "join_date")
    private LocalDate joinDate;

    @Column(name = "place_of_birth")
    private String placeOfBirth;

    @Column(name = "contact_number")
    private String contactNumber ;


    //other
    @Column(name = "religion")
    private String religion;

    @Column(name = "religion_id")
    private String religionId;

    @Column(name = "blood_group")
    private String bloodGroup;

    @Column(name = "blood_group_id")
    private String bloodGroupId;

    @Column(name = "nationality")
    private String nationality;


    @Column(name = "employee_type_enum_key", length = 40)
    @Enumerated(EnumType.STRING)
    private EmployeeTypeEnum employeeTypeEnumKey;
    @Column(name = "employee_type_enum_value", length = 50)
    private String employeeTypeEnumValue;

    @Column(name = "email_personal")
    private String emailPersonal;

    @Column(name = "email_official")
    private String emailOfficial;

    @Column(name = "card_no")
    private String cardNo;

    @Column(name = "opd_consultation_fee")
    private Double opdConsultationFee;

    @Column(name = "ipd_consultation_fee")
    private Double ipdConsultationFee;

    @Column(name = "degree1")
    private String degree1;

    @Column(name = "degree2")
    private String degree2;

    @Column(name = "degree3")
    private String degree3;

    @Column(name = "degree4")
    private String degree4;

    @Column(name = "tin_no")
    private String tinNo;

    private String drivingLicenceNo;

    @Column(name = "passport_no")
    private String passportNo;

    @Column(name = "reporting_to")
    private String reportingTo;

    @Column(name = "phone_home")
    private String phoneHome;

    @Column(name = "phone_office")
    private String phoneOffice;

    //address
    private String presentAddress1;
    private String presentAddress2;
    private String presentAddress3;
    private String presentAddressPost;
    private String presentAddressDistrict;
    private String presentAddressCountry;
    private String presentCareOfAddress;

    private String permanentAddress1;
    private String permanentAddress2;
    private String permanentAddress3;
    private String permanentAddressPost;
    private String permanentAddressDistrict;
    private String permanentAddressCountry;

    @Column(name = "profile_image_file_id")
    private String profileImageFileId;

    @Column(name = "signature_file_id")
    private String signatureFileId;

    @OneToMany(mappedBy = "employee",fetch = FetchType.LAZY)
    private List<EmployeeDepartment> employeeDepartmentList;

    @OneToMany(mappedBy = "employee",fetch = FetchType.LAZY)
    private List<EmployeeRoom> employeeRoomList;
    
    @Column( name = "menuWithApiDtoJson" )
    @Lob
    private String menuWithApiDtoJson;
    
    
    public Employee(String id) {
        this.id = id;
    }



  /*
    @Column(name = "designation")
    private String designation;

    @Column(name = "prefered_addr")
    private String preferredAddress;

    @Column(name = "referal_ind")
    private Integer referralInd;

    @Column(name = "reporting_ind")
    private Integer reportingInd;

    @Column(name = "ws_ind")
    private Integer wsInd;

    @Column(name = "rep_type")
    private String repType;

    @Column(name = "int_ext_ind")
    private Integer intExtInd;

    @Column(name = "opd_consultation_ind")
    private Integer opdConsultationInd;

    @Column(name = "opd_appointment_pol")
    private Integer opdAppointmentPol;

    @Column(name = "opd_confeecoll_pol")
    private Integer opdConfeecollPol;

    @Column(name = "avg_duration_min")
    private Integer avgDurationMin;

    @Column(name = "avg_load_per_day")
    private Integer avgLoadPerDay;

    @Column(name = "block_load")
    private Integer blockLoad;

    @Column(name = "ipd_consultation_ind")
    private Integer ipdConsultationInd;

    @Column(name = "emr_consultation_ind")
    private Integer ermConsultationInd;

    @Column(name = "primary_doctor_ind")
    private Integer primaryDoctorInd;

    @Column(name = "duty_doctor_ind")
    private Integer dutyDoctorInd;

    @Column(name = "anaestesiologis_ind")
    private Integer anaestesiologisInd;

    @Column(name = "nurse_ind")
    private Integer nurseInd;

    @Column(name = "sample_coll_ind")
    private Integer sampleCollInd;

    @Column(name = "surgeon_ind")
    private Integer surgeonInd;

    @Column(name = "specialization_pk_no")
    private Long specializationId;

    @Column(name = "room_no")
    private Long roomNo;

    @Column(name = "emr_consultation_fee")
    private Double emrConsultationFee;

    @Column(name = "daycare_consultation_fee")
    private Double dayCareConsultationFee;

    @Column(name = "opd_consultation_fee_fl")
    private Double opdConsultationFeeFl;

    @Column(name = "opd_consultation_fee_rp")
    private Double opdConsultationFeeRp;

    @Column(name = "opd_consultation_period")
    private Double opdConsultationPeriod;

    @Column(name = "daycare_ind")
    private Double daycareInd;

    @Column(name = "opd_consultation_fee_staff")
    private Double opdConsultationFeeStaff;

    @Column(name = "offday_remarks")
    private Double offdayRemarks;

    @Column(name = "doctor_signature")
    private Double doctorSignature;

    @Column(name = "qualification")
    private Double qualification;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "ss_no")
    private String ssNo;

    @Column(name = "fax_no")
    private String faxNo;

    @Column(name = "pe_care_of_addr")
    private String peCareOfAddress;


    @Column(name = "referral_not_teken")
    private String referralNotTaken;

    @Column(name = "act_ipd_consultation_fee")
    private Double actIpdConsultationFee;

    @Column(name = "disc_aloewd")
    private Integer dueAllowed;

    @Column(name = "doc_com_ind")
    private Integer docComInd;

    @Column(name = "doc_com_pct")
    private Double docComPct;

    @Column(name = "doc_lic_no")
    private String docLicenceNo;

    */


}
