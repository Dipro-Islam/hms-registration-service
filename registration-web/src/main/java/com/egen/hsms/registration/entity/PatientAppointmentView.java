package com.egen.hsms.registration.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.persistence.*;
import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "rams_appointed_patlist_vw")
@Data
public class PatientAppointmentView {

    @Id
    @Column(name = "patapp_pk_no")
    private Long patientAppointmentNo;

    @Column(name = "patapp_date")
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Temporal(TemporalType.TIMESTAMP)
    private Date patientAppointmentDate;

    @Column(name = "doctor_person_pk_no")
    private Long doctorPersonPkNo;

    @Column(name = "patient_pk_no")
    private Long patientId;

    @Column(name = "registraton_no")
    private String registrationNo;

    @Column(name = "su_pk_no")
    private Long departmentId;

    @Column(name = "app_sl")
    private Integer appSl;

    @Column(name = "su_name")
    private String departmentName;

    @Column(name = "service_number")
    private String serviceNumber;

    @Column(name = "rank_name")
    private String rankName;

    @Column(name = "patient_name")
    private String patientName;

    @Column(name = "mobile")
    private String mobile;

    @Column(name = "unit_name")
    private String unitName;

    @Column(name = "patient_photo")
    private String patientPhoto;

    @Column(name = "pat_relation")
    private String patRelation;

    @Column(name = "hospital_name")
    private String hospitalName;

    @Column(name = "referred_ind")
    private Integer referredInd;

    @Column(name = "appoint_status")
    private Integer appointStatus;

    @Column(name = "room_pk_no")
    private Long roomPkNo;

    @Column(name = "room_name")
    private String roomName;

    @Column(name = "priority_lup_desc")
    private String priorityLupDesc;

    @Column(name = "appoint_type")
    private String appointType;

    @Column(name = "age")
    private String age;

    @Column(name = "age_dd")
    private Integer ageDd;

    @Column(name = "age_mm")
    private Integer ageMm;

    @Column(name = "age_yy")
    private Integer ageYy;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "dob")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dob;

    @Column(name = "referred_to_su")
    private Double referredToDepartment;

    @Column(name = "referred_to_su_name")
    private String referredToDepartmentName;

    @Column(name = "referred_accept_frm_su")
    private Double referredAcceptFromDepartment;

    @Column(name = "chief_complaints")
    private String chiefComplaints;

    @Column(name = "priority_lup_pk_no")
    private Long priorityId;

    @Column(name = "patient_type_name")
    private String patientTypeName;
}
