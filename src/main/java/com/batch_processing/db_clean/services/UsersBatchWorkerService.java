package com.batch_processing.db_clean.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.batch_processing.db_clean.classes.BatchResult;
import com.batch_processing.db_clean.classes.UserStatus;
import com.batch_processing.db_clean.repository.UsersRepository;

@Service 
public class UsersBatchWorkerService {
    private final UsersRepository usersRepository;

    public UsersBatchWorkerService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public BatchResult processBatch(Long lastId, int batchSize){

        //1. get batch for the users 
        List<Long>userIds = usersRepository.findNextBatch(
            UserStatus.INACTIVE.name(), 
            lastId, 
            batchSize);
        
        //2. if batch size is 0 then return 
        if(userIds.isEmpty()){
            return new BatchResult(0L, 0);
        }

        //3. delete the users 
        this.usersRepository.deleteAllByIdInBatch(userIds);

        Long nextCursor = userIds.get(userIds.size() - 1);
        return new BatchResult(nextCursor, userIds.size());
    }
}
