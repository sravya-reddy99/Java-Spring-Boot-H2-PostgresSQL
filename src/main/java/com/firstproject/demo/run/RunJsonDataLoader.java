package com.firstproject.demo.run;

import java.io.InputStream;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
public class RunJsonDataLoader implements CommandLineRunner {

    private final JdbcClientRunRepository runRepository;
    private final ObjectMapper objectMapper;

    public RunJsonDataLoader(JdbcClientRunRepository runRepository, ObjectMapper objectMapper) {
        this.runRepository = runRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        // Logic to load JSON data and save to repository
        // Example: read JSON file, parse it into Run objects, and save each using runRepository.create(run)
        if(runRepository.count() == 0) {
            // Load data only if repository is empty
            System.out.println("Loading initial JSON data into RunRepository...");
            // Add JSON loading logic here
            try (InputStream inputStream = getClass().getResourceAsStream("/data/runs.json")) {
                if (inputStream != null) {
                    JsonNode rootNode = objectMapper.readTree(inputStream);
                    JsonNode runsNode = rootNode.get("runs");
                    for (JsonNode node : runsNode) {
                        Run run = objectMapper.treeToValue(node, Run.class);
                        runRepository.create(run);
                    }
                    System.out.println("Data loading completed.");
                } else {
                    System.out.println("No JSON data file found to load.");
                }
            }
        }
    }  
}
