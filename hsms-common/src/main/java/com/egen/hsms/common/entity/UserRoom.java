package com.egen.hsms.common.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "ssa_user_room")
@Getter
@Setter
@ToString
public class UserRoom extends Auditable<String>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "user_room_pk_no")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_pk_no")
    private User user;
    
    @Column(name = "user_pk_no", insertable = false, updatable = false)
    private Long userId;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "room_pk_no")
    private Room room;
    
    @Column(name = "room_pk_no", insertable = false, updatable = false)
    private Long roomId;
    
    @Column(name = "state")
    private String state;
}
