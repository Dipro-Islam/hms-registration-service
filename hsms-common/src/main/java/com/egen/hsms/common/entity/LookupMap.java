package com.egen.hsms.common.entity;

import io.swagger.models.auth.In;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Table(name = "ssa_lookupmap")
@Getter
@Setter
@ToString
public class LookupMap extends Auditable<String>{


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "lookupmap_pk_no")
    private Long id;

    @Column(name = "mapping_pk_no1")
    private Long userId;

    @Column(name = "mapping_pk_no2")
    private Long roomId;

    @Column(name = "lookupmap_desc")
    private String lookupMapDescription;

    @Column(name = "serial_no")
    private Integer serialNo;

    @Column(name = "lookup_pk_no")
    private Integer lookupId;

    @Column(name = "status")
    private Integer status;
}
