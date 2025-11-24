package com.firstproject.demo.run;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;
import org.springframework.util.Assert;

import jakarta.annotation.PostConstruct;

@Repository
public class JdbcClientRunRepository {

    // private List<Run> runs = new java.util.ArrayList<>();

    // public List<Run> findAll() {
    //     return runs;
    // }

    // public Optional<Run> findById(Integer id) {
    //     return runs.stream()
    //             .filter(run -> run.id().equals(id))
    //             .findFirst();
    // }

    // void create(Run run) {
    //     runs.add(run);
    // }

    // void update(Run run, Integer id) {
    //     runs = runs.stream()
    //             .map(r -> r.id().equals(id) ? run : r)
    //             .toList();
    // }

    // void delete(Integer id) {
    //     runs = runs.stream()
    //             .filter(r -> r.id().equals(id))
    //             .toList();
    // }

    // @PostConstruct
    // public void init() {
    //     // Add some sample data
    //     runs.add(new Run(1, "Morning Run", java.time.LocalDateTime.now().minusHours(2), java.time.LocalDateTime.now().minusHours(1), 5, Location.OUTDOOR));
    //     runs.add(new Run(2, "Evening Run", java.time.LocalDateTime.now().minusHours(5), java.time.LocalDateTime.now().minusHours(4), 3, Location.INDOOR)); 
    //     runs.add(new Run(3, "Afternoon Run", java.time.LocalDateTime.now().minusHours(8), java.time.LocalDateTime.now().minusHours(7), 4, Location.OUTDOOR));       
    // }

    private static final Logger logger = LoggerFactory.getLogger(JdbcClientRunRepository.class);
    private final JdbcClient jdbcClient;

    public JdbcClientRunRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    List<Run> findAll() {
        String sql = "SELECT * FROM Run";
        logger.info("Executing SQL: {}", sql);
        return jdbcClient.sql(sql)
                .query(Run.class)
                .list();
    }

    Optional<Run> findById(Integer id) {
        String sql = "SELECT * FROM Run WHERE id = ?";
        logger.info("Executing SQL: {} with id={}", sql, id);
        return jdbcClient.sql(sql)
                .param(id)
                .query(Run.class)
                .optional();
    } 
    
    public void create(Run run) {
        String sql = "INSERT INTO Run (title, started_on, ended_on, miles, location) VALUES (?, ?, ?, ?, ?)";
        logger.info("Executing SQL: {} with values: title={}, started_on={}, ended_on={}, miles={}, location={}", 
                    sql, run.title(), run.startedOn(), run.endedOn(), run.miles(), run.location());
        var updated = jdbcClient.sql(sql)
                .param(run.title())
                .param(run.startedOn())
                .param(run.endedOn())
                .param(run.miles())
                .param(run.location().name())
                .update();
        Assert.state(updated == 1, "Insert failed, no rows affected");
    }
    
    void update(Run run, Integer id) {
        String sql = "UPDATE Run SET title = ?, started_on = ?, ended_on = ?, miles = ?, location = ? WHERE id = ?";
        logger.info("Executing SQL: {} with values: title={}, started_on={}, ended_on={}, miles={}, location={}, id={}", 
                    sql, run.title(), run.startedOn(), run.endedOn(), run.miles(), run.location(), id);
        var updated = jdbcClient.sql(sql)
                .param(run.title())
                .param(run.startedOn())
                .param(run.endedOn())
                .param(run.miles())
                .param(run.location().name())
                .param(id)
                .update();
        Assert.state(updated == 1, "Update failed, no rows affected");
    }

    void delete(Integer id) {
        String sql = "DELETE FROM Run WHERE id = ?";
        logger.info("Executing SQL: {} with id={}", sql, id);
        var updated = jdbcClient.sql(sql)
                .param(id)
                .update();
        Assert.state(updated == 1, "Delete failed, no rows affected");
    }

    int count() {
        String sql = "SELECT COUNT(*) FROM Run";
        logger.info("Executing SQL: {}", sql);
        Integer count = jdbcClient.sql(sql)
                .query(Integer.class)
                .single();
        return count != null ? count : 0;
    }   

}
