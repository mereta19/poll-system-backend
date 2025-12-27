package com.JavaProject.JavaProject.service;

import com.JavaProject.JavaProject.model.*;
import com.JavaProject.JavaProject.repository.UserAnswerRepository;
import com.JavaProject.JavaProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserAnswerServiceImpl implements UserAnswerService{

    @Autowired
    UserAnswerRepository userAnswerRepository;

    @Autowired
    UserRepository userRepository;

    @Autowired
    PollQuestionService pollQuestionService;

    @Override
    public UserAnswer getUserAnswerById(Long id) {
        return userAnswerRepository.getUserAnswerById(id);
    }

    @Override
    public List<UserAnswerResponse> getAllUserAnswersByUserId(Long userId){
        List<UserAnswer> answers=userAnswerRepository.getAllUserAnswersByUserId(userId);

        List<UserAnswerResponse> responseList = new ArrayList<>();

        for (UserAnswer answer : answers){
            responseList.add(answer.toUserAnswerResponse());
        }
        return responseList;
    }

    @Override
    public Map<SelectedOption, Long> getQuestionStats(Long questionId) {
        Map<SelectedOption, Long> result = new HashMap<>();

        result.put(SelectedOption.A, userAnswerRepository.countByQuestionIdAndOption(questionId,SelectedOption.A));
        result.put(SelectedOption.B, userAnswerRepository.countByQuestionIdAndOption(questionId,SelectedOption.B));
        result.put(SelectedOption.C, userAnswerRepository.countByQuestionIdAndOption(questionId,SelectedOption.C));
        result.put(SelectedOption.D, userAnswerRepository.countByQuestionIdAndOption(questionId,SelectedOption.D));

        return result;
    }

    @Override
    public Long getTotalAnswersByQuestionId(Long questionId) {
        return userAnswerRepository.getTotalAnswersByQuestionId(questionId);
    }

    @Override
    public Long getTotalQuestionAnswersByUserId(Long userId) {
        return userAnswerRepository.getTotalQuestionAnswersByUserId(userId);
    }

    public List<QuestionStatsResponse> getAllQuestionsStats(){
        List<QuestionStatsResponse> responseList = new ArrayList<>();
        List<PollQuestion> questions = pollQuestionService.getAllPollQuestions();

        for (PollQuestion question : questions){
            Map<SelectedOption, Long> result = getQuestionStats(question.getId());
            QuestionStatsResponse questionStatsResponse = new QuestionStatsResponse(
                    question.getId(),
                    question.getTitle(),
                    result
            );

            responseList.add(questionStatsResponse);
        }

        return responseList;
    }

    public void createUserAnswer(UserAnswer userAnswer) throws Exception {
        if(userAnswer.getUserId()!=null){
            if(userRepository.getUserById(userAnswer.getUserId())!=null){
                if (userAnswer.getQuestionId() != null) {
                    if(pollQuestionService.getPollQuestionById(userAnswer.getQuestionId()) != null){
                        userAnswerRepository.createUserAnswer(userAnswer);
                    }else {
                        throw new Exception("Cant create answer with non existing question id ");
                    }
                }else {
                    throw new Exception("Cant create answer with non existing question ");
                }
            }else {
                throw new Exception("Cant create answer with non existing user id ");
            }
        }else {
            throw new Exception("Cant create answer with non existing user ");
        }
    }

    @Override
    public void updateUserAnswer(UserAnswer userAnswer) throws Exception {
        if(userAnswer.getUserId()!=null){
            if(userRepository.getUserById(userAnswer.getUserId())!=null){
                if (userAnswer.getQuestionId() != null) {
                    if(pollQuestionService.getPollQuestionById(userAnswer.getQuestionId()) != null){
                        userAnswerRepository.updateUserAnswer(userAnswer);
                    }else {
                        throw new Exception("Cant update answer with non existing question id ");
                    }
                }else {
                    throw new Exception("Cant update answer with non existing question ");
                }
            }else {
                throw new Exception("Cant update answer with non existing user id ");
            }
        }else {
            throw new Exception("Cant update answer with non existing user ");
        }
    }

    @Override
    public void deleteAllUserAnswersByUserId(Long id) {
        userAnswerRepository.deleteAllUserAnswersByUserId(id);
    }
}
