package com.pragma.personas.model.person.gateways;

import com.pragma.personas.model.person.Person;

import java.util.Optional;

public interface PersonRepository {

    Person save(Person person);

    Optional<Person> findById(String identificationNumber);
}
