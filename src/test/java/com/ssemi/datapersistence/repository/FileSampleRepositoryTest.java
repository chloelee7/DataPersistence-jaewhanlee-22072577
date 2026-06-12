package com.ssemi.datapersistence.repository;

import com.ssemi.datapersistence.model.Sample;
import com.ssemi.datapersistence.persistence.JsonFileStore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileSampleRepositoryTest {
    @TempDir
    Path tempDir;

    @Test
    void savesAndFindsSampleById() {
        FileSampleRepository repository = repositoryAt(tempDir.resolve("samples.json"));
        Sample sample = new Sample("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5);

        repository.save(sample);

        assertEquals(List.of(sample), repository.findAll());
        assertEquals(Optional.of(sample), repository.findById("SAMPLE-001"));
    }

    @Test
    void updatesExistingSample() {
        FileSampleRepository repository = repositoryAt(tempDir.resolve("samples.json"));
        repository.save(new Sample("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5));

        Sample updated = new Sample("SAMPLE-001", "Logic Analyzer Pro", 45, 0.95, 8);
        repository.update(updated);

        assertEquals(Optional.of(updated), repository.findById("SAMPLE-001"));
    }

    @Test
    void deletesExistingSample() {
        FileSampleRepository repository = repositoryAt(tempDir.resolve("samples.json"));
        repository.save(new Sample("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5));

        boolean deleted = repository.deleteById("SAMPLE-001");

        assertTrue(deleted);
        assertTrue(repository.findAll().isEmpty());
        assertFalse(repository.deleteById("SAMPLE-001"));
    }

    @Test
    void reloadsSavedDataFromDisk() {
        Path file = tempDir.resolve("samples.json");
        FileSampleRepository firstRepository = repositoryAt(file);
        Sample sample = new Sample("SAMPLE-001", "Logic Analyzer", 30, 0.92, 5);
        firstRepository.save(sample);

        FileSampleRepository secondRepository = repositoryAt(file);

        assertEquals(List.of(sample), secondRepository.findAll());
    }

    @Test
    void missingFileLoadsAsEmptyRepository() {
        FileSampleRepository repository = repositoryAt(tempDir.resolve("missing.json"));

        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void emptyFileLoadsAsEmptyRepository() throws Exception {
        Path file = tempDir.resolve("samples.json");
        Files.writeString(file, "");
        FileSampleRepository repository = repositoryAt(file);

        assertTrue(repository.findAll().isEmpty());
    }

    private FileSampleRepository repositoryAt(Path file) {
        return new FileSampleRepository(new JsonFileStore<>(file, Sample[].class));
    }
}
