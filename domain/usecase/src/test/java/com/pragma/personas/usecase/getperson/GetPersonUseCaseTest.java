package com.pragma.personas.usecase.getperson;

import com.pragma.personas.model.exception.PersonNotFoundException;
import com.pragma.personas.model.person.Person;
import com.pragma.personas.model.person.gateways.PersonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetPersonUseCaseTest {

    private static final String ID = "1090123456";

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private GetPersonUseCase useCase;

    @Test
    void shouldReturnExistingPerson() {
        Person person = new Person(ID, "Ana Perez", "ana@correo.com");
        when(personRepository.findById(ID)).thenReturn(Optional.of(person));

        assertThat(useCase.execute(ID)).isSameAs(person);
    }

    @Test
    void shouldFailWhenPersonDoesNotExist() {
        when(personRepository.findById(ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> useCase.execute(ID)).isInstanceOf(PersonNotFoundException.class);
    }
}
