package com.pragma.personas.api;

import com.pragma.personas.api.dto.PersonRequest;
import com.pragma.personas.api.dto.PersonResponse;
import com.pragma.personas.usecase.getperson.GetPersonUseCase;
import com.pragma.personas.usecase.saveperson.SavePersonUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class ApiRest {

    private final SavePersonUseCase savePersonUseCase;
    private final GetPersonUseCase getPersonUseCase;

    @PostMapping("/guardarpersona")
    @ResponseStatus(HttpStatus.CREATED)
    public PersonResponse savePerson(@RequestBody PersonRequest request) {
        return PersonResponse.from(savePersonUseCase.execute(request.toModel()));
    }

    @GetMapping("/consultarpersona/{identificationNumber}")
    public PersonResponse getPerson(@PathVariable("identificationNumber") String identificationNumber) {

        return PersonResponse.from(getPersonUseCase.execute(identificationNumber))

                ;

    }

}
