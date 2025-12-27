package com.JavaProject.JavaProject.model;

public class UserAnswerRequest {
    private UserAnswer userAnswer;

    public UserAnswerRequest(UserAnswer userAnswer) {
        this.userAnswer = userAnswer;
    }

    public UserAnswer getUserAnswer() {
        return userAnswer;
    }

    public void setUserAnswer(UserAnswer userAnswer) {
        this.userAnswer = userAnswer;
    }


    public UserAnswer toUserAnswer() {
        return new UserAnswer(
             this.userAnswer.getId(),
             this.userAnswer.getUserId(),
             this.userAnswer.getQuestionId(),
             this.userAnswer.getSelectedOption()
        );
    }
}
