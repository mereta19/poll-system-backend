package com.JavaProject.JavaProject.service;

import com.JavaProject.JavaProject.model.*;
import java.util.List;
import java.util.Map;

public interface UserAnswerService {
    public UserAnswer getUserAnswerById(Long id);
    public List<UserAnswerResponse> getAllUserAnswersByUserId(Long userId);
    public Map<SelectedOption,Long> getQuestionStats(Long questionId);
    public Long getTotalAnswersByQuestionId(Long questionId);
    public Long getTotalQuestionAnswersByUserId(Long userId);
    public List<QuestionStatsResponse> getAllQuestionsStats();
    public void createUserAnswer(UserAnswer userAnswer) throws Exception;
    public void updateUserAnswer(UserAnswer userAnswer) throws Exception;
    public void deleteAllUserAnswersByUserId(Long id);
}
