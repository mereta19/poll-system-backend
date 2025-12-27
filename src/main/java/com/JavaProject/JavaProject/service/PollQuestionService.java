package com.JavaProject.JavaProject.service;

import com.JavaProject.JavaProject.model.PollQuestion;

import java.util.List;

public interface PollQuestionService {
    public PollQuestion getPollQuestionById(Long id);

    public List<PollQuestion> getAllPollQuestions();

    public void createPollQuestion(PollQuestion pollQuestion);

    public void updatePollQuestion(PollQuestion pollQuestion);

    public void deletePollQuestion(Long id);
}

