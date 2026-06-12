package com.ssemi.datapersistence.model;

public record Sample(
        String id,
        String name,
        int averageProductionTimeMinutes,
        double yieldRate,
        int stockQuantity
) {
}
