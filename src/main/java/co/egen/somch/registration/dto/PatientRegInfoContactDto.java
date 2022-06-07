package co.egen.somch.registration.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoContactDto {

  private String phoneNumber;
  private String email;
  private String passportNumber;
  private String birthCertificateNumber;

  private String presentDivisionId;
  private String presentDistrictId;
  private String presentUpazilaId;

  private String presentAddressDivision;
  private String presentAddressDistrict;
  private String presentAddressUpazila;
  private String presentAddress;

  private String permanentDivisionId;
  private String permanentDistrictId;
  private String permanentUpazilaId;

  private String permanentAddressDivision;
  private String permanentAddressDistrict;
  private String permanentAddressUpazila;
  private String permanentAddress;
}
