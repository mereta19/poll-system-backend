package com.JavaProject.JavaProject.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PollQuestion {

    private Long id;
    private String title;

    @JsonProperty("first_answer")
    private String firstAnswer;

    @JsonProperty("second_answer")
    private String secondAnswer;

    @JsonProperty("third_answer")
    private String thirdAnswer;

    @JsonProperty("fourth_answer")
    private String fourthAnswer;

    public PollQuestion() {
    }

    public PollQuestion(Long id, String title, String firstAnswer, String secondAnswer, String thirdAnswer, String fourthAnswer) {
        this.id = id;
        this.title = title;
        this.firstAnswer = firstAnswer;
        this.secondAnswer = secondAnswer;
        this.thirdAnswer = thirdAnswer;
        this.fourthAnswer= fourthAnswer;
    }

    public Long getId() {
            return this.id;
        }

    public String getTitle() {
            return this.title;
        }

    public String getFirstAnswer() {
            return this.firstAnswer;
        }

    public String getSecondAnswer() {
            return this.secondAnswer;
        }

    public String getThirdAnswer() {
            return this.thirdAnswer;
        }

    public String getFourthAnswer() {
            return this.fourthAnswer;
        }

    public void setId(Long id) {
            this.id = id;
        }

    public void setTitle(String title) {
            this.title = title;
        }

    public void setFirstAnswer(String firstAnswer) {
            this.firstAnswer = firstAnswer;
        }

    public void setSecondAnswer(String secondAnswer) {
            this.secondAnswer = secondAnswer;
        }

    public void setThirdAnswer(String thirdAnswer) {
            this.thirdAnswer = thirdAnswer;
        }

    public void setFourthAnswer(String fourthAnswer) {
            this.fourthAnswer = fourthAnswer;
        }
}
