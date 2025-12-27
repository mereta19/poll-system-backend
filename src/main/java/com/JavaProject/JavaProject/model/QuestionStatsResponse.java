package com.JavaProject.JavaProject.model;

import java.util.Map;

public class QuestionStatsResponse {

    private Long questionId;
    private String title;
    private Map<SelectedOption, Long> stats;

    public QuestionStatsResponse(Long questionId, String title, Map<SelectedOption, Long> stats) {
        this.questionId = questionId;
        this.title = title;
        this.stats = stats;
    }

    public Long getQuestionId() {
        return this.questionId;
    }

    public String getTitle() {
        return this.title;
    }

    public Map<SelectedOption, Long> getStats() {
        return this.stats;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setStats(Map<SelectedOption, Long> stats) {
        this.stats = stats;
    }
}
