package com.pragma.personas.jpa.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.domain.Persistable;

@Entity
@Table(name = "persons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonData implements Persistable<String> {

    @Id
    @Column(name = "identification_number", length = 15)
    private String identificationNumber;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Override
    public String getId() {
        return identificationNumber;
    }

    //isNew() le dice a spring que haga INSERT nunca UPDATE
    @Override
    public boolean isNew() {
        return true;
    }
}
