package com.pragma.personas.usecase.getperson;

import com.pragma.personas.model.exception.PersonNotFoundException;
import com.pragma.personas.model.person.Person;
import com.pragma.personas.model.person.gateways.PersonRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetPersonUseCase {

    private final PersonRepository personRepository;

    public Person execute(String identificationNumber) {

        return personRepository.findById(identificationNumber)
                .orElseThrow(() -> new PersonNotFoundException("No existe una persona con esa identificación"));
    }

}
