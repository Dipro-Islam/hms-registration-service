package co.egen.somch.registration.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Data
@Table(name = "reg_patient_reg_doc")
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientRegDoc extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "name")
  private String name;
  
  @Column(name = "file_id")
  private String fileId;
  
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "patient_reg_info_id")
  private PatientRegInfo patientRegInfo;
  
  @Column(name = "patient_reg_info_id", insertable = false, updatable = false)
  private String patientRegInfoId;
  
  
}
