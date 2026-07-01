package com.fittrack.activity.controller;

import com.fittrack.activity.model.Activity;
import com.fittrack.activity.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityRepository repository;

    //  YE NAYA METHOD ADD KIYA HAI POSTMAN KI REQUEST KE LIYE
    @PostMapping("/add")
    public ResponseEntity<?> addActivity(@RequestBody Activity activity) {
        // Data aayega aur seedha database me save ho jayega
        Activity savedActivity = repository.save(activity);
        return ResponseEntity.ok("Activity log added successfully!");
    }
    //  YAHAN TAK NAYA HAI

    @GetMapping
    public ResponseEntity<Page<Activity>> getActivities(
            @RequestParam String userId,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "date") String sortBy) {

        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, sortBy));

        Page<Activity> activities;
        if (category != null) {
            activities = repository.findByUserIdAndCategory(userId, category, pageRequest);
        } else {
            //  PRO-TIP: repository.findAll() sabhi users ka data le aayega!
            // Agar aapko sirf ek specific user ka chahiye, toh aapko apne Repository interface mein
            // findByUserId(String userId, Pageable pageable) method banana chahiye aur usko yahan call karna chahiye.
            activities = repository.findAll(pageRequest);
        }

        return ResponseEntity.ok(activities);
    }
}