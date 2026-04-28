package com.restrausearch.restrausearch;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserModel, String> {
    // Basic CRUD operations are provided by JpaRepository
    // Add custom queries here if needed

}
