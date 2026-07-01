package com.fittrack.journal.repository;

import com.fittrack.journal.model.Journal;
import org.springframework.data.jpa.repository.JpaRepository;
// (Agar MongoDB hai toh JpaRepository ki jagah MongoRepository use karna)
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JournalRepository extends JpaRepository<Journal, Long> { // Yahan NutritionJournal hata kar Journal likhna hai

    // Agar get request chalani hai, toh ye method zaroori hai
    // Note: Iske chalne ke liye aapke Journal model me 'userId' aur 'date' fields honi chahiye
    List<Journal> findByUserIdOrderByDateDesc(String userId);
}