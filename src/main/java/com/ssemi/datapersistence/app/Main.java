package com.ssemi.datapersistence.app;

import com.ssemi.datapersistence.model.Sample;
import com.ssemi.datapersistence.persistence.JsonFileStore;
import com.ssemi.datapersistence.repository.FileSampleRepository;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path file = Path.of("data", "samples.json");
        FileSampleRepository repository = new FileSampleRepository(new JsonFileStore<>(file, Sample[].class));

        if (repository.findById("SAMPLE-DEMO").isEmpty()) {
            repository.save(new Sample("SAMPLE-DEMO", "Demo Sample", 30, 0.9, 10));
        }

        System.out.println("Stored samples:");
        repository.findAll().forEach(sample -> System.out.printf(
                "- %s %s stock=%d%n",
                sample.id(),
                sample.name(),
                sample.stockQuantity()
        ));
    }
}
