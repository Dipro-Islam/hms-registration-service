package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.PersonDto;
import com.egen.hsms.common.entity.Person;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.repository.PersonRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }


    public void createPerson(PersonDto personDto) {
        Person person = new ModelMapper().map(personDto, Person.class);

        personRepository.save(person);
    }

    public PersonDto getPersonById(Long id) {
        Optional<Person> personOptional = personRepository.findById(id);
        if(personOptional.isPresent()) {
            throw new NotFoundException(String.format("Person not found with id [%s]", id));
        }

        return personOptional.map(person -> new ModelMapper().map(person, PersonDto.class))
                .orElse(new PersonDto());

    }
}
