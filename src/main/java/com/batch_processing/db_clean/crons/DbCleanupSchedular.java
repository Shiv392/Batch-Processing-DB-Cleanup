package com.batch_processing.db_clean.crons;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.batch_processing.db_clean.services.DbCleanupService;

@Component 
public class DbCleanupSchedular {
    private final DbCleanupService dbCleanupService;

    public DbCleanupSchedular(DbCleanupService dbCleanupService) {
        this.dbCleanupService = dbCleanupService;
    }


    @Scheduled(cron = "0 * * * * *", zone = "Asia/Kolkata")
    public void runDbCleanup(){
        // this.dbCleanupService.deleteInactiveUser();
    }
}
