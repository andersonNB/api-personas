package com.pragma.personas.model.person;

import com.pragma.personas.model.exception.InvalidPersonException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PersonTest {

    private static Person.PersonBuilder validPerson() {
        return Person.builder().identificationNumber("1090123456").name("Ana Perez").email("ana@correo.com");
    }

    @ParameterizedTest
    @ValueSource(strings = {"12345", "123456789012345"})
    void shouldAcceptIdentificationWithinLimits(String identificationNumber) {
        Person person = validPerson().identificationNumber(identificationNumber).build();

        assertThatCode(person::validate).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "1234", "1234567890123456", "12345A"})
    void shouldRejectInvalidIdentification(String identificationNumber) {
        Person person = validPerson().identificationNumber(identificationNumber).build();

        assertThatThrownBy(person::validate)
                .isInstanceOf(InvalidPersonException.class)
                .hasMessageContaining("identificación");
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "   "})
    void shouldRejectMissingName(String name) {
        Person person = validPerson().name(name).build();

        assertThatThrownBy(person::validate)
                .isInstanceOf(InvalidPersonException.class)
                .hasMessageContaining("nombre");
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "ana", "ana@correo", "@correo.com", "ana perez@correo.com"})
    void shouldRejectInvalidEmail(String email) {
        Person person = validPerson().email(email).build();

        assertThatThrownBy(person::validate)
                .isInstanceOf(InvalidPersonException.class)
                .hasMessageContaining("email");
    }

    @Test
    void shouldAcceptValidPerson() {
        assertThatCode(validPerson().build()::validate).doesNotThrowAnyException();
    }
}
