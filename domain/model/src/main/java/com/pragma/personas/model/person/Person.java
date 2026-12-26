package com.pragma.personas.model.person;

import com.pragma.personas.model.exception.InvalidPersonException;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Person {

    private String identificationNumber;
    private String name;
    private String email;


    public void validate() {
        if (identificationNumber == null || !identificationNumber.matches("\\d{5,15}")) {
            throw new InvalidPersonException("El número de identificación debe tener entre 5 y 15 dígitos");
        }

        if (name == null || name.isBlank()) {
            throw new InvalidPersonException("El nombre es obligatorio");
        }

        if (email == null || !email.matches("[^@\\s]+@[^@\\s.]+\\.[^@\\s]+")) {
            throw new InvalidPersonException("El email no es válido");
        }
    }

}
