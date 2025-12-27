package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type; // e.g., "Fire", "Accident"
    private String description; // e.g., "Huge fire near market"
    private String location; // e.g., "Sector 17"

    private int upvotes = 0;
    private boolean isVerified = false;
    private LocalDateTime timestamp = LocalDateTime.now();

    // Logic: If an incident gets 3 upvotes, it becomes "Verified"
    public void addUpvote() {
        this.upvotes++;
        if (this.upvotes >= 3) {
            this.isVerified = true;
        }
    }
}