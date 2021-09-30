package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.entity.Person;
import com.egen.hsms.common.entity.ServiceUnit;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.PersonRepository;
import com.egen.hsms.utill.common.DateUtility;
import com.egen.hsms.utill.common.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    public void createPerson(PersonDto personDto) {
        Person person = new ModelMapper().map(personDto, Person.class);
        person.setStatus(ObjectUtils
                .requireNonNullElse(personDto.getStatus(), 1));
        personRepository.save(person);
    }

    public PersonDto getPersonById(Long id) {
        Optional<Person> personOptional = personRepository.findById(id);

        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }

        return personOptional.map(person -> new ModelMapper().map(person, PersonDto.class)).orElse(new PersonDto());

    }

    public void updatePerson(Long id, PersonDto personDto) {
        Optional<Person> personOptional = personRepository.findById(id);
        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }
        personOptional.ifPresent(person -> {
            person = getPerson(personDto);
            personRepository.save(person);
        });

    }

    public void changePersonStatus(Long id) {

        Optional<Person> personOptional = personRepository.findById(id);

        if(!personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }

        personOptional.ifPresent(person -> {
            person.setStatus(0);
            personRepository.save(person);
        });
    }

    public List<PersonDto> getAllActiveEmployee() {
        return personRepository.findAllByStatus(1).stream()
                .map(person -> new ModelMapper().map(person, PersonDto.class))
                .collect(Collectors.toList());
    }
    
    public Person getPerson(PersonDto personDto){
        Person person = new ModelMapper().map(personDto, Person.class);
        person.setSalutation(ObjectUtils.defaultIfNull(personDto.getSalutation()));
        person.setFullName(ObjectUtils.defaultIfNull(personDto.getFullName()));
        person.setFatherName(ObjectUtils.defaultIfNull(personDto.getFatherName()));
        person.setMotherName(ObjectUtils.defaultIfNull(personDto.getMotherName()));
        person.setSpouseName(ObjectUtils.defaultIfNull(personDto.getSpouseName()));
        person.setGenderTxt(ObjectUtils.defaultIfNull(personDto.getGenderTxt()));
        person.setMaritalTxt(ObjectUtils.defaultIfNull(personDto.getMaritalTxt()));
        person.setDob(DateUtility.getDateOrNullElse(personDto.getDob()));
        person.setServiceUnitId(ObjectUtils.defaultIfNull(personDto.getServiceUnitId()));
        person.setJoinDate(DateUtility.getDateOrNullElse(personDto.getJoinDate()));
        person.setJobTitleId(ObjectUtils.defaultIfNull(personDto.getJobTitleId()));
        person.setJobType(ObjectUtils.defaultIfNull(personDto.getJobType()));
        person.setBloodGroup(ObjectUtils.defaultIfNull(personDto.getBloodGroup()));
        person.setReligion(ObjectUtils.defaultIfNull(personDto.getReligion()));
        person.setPhoneHome(ObjectUtils.defaultIfNull(personDto.getPhoneHome()));
        person.setPhoneMobile(ObjectUtils.defaultIfNull(personDto.getPhoneMobile()));
        person.setPhoneOffice(ObjectUtils.defaultIfNull(personDto.getPhoneOffice()));
        person.setNationality(ObjectUtils.defaultIfNull(personDto.getNationality()));
        person.setPresentAddress1(ObjectUtils.defaultIfNull(personDto.getPresentAddress1()));
        person.setPresentAddressDist(ObjectUtils.defaultIfNull(personDto.getPresentAddressDist()));
        person.setPermanentAddress1(ObjectUtils.defaultIfNull(personDto.getPermanentAddress1()));
        person.setPermanentAddressDistrict(ObjectUtils.defaultIfNull(personDto.getPermanentAddressDistrict()));
        person.setIpdConsultationFee(ObjectUtils.defaultIfNull(personDto.getIpdConsultationFee()));
        person.setDegree1(ObjectUtils.defaultIfNull(personDto.getDegree1()));
        person.setDegree2(ObjectUtils.defaultIfNull(personDto.getDegree2()));
        person.setDegree3(ObjectUtils.defaultIfNull(personDto.getDegree3()));
        person.setDegree4(ObjectUtils.defaultIfNull(personDto.getDegree4()));
        person.setEmailPersonal(ObjectUtils.defaultIfNull(personDto.getEmailPersonal()));
        person.setEmailOfficial(ObjectUtils.defaultIfNull(personDto.getEmailOfficial()));
        person.setPlaceOfBirth(ObjectUtils.defaultIfNull(personDto.getPlaceOfBirth()));
        person.setCardNo(ObjectUtils.defaultIfNull(personDto.getCardNo()));
        person.setStatus(ObjectUtils.requireNonNullElse(personDto.getStatus(),1));
        return person;
    }
    
    
}
