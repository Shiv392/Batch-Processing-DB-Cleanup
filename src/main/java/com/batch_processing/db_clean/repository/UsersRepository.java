package com.batch_processing.db_clean.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.batch_processing.db_clean.classes.UserStatus;
import com.batch_processing.db_clean.entities.UsersEntity;

public interface UsersRepository extends JpaRepository<UsersEntity, Long> {
    
    @Query(
        value = """
        SELECT id FROM users
        WHERE status = :status
        AND id > :lastId
        ORDER BY id ASC
        LIMIT :batchSize
        """,
        nativeQuery = true
    )
    List<Long> findNextBatch(
        @Param("status") String status,
        @Param("lastId") Long lastId,
        @Param("batchSize") int batchSize
    );

}
