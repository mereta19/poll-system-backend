package com.JavaProject.JavaProject.repository;

import com.JavaProject.JavaProject.model.SelectedOption;
import com.JavaProject.JavaProject.model.UserAnswer;

import java.util.List;

public interface UserAnswerRepository {
    public UserAnswer getUserAnswerById(Long id);
    public List<UserAnswer> getAllUserAnswersByUserId(Long userId);
    Long countByQuestionIdAndOption(Long questionId, SelectedOption option);
    public Long getTotalAnswersByQuestionId(Long questionId);
    public Long getTotalQuestionAnswersByUserId(Long userId);
    public void createUserAnswer(UserAnswer userAnswer);
    public void updateUserAnswer(UserAnswer userAnswer);
    public void deleteAllUserAnswersByUserId(Long id);
}

