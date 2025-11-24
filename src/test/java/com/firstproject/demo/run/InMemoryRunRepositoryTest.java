package com.firstproject.demo.run;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InMemoryRunRepositoryTest {
    InMemoryRunRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryRunRepository();
        repository.create(new Run(1, "Test Run", LocalDateTime.now(), LocalDateTime.now().plusHours(1), 5, Location.OUTDOOR));
        repository.create(new Run(2, "Another Run", LocalDateTime.now(), LocalDateTime.now().plusHours(2), 10, Location.INDOOR));
    }

    @Test
    void testCount() {
        int c = repository.count();
        assertEquals(2, c, "Count should be 2 after setup");
    }

    @Test
    void testCreate() {
        repository.create(new Run(3, "New Run", LocalDateTime.now(), LocalDateTime.now().plusHours(1), 7, Location.OUTDOOR));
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
    void testFindByLocation() {
        var outdoorRuns = repository.findByLocation(Location.OUTDOOR);
        assertEquals(1, outdoorRuns.size(), "There should be 1 outdoor run");
        assertEquals("Test Run", outdoorRuns.get(0).title(), "Outdoor run name should match");
    }

    @Test
    void testSaveAll() {
        var newRuns = java.util.List.of(
            new Run(3, "Run 3", LocalDateTime.now(), LocalDateTime.now().plusHours(1), 6, Location.INDOOR),
            new Run(4, "Run 4", LocalDateTime.now(), LocalDateTime.now().plusHours(2), 8, Location.OUTDOOR)
        );
        repository.saveAll(newRuns);
        assertEquals(4, repository.count(), "Count should be 4 after saving multiple runs");
    }

    @Test
    void testUpdate() {
        var updatedRun = new Run(1, "Updated Test Run", LocalDateTime.now(), LocalDateTime.now().plusHours(1), 5, Location.OUTDOOR);
        repository.update(updatedRun, 1);
        var runOpt = repository.findById(1);
        assertEquals(true, runOpt.isPresent(), "Run with ID 1 should be present after update");
        assertEquals("Updated Test Run", runOpt.get().title(), "Run name should be updated");
    }
}
