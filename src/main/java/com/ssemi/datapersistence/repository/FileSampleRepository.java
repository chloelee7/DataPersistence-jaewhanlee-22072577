package com.ssemi.datapersistence.repository;

import com.ssemi.datapersistence.model.Sample;
import com.ssemi.datapersistence.persistence.JsonFileStore;

import java.util.List;
import java.util.Optional;

public class FileSampleRepository implements SampleRepository {
    private final JsonFileStore<Sample> store;

    public FileSampleRepository(JsonFileStore<Sample> store) {
        this.store = store;
    }

    @Override
    public Sample save(Sample sample) {
        List<Sample> samples = store.load();
        if (samples.stream().anyMatch(existing -> existing.id().equals(sample.id()))) {
            throw new IllegalArgumentException("Sample already exists: " + sample.id());
        }
        samples.add(sample);
        store.saveAll(samples);
        return sample;
    }

    @Override
    public List<Sample> findAll() {
        return List.copyOf(store.load());
    }

    @Override
    public Optional<Sample> findById(String id) {
        return store.load().stream()
                .filter(sample -> sample.id().equals(id))
                .findFirst();
    }

    @Override
    public Sample update(Sample sample) {
        List<Sample> samples = store.load();
        for (int index = 0; index < samples.size(); index++) {
            if (samples.get(index).id().equals(sample.id())) {
                samples.set(index, sample);
                store.saveAll(samples);
                return sample;
            }
        }
        throw new IllegalArgumentException("Sample not found: " + sample.id());
    }

    @Override
    public boolean deleteById(String id) {
        List<Sample> samples = store.load();
        boolean removed = samples.removeIf(sample -> sample.id().equals(id));
        if (removed) {
            store.saveAll(samples);
        }
        return removed;
    }
}
