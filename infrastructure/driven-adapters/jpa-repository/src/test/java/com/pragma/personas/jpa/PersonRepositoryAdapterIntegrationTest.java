package com.pragma.personas.jpa;

import com.pragma.personas.jpa.config.JpaConfig;
import com.pragma.personas.model.exception.PersonAlreadyExistsException;
import com.pragma.personas.model.person.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest(classes = PersonRepositoryAdapterIntegrationTest.TestApplication.class, properties = {
        "spring.datasource.url=jdbc:h2:mem:adapter;MODE=MySQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.datasource.driverClassName=org.h2.Driver",
        "spring.jpa.databasePlatform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class PersonRepositoryAdapterIntegrationTest {

    @Autowired
    private PersonRepositoryAdapter adapter;

    @Test
    void shouldRejectDuplicatedIdentificationWithoutOverwriting() {
        adapter.save(new Person("1090123456", "Ana Perez", "ana@correo.com"));
        Person other = new Person("1090123456", "Luis Gomez", "luis@correo.com");

        assertThatThrownBy(() -> adapter.save(other)).isInstanceOf(PersonAlreadyExistsException.class);

        assertThat(adapter.findById("1090123456")).get()
                .extracting(Person::getName).isEqualTo("Ana Perez");
    }

    @Test
    void shouldSaveOnlyOneWhenRequestsAreSimultaneous() throws Exception {
        int requests = 8;
        CountDownLatch start = new CountDownLatch(1);
        List<Future<Boolean>> results = new ArrayList<>();

        try (ExecutorService executor = Executors.newFixedThreadPool(requests)) {
            for (int i = 0; i < requests; i++) {
                Person person = new Person("1090999999", "Persona " + i, "persona@correo.com");
                results.add(executor.submit(() -> {
                    start.await();
                    try {
                        adapter.save(person);
                        return true;
                    } catch (PersonAlreadyExistsException ex) {
                        return false;
                    }
                }));
            }
            start.countDown();

            int saved = 0;
            for (Future<Boolean> result : results) {
                if (result.get()) {
                    saved++;
                }
            }
            assertThat(saved).isEqualTo(1);
        }
    }

    @Test
    void shouldNotReportOtherDatabaseErrorsAsDuplicates() {
        Person person = new Person("1090555555", "x".repeat(300), "ana@correo.com");

        assertThatThrownBy(() -> adapter.save(person)).isInstanceOf(DataIntegrityViolationException.class);
    }

    @Configuration
    @EnableAutoConfiguration
    @Import({JpaConfig.class, PersonRepositoryAdapter.class})
    static class TestApplication {
    }
}
