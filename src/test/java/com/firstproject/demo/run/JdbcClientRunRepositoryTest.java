package com.firstproject.demo.run;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.JdbcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

@JdbcTest
@Import(JdbcClientRunRepository.class)
// @AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class JdbcClientRunRepositoryTest {

    @Autowired 
    private JdbcClientRunRepository repository;

    @BeforeEach
    void setUp() {
        repository.create(new Run(1, "Test Run", java.time.LocalDateTime.now(), java.time.LocalDateTime.now().plusHours(1), 5, Location.OUTDOOR));
        repository.create(new Run(2, "Another Run", java.time.LocalDateTime.now(), java.time.LocalDateTime.now().plusHours(2), 10, Location.INDOOR));
    }

    @Test
    void testCount() {
        int c = repository.count();
        assertEquals(2, c, "Count should be 2 after setup");
    }

    @Test
    void testCreate() {
        repository.create(new Run(3, "New Run", java.time.LocalDateTime.now(), java.time.LocalDateTime.now().plusHours(1), 7, Location.OUTDOOR));
        assertEquals(3, repository.count(), "Count should be 3 after adding a new run");    
    }

    @Test
    void testDelete() {
        repository.delete(1);
        assertEquals(1, repository.count(), "Count should be 1 after deleting a run");
    }

    @Test
    void testFindAll() {
        assertEquals(2, repository.findAll().size(), "FindAll should return 2 runs");
    }

    @Test
    void testFindById() {
        var runOpt = repository.findById(1);
        assertEquals(true, runOpt.isPresent(), "Run with ID 1 should be present");
        assertEquals("Test Run", runOpt.get().title(), "Run name should match");
    }

    @Test
    void testUpdate() {
        var updatedRun = new Run(1, "Updated Test Run", java.time.LocalDateTime.now(), java.time.LocalDateTime.now().plusHours(1), 5, Location.OUTDOOR);
        repository.update(updatedRun, 1);
        var runOpt = repository.findById(1);
        assertEquals(true, runOpt.isPresent(), "Run with ID 1 should be present after update");
        assertEquals("Updated Test Run", runOpt.get().title(), "Run name should be updated");
    }
}
