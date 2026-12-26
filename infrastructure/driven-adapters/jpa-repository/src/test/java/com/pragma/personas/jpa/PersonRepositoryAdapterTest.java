package com.pragma.personas.jpa;

import com.pragma.personas.jpa.entity.PersonData;
import com.pragma.personas.model.person.Person;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonRepositoryAdapterTest {

    private static final Person PERSON = new Person("1090123456", "Ana Perez", "ana@correo.com");

    @Mock
    private PersonDataRepository repository;

    @InjectMocks
    private PersonRepositoryAdapter adapter;

    @Test
    void shouldMapEveryFieldWhenSaving() {
        when(repository.save(any(PersonData.class))).thenAnswer(call -> call.getArgument(0));

        assertThat(adapter.save(PERSON)).usingRecursiveComparison().isEqualTo(PERSON);
    }

    @Test
    void shouldFindById() {
        when(repository.findById("1090123456"))
                .thenReturn(Optional.of(new PersonData("1090123456", "Ana Perez", "ana@correo.com")));

        assertThat(adapter.findById("1090123456")).get().usingRecursiveComparison().isEqualTo(PERSON);
    }

    @Test
    void shouldReturnEmptyWhenPersonDoesNotExist() {
        when(repository.findById("1090123456")).thenReturn(Optional.empty());

        assertThat(adapter.findById("1090123456")).isEmpty();
    }
}
