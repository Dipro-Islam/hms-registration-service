package co.egen.somch.registration.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.registration.dto.PatientAccountDto;
import co.egen.somch.registration.entity.PatientAccount;
import co.egen.somch.registration.entity.QPatientAccount;
import co.egen.somch.registration.repository.PatientAccountRepository;
import co.egen.somch.registration.service.transform.PatientTransformService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.Objects;
import java.util.Optional;

import static co.egen.somch.registration.service.transform.PatientTransformService.mapPatientDto;

@Service
@Slf4j
@RequiredArgsConstructor
public class PatientAccountService {

  private final PatientAccountRepository patientAccountRepository;
  private final EntityManager entityManager;
  private final PasswordEncoder passwordEncoder;

  public PatientAccountDto savePatient(PatientAccountDto patientAccountDto) {
    PatientAccount patientAccount = PatientTransformService.mapPatient(new PatientAccount(), patientAccountDto);

    String encodedPassword = passwordEncoder.encode(patientAccountDto.getPassword());
    patientAccount.setPassword(encodedPassword);

    PatientAccount savedPatientAccount = patientAccountRepository.save(patientAccount);
    // todo link with PatientRegInfo
    return mapPatientDto(savedPatientAccount, new PatientAccountDto());
  }

  public Page<PatientAccountDto> findAll() {
    return patientAccountRepository.findAll(PageRequest.of(0, 10))
        .map(obj -> new ModelMapper().map(obj, PatientAccountDto.class));
  }

  public void removePatient(String id) {
    Optional<PatientAccount> userOptional = patientAccountRepository.findById(id);
    if (userOptional.isPresent()) {
      throw new NotFoundException(String.format("PatientAccount not found with id [%s]", id));
    }
    userOptional.ifPresent(user -> {
      user.setEnabled(false);
      patientAccountRepository.save(user);
    });
  }

  public Boolean isExistPatientAccount(String email, String password) {
    PatientAccountDto patientAccountDto = getPatientAccountByEmailAndPassword(email, password);
    return Objects.nonNull(patientAccountDto);
  }

  public PatientAccount validateUser(String userId) {
    return patientAccountRepository.findById(userId)
        .orElseThrow(() -> new NotFoundException(String.format("Lookup Map pk1 not found with id [%s]", userId)));
  }

  private PatientAccountDto getPatientAccountByEmailAndPassword(String email, String password) {
    final QPatientAccount qPatientAccount = QPatientAccount.patientAccount;
    final JPAQuery<PatientAccount> query = new JPAQuery<>(entityManager);
    PatientAccount patientAccount = query.from(qPatientAccount)
        .where(qPatientAccount.email.eq(email))
        .fetchFirst();
    if (passwordEncoder.matches(password, patientAccount.getPassword())) {
      return mapPatientDto(patientAccount, new PatientAccountDto());
    } else {
      return null;
    }
  }
}
