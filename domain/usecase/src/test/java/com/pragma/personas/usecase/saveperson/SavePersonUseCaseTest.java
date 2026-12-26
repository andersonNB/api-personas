package com.pragma.personas.usecase.saveperson;

import com.pragma.personas.model.exception.InvalidPersonException;
import com.pragma.personas.model.exception.PersonAlreadyExistsException;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SavePersonUseCaseTest {

    private static final String ID = "1090123456";

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private SavePersonUseCase useCase;

    @Test
    void shouldSaveNewPerson() {
        Person person = new Person(ID, "Ana Perez", "ana@correo.com");
        when(personRepository.findById(ID)).thenReturn(Optional.empty());
        when(personRepository.save(person)).thenReturn(person);

        assertThat(useCase.execute(person)).isSameAs(person);
    }

    @Test
    void shouldNotOverwriteExistingPerson() {
        Person person = new Person(ID, "Otra Persona", "otra@correo.com");
        when(personRepository.findById(ID)).thenReturn(Optional.of(new Person()));

        assertThatThrownBy(() -> useCase.execute(person)).isInstanceOf(PersonAlreadyExistsException.class);
        verify(personRepository, never()).save(any());
    }

    @Test
    void shouldNotTouchRepositoryWhenPersonIsInvalid() {
        Person person = new Person(ID, "", "ana@correo.com");

        assertThatThrownBy(() -> useCase.execute(person)).isInstanceOf(InvalidPersonException.class);
        verifyNoInteractions(personRepository);
    }
}
