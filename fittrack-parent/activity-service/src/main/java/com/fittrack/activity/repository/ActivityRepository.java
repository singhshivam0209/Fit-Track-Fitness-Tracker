package com.fittrack.activity.repository;

import com.fittrack.activity.model.Activity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityRepository extends JpaRepository<Activity, Long> {

    // Built-in pagination and filtering by User ID and Category
    Page<Activity> findByUserIdAndCategory(String userId, String category, Pageable pageable);

    // Search by keyword in type or category
    Page<Activity> findByUserIdAndTypeContainingIgnoreCase(String userId, String type, Pageable pageable);
}