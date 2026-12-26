package com.pragma.personas.api.dto;

import com.pragma.personas.model.person.Person;

public record PersonRequest(String identificationNumber, String name, String email) {

    public Person toModel() {
        return new Person(identificationNumber, name, email);
    }

}
