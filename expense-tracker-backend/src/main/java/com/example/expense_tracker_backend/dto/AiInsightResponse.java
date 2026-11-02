package com.example.expense_tracker_backend.dto;


public class AiInsightResponse {

    private Integer year;
    private Integer month;
    private String insight;

    public AiInsightResponse() {
    }

    public AiInsightResponse(Integer year,
                             Integer month,
                             String insight) {
        this.year = year;
        this.month = month;
        this.insight = insight;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }

    public String getInsight() {
        return insight;
    }

    public void setInsight(String insight) {
        this.insight = insight;
    }
}
