package com.example.expense_tracker_backend.service;

import com.example.expense_tracker_backend.dto.AiInsightResponse;
import com.example.expense_tracker_backend.dto.MonthlyReportResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiInsightService {

    private final ChatClient chatClient;
    private final ReportService reportService;

    public AiInsightService(
            ChatClient chatClient,
            ReportService reportService) {

        this.chatClient = chatClient;
        this.reportService = reportService;
    }

    public AiInsightResponse generateInsight(
            Integer year,
            Integer month) {

        MonthlyReportResponse report =
                reportService.getMonthlyReport(year, month);

        String prompt = """
                Analyze this user's monthly financial summary.

                Year: %d
                Month: %d
                Total Income: %s
                Total Expenses: %s
                Savings: %s
                Category Expenses: %s

                Provide:
                1. A spending summary
                2. The highest expense categories
                3. Three practical money-saving suggestions
                4. Budget improvement recommendations

                Use only the supplied data.
                Do not invent transactions or financial figures.
                Keep your response clear and concise.
                """.formatted(
                year,
                month,
                report.getTotalIncome(),
                report.getTotalExpense(),
                report.getSavings(),
                report.getCategoryExpenses());

        String insight = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return new AiInsightResponse(
                year,
                month,
                insight == null ? "No insight generated" : insight);
    }
}
