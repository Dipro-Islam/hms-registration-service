package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;

@Entity
@Table(name = "ssa_serviceunit")
@Getter
@Setter
public class Department extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "su_pk_no")
    private Long id;

    @Column(name = "su_uid")
    private String departmentUid;

    @Column(name = "su_pk_no_parent")
    private Long departmentParentId;

    @Column(name = "su_name")
    @NotBlank
    private String departmentName;

    @Column(name = "report_header")
    private String reportHeader;

    @Column(name = "su_hod")
    private Integer suHod;

    @Column(name = "clinical_su_ind")
    private Integer clinicalSuInd;

    @Column(name = "med_store_ind")
    private Integer medStoreInd;

    @Column(name = "radiology_ind")
    private Integer radiologyInd;

    @Column(name = "pathology_ind")
    private Integer pathologyInd;

    @Column(name = "ipd_ind")
    private Integer ipdInd;

    @Column(name = "ot_ind")
    private Integer otInd;

    @Column(name = "dental_ind")
    private Integer dentalInd;

    @Column(name = "eye_ind")
    private Integer eyeInd;

    @Column(name = "inv_store_ind")
    private Integer invStoreInd;

    @Column(name = "default_ind")
    private Integer defaultInd;

    @Column(name = "cash_point_ind")
    private Integer cashPointInd;

    @Column(name = "status")
    private Integer status;

}
