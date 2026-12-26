package com.pragma.personas.usecase.saveperson;

import com.pragma.personas.model.exception.PersonAlreadyExistsException;
import com.pragma.personas.model.person.Person;
import com.pragma.personas.model.person.gateways.PersonRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SavePersonUseCase {

    private final PersonRepository personRepository;


    public Person execute(Person person) {

        person.validate();

        if (personRepository.findById(person.getIdentificationNumber()).isPresent()) {
            throw new PersonAlreadyExistsException("Ya existe una persona con esa identificación");
        }

        return personRepository.save(person);

    }

}
