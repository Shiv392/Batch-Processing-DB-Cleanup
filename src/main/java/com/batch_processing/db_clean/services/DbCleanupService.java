package com.batch_processing.db_clean.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.batch_processing.db_clean.classes.BatchResult;

@Service 
public class DbCleanupService {
    private final UsersBatchWorkerService usersBatchWorkerService;
    private final Logger logger = LoggerFactory.getLogger(DbCleanupService.class);
    private static final int BATCH_SIZE = 1000;

    public DbCleanupService(UsersBatchWorkerService usersBatchWorkerService) {
        this.usersBatchWorkerService = usersBatchWorkerService;
    }

    public void deleteInactiveUser(){
        Long lastProcessedId = 0L;
        int totalDeletedCount = 0;
        int batchNumber = 1;

        logger.info("Starting the cleanup process for inactive users...");

        while(true){
            BatchResult batchResult = usersBatchWorkerService.processBatch(lastProcessedId, BATCH_SIZE);

            if(batchResult.deletedCount() == 0){
                logger.info("No more inactive users to delete. Cleanup process completed.............");
                break;
            }

            totalDeletedCount+= batchResult.deletedCount();
            lastProcessedId = batchResult.lastProcessedId();

            logger.info(
                "Batch {} completed. Deleted {} inactive users. Last processed user ID: {}",
                batchNumber,
                batchResult.deletedCount(),
                lastProcessedId
            );
            batchNumber++;
        }

        logger.info("Total inactive users deleted: {}", totalDeletedCount);
    }
}
