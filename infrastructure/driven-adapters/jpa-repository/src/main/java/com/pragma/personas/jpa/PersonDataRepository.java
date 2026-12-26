package com.pragma.personas.jpa;

import com.pragma.personas.jpa.entity.PersonData;
import org.springframework.data.repository.CrudRepository;

public interface PersonDataRepository extends CrudRepository<PersonData, String> {
}
