package com.pragma.personas.jpa;

import com.pragma.personas.jpa.entity.PersonData;
import com.pragma.personas.model.exception.PersonAlreadyExistsException;
import com.pragma.personas.model.person.Person;
import com.pragma.personas.model.person.gateways.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PersonRepositoryAdapter implements PersonRepository {

    private final PersonDataRepository repository;

    @Override
    public Person save(Person person) {
        PersonData data = new PersonData(person.getIdentificationNumber(), person.getName(), person.getEmail());


        try {
            return toModel(repository.save(data));

        } catch (DataIntegrityViolationException e) {

            if (repository.existsById(person.getIdentificationNumber())) {

                throw new PersonAlreadyExistsException("Ya existe una persona con esa identificación");
            }

            throw e;

        }

    }

    @Override
    public Optional<Person> findById(String identificationNumber) {
        return repository.findById(identificationNumber).map(this::toModel);
    }

    private Person toModel(PersonData data) {
        return new Person(data.getIdentificationNumber(),
                data.getName(),
                data.getEmail());
    }
}
