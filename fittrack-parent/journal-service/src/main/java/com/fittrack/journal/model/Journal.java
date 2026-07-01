package com.fittrack.journal.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor  // 1. Ye zaroori hai Hibernate ke liye
@AllArgsConstructor // 2. Ye safety ke liye add kiya hai
@Entity
@Table(name = "journals") // 3. Table ka naam explicit rakha hai safety ke liye
public class Journal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String userId; // 4. ADDED: Repository method findByUserId ke liye zaroori hai
    private String mood;
    private String sleepQuality;

    @Column(length = 1000) // 5. Diary entry badi ho sakti hai isliye length badha di
    private String diaryEntry;

    private LocalDateTime date = LocalDateTime.now(); // 6. ADDED: OrderByDateDesc ke liye zaroori hai

}