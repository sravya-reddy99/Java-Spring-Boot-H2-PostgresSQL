package com.firstproject.demo.run;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class InMemoryRunRepository {

    private List<Run> runs = new java.util.ArrayList<>();

    public List<Run> findAll() {
        return runs;
    }

    public Optional<Run> findById(Integer id) {
        return runs.stream()
                .filter(run -> run.id().equals(id))
                .findFirst();
    }

    void create(Run run) {
        runs.add(run);
    }

    void update(Run run, Integer id) {
        runs = runs.stream()
                .map(r -> r.id().equals(id) ? run : r)
                .toList();
    }

    void delete(Integer id) {
        runs = runs.stream()
                .filter(r -> r.id().equals(id))
                .toList();
    }

    public int count() {
        return runs.size();
    }

    public void saveAll(List<Run> runList) {
        runList.stream().forEach(r -> {
            create(r);
        });
    }

    public List<Run> findByLocation(Location location) {
        return runs.stream()
                .filter(run -> run.location() == location)
                .toList();
    }   

    @PostConstruct
    private void init() {
        // Add some sample data
        runs.add(new Run(1, "Morning Run", java.time.LocalDateTime.now().minusHours(2), java.time.LocalDateTime.now().minusHours(1), 5, Location.OUTDOOR));
        runs.add(new Run(2, "Evening Run", java.time.LocalDateTime.now().minusHours(5), java.time.LocalDateTime.now().minusHours(4), 3, Location.INDOOR)); 
        runs.add(new Run(3, "Afternoon Run", java.time.LocalDateTime.now().minusHours(8), java.time.LocalDateTime.now().minusHours(7), 4, Location.OUTDOOR));       
    }
    
}
