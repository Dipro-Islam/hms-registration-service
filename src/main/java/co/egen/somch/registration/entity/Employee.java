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
import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "reg_employee", uniqueConstraints={
    @UniqueConstraint( name = "uk_reg_employee_username",  columnNames ="username")
})
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Employee extends Auditable {

    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;
    
    @Column(name = "keycloakEmployeeId")
    private String keycloakEmployeeId;
    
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

    @Column(name = "marital_txt")
    private String maritalTxt;

    @Column(name = "marital_id")
    private String maritalId;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "dob")
    private LocalDate dob;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "join_date")
    private LocalDate joinDate;

    @Column(name = "jobtitle_pk_no")
    private Long jobTitleId;

    @Column(name = "job_title")
    private String jobTitle;
    
    @Column(name = "job_type")
    private String jobType;

    @NotBlank
    @Column(name = "employee_type_enum_key", length = 35, nullable = false)
    @Enumerated(EnumType.STRING)
    private EmployeeTypeEnum employeeTypeEnumKey;
    @Column(name = "employee_type_enum_value", length = 50, nullable = false)
    private String employeeTypeEnumValue;

    @Column(name = "blood_group")
    private String bloodGroup;

    @Column(name = "blood_group_id")
    private String bloodGroupId;

    @Column(name = "religion")
    private String religion;

    @Column(name = "religion_id")
    private String religionId;

    @Column(name = "phone_home")
    private String phoneHome;

    @Column(name = "phone_mobile")
    private String phoneMobile;

    @Column(name = "phone_office")
    private String phoneOffice;

    @Column(name = "nationality")
    private String nationality;

    @Column(name = "pe_addr1")
    private String presentAddress1;

    @Column(name = "pe_addr2")
    private String presentAddress2;

    @Column(name = "pe_addr3")
    private String presentAddress3;

    @Column(name = "pe_addr_post")
    private String presentAddressPost;

    @Column(name = "pe_addr_dist")
    private String presentAddressDist;

    @Column(name = "pe_addr_country")
    private String presentAddressCountry;

    @Column(name = "pre_care_of_addr")
    private String presentCareOfAddress;

    @Column(name = "pr_addr1")
    private String permanentAddress1;

    @Column(name = "pr_addr2")
    private String permanentAddress2;

    @Column(name = "pr_addr3")
    private String permanentAddress3;

    @Column(name = "pr_addr_dist")
    private String permanentAddressDistrict;

    @Column(name = "pr_addr_post")
    private String permanentAddressPost;

    @Column(name = "pr_addr_country")
    private String permanentAddressCountry;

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

    @Column(name = "opd_consultation_fee")
    private Integer opdConsultationFee;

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

    @Column(name = "ipd_consultation_fee")
    private Double ipdConsultationFee;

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

    @Column(name = "degree1")
    private String degree1;

    @Column(name = "degree2")
    private String degree2;

    @Column(name = "degree3")
    private String degree3;

    @Column(name = "degree4")
    private String degree4;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "email_personal")
    private String emailPersonal;

    @Column(name = "email_official")
    private String emailOfficial;

    @Column(name = "passport_no")
    private String passportNo;

    @Column(name = "reporting_to")
    private Double reportingTo;

    @Column(name = "drivinglc_no")
    private String drivingLicenceNo;

    @Column(name = "tin_no")
    private String tinNo;

    @Column(name = "ss_no")
    private String ssNo;

    @Column(name = "fax_no")
    private String faxNo;

    @Column(name = "pe_care_of_addr")
    private String peCareOfAddress;

    @Column(name = "place_of_birth")
    private String placeOfBirth;

    @Column(name = "card_no")
    private String cardNo;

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

    @Column(name = "profile_image_file_id")
    private BigInteger profileImageFileId;
    
    @Column(name = "signature_file_id")
    private BigInteger signatureFileId;
    
    @OneToMany(mappedBy = "employee",fetch = FetchType.LAZY)
    private List<EmployeeDepartment> employeeDepartmentList;
    
    /*@OneToMany(mappedBy = "employee",fetch = FetchType.LAZY)
    private List<DoctorRoomLog> doctorRoomLogList;*/
    
    @OneToMany(mappedBy = "employee",fetch = FetchType.LAZY)
    private List<EmployeeRoom> employeeRoomList;

    public Employee(String id) {
        this.id = id;
    }
}
