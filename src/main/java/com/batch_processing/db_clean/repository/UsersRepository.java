package com.batch_processing.db_clean.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.batch_processing.db_clean.entities.UsersEntity;

public interface UsersRepository extends JpaRepository<UsersEntity, Long> {
    
}
