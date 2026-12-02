package com.batch_processing.db_clean.classes;

public record BatchResult (
    Long lastProcessedId,
    int deletedCount
) {
}
