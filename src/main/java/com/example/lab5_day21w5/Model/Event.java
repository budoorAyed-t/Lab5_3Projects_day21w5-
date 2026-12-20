package com.example.lab5_day21w5.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {
    private String ID;
    private String description;
    private int capacity;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

}
