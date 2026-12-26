package com.pragma.personas.api;

import com.pragma.personas.api.config.GlobalExceptionHandler;
import com.pragma.personas.model.exception.InvalidPersonException;
import com.pragma.personas.model.exception.PersonAlreadyExistsException;
import com.pragma.personas.model.exception.PersonNotFoundException;
import com.pragma.personas.model.person.Person;
import com.pragma.personas.usecase.getperson.GetPersonUseCase;
import com.pragma.personas.usecase.saveperson.SavePersonUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ApiRestTest {

    private static final String ID = "1090123456";
    private static final String BODY = """
            {"identificationNumber":"1090123456","name":"Ana Perez","email":"ana@correo.com"}
            """;

    @Mock
    private SavePersonUseCase savePersonUseCase;
    @Mock
    private GetPersonUseCase getPersonUseCase;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new ApiRest(savePersonUseCase, getPersonUseCase))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void shouldReturn201WithSavedPerson() throws Exception {
        when(savePersonUseCase.execute(any())).thenAnswer(call -> call.getArgument(0));

        save().andExpect(status().isCreated())
                .andExpect(jsonPath("$.identificationNumber").value(ID))
                .andExpect(jsonPath("$.name").value("Ana Perez"))
                .andExpect(jsonPath("$.email").value("ana@correo.com"));
    }

    @Test
    void shouldReturn400WhenPersonIsInvalid() throws Exception {
        when(savePersonUseCase.execute(any())).thenThrow(new InvalidPersonException("dato inválido"));

        save().andExpect(status().isBadRequest()).andExpect(jsonPath("$.message").value("dato inválido"));
    }

    @Test
    void shouldReturn409WhenPersonAlreadyExists() throws Exception {
        when(savePersonUseCase.execute(any())).thenThrow(new PersonAlreadyExistsException("ya existe"));

        save().andExpect(status().isConflict()).andExpect(jsonPath("$.message").value("ya existe"));
    }

    @Test
    void shouldReturn200WithExistingPerson() throws Exception {
        when(getPersonUseCase.execute(ID)).thenReturn(new Person(ID, "Ana Perez", "ana@correo.com"));

        mockMvc.perform(get("/api/consultarpersona/{id}", ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ana Perez"));
    }

    @Test
    void shouldReturn404WhenPersonDoesNotExist() throws Exception {
        when(getPersonUseCase.execute(ID)).thenThrow(new PersonNotFoundException("no existe"));

        mockMvc.perform(get("/api/consultarpersona/{id}", ID))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("no existe"));
    }

    private ResultActions save() throws Exception {
        return mockMvc.perform(post("/api/guardarpersona").contentType(MediaType.APPLICATION_JSON).content(BODY));
    }
}
