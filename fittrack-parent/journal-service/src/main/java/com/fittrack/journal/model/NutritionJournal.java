package com.fittrack.journal.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;
import java.util.List;

@Data
@Document(collection = "nutrition_logs")
public class NutritionJournal {

    @Id
    private String id;
    private String userId;
    private String mealType;
    private List<FoodItem> foodItems;
    private String notes;
    private LocalDate date;

    @Data
    public static class FoodItem {
        private String name;
        private int calories;
    }
}