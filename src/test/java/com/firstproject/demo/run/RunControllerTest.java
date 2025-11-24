package com.firstproject.demo.run;

import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(RunController.class)
public class RunControllerTest {
    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockBean
    RunRepository runRepository;

    private final List<Run> runs = new ArrayList<>();

    @BeforeEach
    void setUp() {
        runs.add(new Run(1, "Test Run", java.time.LocalDateTime.now(), java.time.LocalDateTime.now().plusHours(1), 5, Location.OUTDOOR));
        runs.add(new Run(2, "Another Run", java.time.LocalDateTime.now(), java.time.LocalDateTime.now().plusHours(2), 10, Location.INDOOR));
    }
    
    @Test
    void testCreateRun() throws Exception {
        when(runRepository.count()).thenReturn((long) (runs.size() + 1));
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/runs")
            .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
            .content("{\"id\":3,\"title\":\"New Run\",\"startedOn\":\"2024-01-01T10:00:00\",\"endedOn\":\"2024-01-01T11:00:00\",\"miles\":7,\"location\":\"OUTDOOR\"}"))
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isCreated());
    }

    @Test
    void testDeleteRun() throws Exception {
        when(runRepository.count()).thenReturn((long) (runs.size() - 1));
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete("/api/runs/1"))
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isNoContent());
    }

    @Test
    void testFindAllByLocation() throws Exception {
        when(runRepository.findAllByLocation(Location.OUTDOOR)).thenReturn(
            runs.stream().filter(r -> r.location() == Location.OUTDOOR).toList()
        );
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/api/runs/location/OUTDOOR"))
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.length()").value(1));
    }

    @Test
    void testGetRunById() throws Exception   {
        when(runRepository.findById(1)).thenReturn(java.util.Optional.ofNullable(runs.get(0)));
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/api/runs/1"))
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.title").value("Test Run"));
    }

    @Test
    void testGetRuns() throws Exception {
        when(runRepository.findAll()).thenReturn(runs);
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get("/api/runs"))
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isOk())
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.length()").value(runs.size()));
    }

    @Test
    void testUpdateRun() throws Exception {
        when(runRepository.findById(1)).thenReturn(java.util.Optional.ofNullable(runs.get(0)));
        mockMvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put("/api/runs/1")
            .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
            .content("{\"id\":1,\"title\":\"Updated Test Run\",\"startedOn\":\"2024-01-01T10:00:00\",\"endedOn\":\"2024-01-01T11:00:00\",\"miles\":6,\"location\":\"OUTDOOR\"}"))
            .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.status().isNoContent());
    }
}
