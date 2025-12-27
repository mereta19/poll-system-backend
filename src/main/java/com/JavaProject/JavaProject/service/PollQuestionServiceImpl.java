package com.JavaProject.JavaProject.service;

import com.JavaProject.JavaProject.model.PollQuestion;
import com.JavaProject.JavaProject.repository.PollQuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollQuestionServiceImpl implements PollQuestionService {

    @Autowired
    PollQuestionRepository pollQuestionRepository;

    @Override
    public PollQuestion getPollQuestionById(Long id) {
        return pollQuestionRepository.getPollQuestionById(id);
    }

    @Override
    public List<PollQuestion> getAllPollQuestions(){
        return pollQuestionRepository.getAllPollQuestions();
    }

    @Override
    public void createPollQuestion(PollQuestion pollQuestion) {
        pollQuestionRepository.createPollQuestion(pollQuestion);
    }

    @Override
    public void updatePollQuestion(PollQuestion pollQuestion) {
        pollQuestionRepository.updatePollQuestion(pollQuestion);
    }

    @Override
    public void deletePollQuestion(Long id) {
        pollQuestionRepository.deletePollQuestion(id);
    }
}

