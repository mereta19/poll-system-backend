package com.JavaProject.JavaProject.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserAnswerResponse {

    @JsonProperty("question_id")
    private Long questionId;

    @JsonProperty("selected_option")
    private SelectedOption selectedOption;

    public UserAnswerResponse(Long questionId, SelectedOption selectedOption) {
        this.questionId = questionId;
        this.selectedOption = selectedOption;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public SelectedOption getSelectedOption() {
        return selectedOption;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public void setSelectedOption(SelectedOption selectedOption) {
        this.selectedOption = selectedOption;
    }
}

