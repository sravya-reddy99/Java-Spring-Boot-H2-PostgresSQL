package com.firstproject.demo.run;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.client.RestClient;


@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
public class RunControllerIntTest {

    @LocalServerPort
    private int port;

    RestClient restClient;

    @BeforeEach
    void setUp() {
        restClient = RestClient.builder()
            .baseUrl("http://localhost:" + port + "/api/runs")
            .build();
    }

    @Test
    void getRuns() {
        var runs = restClient.get()
            .retrieve()
            .body(new ParameterizedTypeReference<List<Run>>() {});
        assert runs != null;
        assert runs.size() >= 0;
    }

}
