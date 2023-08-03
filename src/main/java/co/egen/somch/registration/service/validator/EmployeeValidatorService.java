package co.egen.somch.registration.service.validator;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.EmployeeWithPasswordDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.registration.entity.Employee;
import co.egen.somch.registration.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.stream.IntStream;

@Service
@RequiredArgsConstructor
public class EmployeeValidatorService {

  private final EmployeeRepository employeeRepository;

  public Employee ifFoundByIdReturnElseThrow(String id) {
    Objects.requireNonNull(id);
    return employeeRepository.findById(id)
        .orElseThrow(() -> new UserInformException(String
            .format("Employee not found with id [%s]", id)));
  }

  public Employee ifFoundByUsernameReturnElseThrow(String username) {
    Objects.nonNull(username);
    return employeeRepository.findByUsername(username)
        .orElseThrow(() -> new UserInformException(String
            .format("Employee not found with username [%s]", username)));
  }

  public void ifFoundByUsernameThrow(String username) {
    Objects.nonNull(username);
    employeeRepository.findByUsername(username.trim())
        .ifPresent(itm -> {
          throw new UserInformException(String
              .format("Username [%s] already exist!", username));
        });
  }

  public void ifFoundByEmployeeNcIdThrow(String employeeNcId) {
    Objects.nonNull(employeeNcId);
    employeeRepository.findByEmployeeNcId(employeeNcId.trim())
        .ifPresent(itm -> {
          throw new UserInformException(String
              .format("Employee NC ID [%s] already exist!", employeeNcId));
        });
  }

  public void ifInvalidPasswordThrow(EmployeeWithPasswordDto employeeWithPasswordDto) {
    // password has to be minimum 1 character upper , minimum 1 character lower and minimum 6 digit
    if (!isValidPassword(employeeWithPasswordDto.getPassword())) {
      throw new UserInformException("Password policy violation error !!!");
    }
  }

  public void ifDuplicateUsernameFoundThrow(EmployeeWithPasswordDto employeeWithPasswordDto,
                                            Employee employee) {

    if (isUsernameExists(employeeWithPasswordDto) && !employee.getUsername().equals(employeeWithPasswordDto.getUsername())) {
      throw new UserInformException(String
          .format("Username [%s] already exist!", employeeWithPasswordDto.getUsername()));
    }
  }

  public void ifDuplicateEmployeeNcIdFoundThrow(EmployeeWithPasswordDto employeeWithPasswordDto,
                                                Employee employee) {

    if (isEmployeeNcIdExists(employeeWithPasswordDto) && !employee.getEmployeeNcId().equals(employeeWithPasswordDto.getEmployeeNcId())) {
      throw new UserInformException(String
          .format("Employee NC ID [%s] already exist!", employeeWithPasswordDto.getEmployeeNcId()));
    }
  }

  public boolean isEmployeeNcIdExists(EmployeeDto employeeDto) {
    return employeeRepository.findByEmployeeNcId(employeeDto.getEmployeeNcId()).isPresent();
  }

  public boolean isUsernameExists(EmployeeDto employeeDto) {
    return employeeRepository.findByUsername(employeeDto.getUsername()).isPresent();
  }

  public static boolean isValidPassword(String password) {
    return password.length() >= 6 && isUpperCharacterExists(password)
        && isLowerCharacterExists(password)
        && !isSpaceCharacterExists(password);
  }

  public static boolean isUpperCharacterExists(String password) {
    return IntStream.range(0, password.length())
        .filter(itm -> Character.isUpperCase(password.charAt(itm)))
        .findFirst().isPresent();
  }

  public static boolean isLowerCharacterExists(String password) {
    return IntStream.rangeClosed(0, password.length())
        .filter(itm -> !Character.isUpperCase(password.charAt(itm)))
        .findFirst().isPresent();
  }

  public static boolean isSpaceCharacterExists(String password) {
    return IntStream.range(0, password.length())
        .filter(itm -> Character.isSpaceChar(password.charAt(itm)))
        .findFirst().isPresent();
  }


}
