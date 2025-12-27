package com.JavaProject.JavaProject.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserAnswer {
    private Long id;

    @JsonProperty("user_id")
    private Long userId;

    @JsonProperty("question_id")
    private Long questionId;

    @JsonProperty("selected_option")
    private SelectedOption selectedOption;

    public UserAnswer() {
    }

    public UserAnswer(Long id, Long userId, Long questionId, SelectedOption selectedOption) {
        this.id = id;
        this.userId = userId;
        this.questionId = questionId;
        this.selectedOption = selectedOption;
    }

    public Long getId() {
        return this.id;
    }

    public Long getUserId() {
        return this.userId;
    }

    public Long getQuestionId() {
        return this.questionId;
    }

    public SelectedOption getSelectedOption() {
        return this.selectedOption;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public void setSelectedOption(SelectedOption selectedOption) {
        this.selectedOption = selectedOption;
    }

    public UserAnswerResponse toUserAnswerResponse() {
        return new UserAnswerResponse(
                this.getQuestionId(),
                this.getSelectedOption()
        );
    }
}
