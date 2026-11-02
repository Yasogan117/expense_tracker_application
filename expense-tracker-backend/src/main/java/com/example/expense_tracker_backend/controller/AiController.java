package com.example.expense_tracker_backend.controller;

import com.example.expense_tracker_backend.dto.AiInsightResponse;
import com.example.expense_tracker_backend.service.AiInsightService;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiInsightService aiInsightService;

    public AiController(AiInsightService aiInsightService) {
        this.aiInsightService = aiInsightService;
    }

    @GetMapping("/insights")
    public AiInsightResponse getInsights(
            @RequestParam @Min(2000) @Max(2100) Integer year,
            @RequestParam @Min(1) @Max(12) Integer month) {

        return aiInsightService.generateInsight(year, month);
    }
}

