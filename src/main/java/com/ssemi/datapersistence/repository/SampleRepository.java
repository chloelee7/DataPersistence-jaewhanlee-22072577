package com.ssemi.datapersistence.repository;

import com.ssemi.datapersistence.model.Sample;

import java.util.List;
import java.util.Optional;

public interface SampleRepository {
    Sample save(Sample sample);

    List<Sample> findAll();

    Optional<Sample> findById(String id);

    Sample update(Sample sample);

    boolean deleteById(String id);
}
