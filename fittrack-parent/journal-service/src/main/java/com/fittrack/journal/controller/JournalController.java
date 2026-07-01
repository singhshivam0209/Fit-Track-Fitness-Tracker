package com.fittrack.journal.controller;

// Note: Ensure your import matches your actual model name for the Diary/Journal
import com.fittrack.journal.model.Journal;
import com.fittrack.journal.repository.JournalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// 1. Base path update kiya taaki Postman ke URL "/journals" se match ho
@RequestMapping("/journals")
@RequiredArgsConstructor
public class JournalController {

    private final JournalRepository repository;

    // 2. "/create" endpoint banaya jisse URL ".../journals/create" hit ho sake
    @PostMapping("/create")
    public ResponseEntity<?> createJournalEntry(@RequestBody Journal journal) {
        Journal savedLog = repository.save(journal);
        return ResponseEntity.ok(savedLog);
    }

    // Purana Get method (Ise bhi generic Journal ke hisaab se update kar diya hai)
    @GetMapping("/{userId}")
    public ResponseEntity<List<Journal>> getUserJournalLogs(@PathVariable String userId) {
        // Agar aapke repository me findByUserIdOrderByDateDesc method nahi h, to use add krna hoga
        List<Journal> logs = repository.findByUserIdOrderByDateDesc(userId);
        if (logs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(logs);
    }
}