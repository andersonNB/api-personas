package com.pragma.personas.api.dto;

import com.pragma.personas.model.person.Person;

public record PersonResponse(String identificationNumber, String name, String email) {

    public static PersonResponse from(Person person) {

        return new PersonResponse(person.getIdentificationNumber(), person.getName(), person.getEmail());

    }

}
