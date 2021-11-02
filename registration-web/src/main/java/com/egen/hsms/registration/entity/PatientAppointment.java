package com.egen.hsms.registration.entity;

import com.egen.hsms.common.entity.Auditable;
import com.egen.hsms.common.entity.Department;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.registration.dto.AppointmentStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import javax.persistence.*;
import java.math.BigDecimal;
import java.util.Date;

@Entity
@Getter
@Setter
@Table(name = "ram_patappoint")
@ToString
public class PatientAppointment extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "patapp_pk_no")
    private Long id;

    @Column(name = "patapp_uid")
    private String appointmentUid;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "patapp_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date appointmentDate = new Date();

    @Column(name = "doctor_person_pk_no")
    private Long doctorPersonId;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_pk_no")
    private Registration registration;
    
    @Column(name = "patient_pk_no", insertable = false, updatable = false)
    private Long patientId;

    @Column(name = "patient_uid")
    private String patientUid;

    @ManyToOne
    @JoinColumn(name = "su_pk_no")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "room_pk_no")
    private Room room;
    
    @Column(name = "room_pk_no", insertable = false, updatable = false)
    private Long roomId;

    @Column(name = "priority_lup_pk_no")
    private Long priorityLookupId;

    @Column(name = "priority_lup_desc")
    private String priorityLookupDescription;

    @Column(name = "room_lup_desc")
    private String roomLookupDescription;

    @Column(name = "age_dd")
    private Integer ageDay;

    @Column(name = "age_mm")
    private Integer ageMonth;

    @Column(name = "age_yy")
    private Integer ageYear;

    @Column(name = "age")
    private String age;

    @Column(name = "appoint_type")
    private String appointType;

    @Column(name = "appoint_status")
    private Integer appointStatus;// 1- pending, 2-in ,3-out,4-absent,9-cancel

    @Column(name = "cancel_reason")
    private String cancelReason;

    @Column(name = "chief_complain")
    private String chiefComplain;

    @Column(name = "consult_in")
    private Integer consultIn;

    @Column(name = "consult_out")
    private Integer consultOut;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "consult_in_time")
    @Temporal(TemporalType.TIMESTAMP)
    private Date consultInTime = new Date();

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "consult_out_time")
    @Temporal(TemporalType.TIMESTAMP)
    private Date consultOutTime = new Date();

    @Column(name = "app_from_ind")
    private Integer appFromInd;

    @Column(name = "pat_type_pk_no")
    private Long patientTypeId;

    @Column(name = "referred_ind")
    private Integer referredInd;

    @Column(name = "referred_to_su")
    private Double referredToServiceUnit;

    @Column(name = "referred_accept_frm_su")
    private Double referredAcceptFromServiceUnit;

    @Column(name = "referred_by_doctor")
    private Double referredByDoctor;

    @Column(name = "referred_accept_ind")
    private Integer referredAcceptInd;

    @Column(name = "paetient_uid")
    private String paetientUid;

    @Column(name = "app_sl")
    private Integer appSerial;

    @Column(name = "region_name")
    private String regionName;

    @Column(name = "region_pk_no")
    private BigDecimal regionId;
    
    public AppointmentStatus getAppointStatus () {
        return AppointmentStatus.parse(this.appointStatus);
    }

    public void setAppointStatus(AppointmentStatus appointStatus) {
        this.appointStatus = appointStatus.getValue();
    }


}
