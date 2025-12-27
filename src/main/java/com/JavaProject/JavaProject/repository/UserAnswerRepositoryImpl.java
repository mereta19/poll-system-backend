package com.JavaProject.JavaProject.repository;

import com.JavaProject.JavaProject.model.SelectedOption;
import com.JavaProject.JavaProject.model.UserAnswer;
import com.JavaProject.JavaProject.repository.mapper.UserAnswerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserAnswerRepositoryImpl implements UserAnswerRepository{

    private static final String USER_ANSWER_NAME="user_answer";

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public UserAnswer getUserAnswerById(Long id) {
        String sql = "SELECT * FROM " + USER_ANSWER_NAME +  " WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new UserAnswerMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("#Warning: EmptyResultDataAccessException");
            return null;
        }
    }

    @Override
    public List<UserAnswer> getAllUserAnswersByUserId(Long userId){
        String sql = "SELECT * FROM " + USER_ANSWER_NAME +" WHERE user_id =?";
        try {
            return jdbcTemplate.query(sql, new UserAnswerMapper(),userId);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("#Warning: EmptyResultDataAccessException");
            return null;
        }
    }

    @Override
    public Long countByQuestionIdAndOption(Long questionId, SelectedOption selectedOption) {
        String sql = "SELECT COUNT(*) FROM " + USER_ANSWER_NAME +" WHERE question_id = ? AND selected_option = ?";
        try {
            return jdbcTemplate.queryForObject(sql, Long.class, questionId, selectedOption.name());
        } catch (EmptyResultDataAccessException e) {
            System.out.println("#Warning: EmptyResultDataAccessException");
            return null;
        }
    }

    @Override
    public Long getTotalAnswersByQuestionId(Long questionId) {
        String sql="SELECT COUNT(*) AS totalAnswers " +
                "FROM " +USER_ANSWER_NAME +
                " WHERE question_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, Long.class, questionId);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("#Warning: EmptyResultDataAccessException");
            return null;
        }
    }

    @Override
    public Long getTotalQuestionAnswersByUserId(Long userId) {
        String sql="SELECT COUNT(question_id) AS QuestionAnswers " +
                "FROM " +USER_ANSWER_NAME +
                " WHERE user_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, Long.class, userId);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("#Warning: EmptyResultDataAccessException");
            return null;
        }
    }

    @Override
    public void createUserAnswer(UserAnswer userAnswer) {
        String sql = "INSERT INTO "+ USER_ANSWER_NAME +
               " (user_id,question_id,selected_option)  VALUES (?,?,?)";

        jdbcTemplate.update(
                sql,
                userAnswer.getUserId(),
                userAnswer.getQuestionId(),
                userAnswer.getSelectedOption().name()
        );
    }

    @Override
    public void updateUserAnswer(UserAnswer userAnswer) {
        String sql = "UPDATE "+ USER_ANSWER_NAME +
                " SET user_id = ? ,question_id = ? ,selected_option = ? " +
                "WHERE id = ? ";

        jdbcTemplate.update(
                sql,
                userAnswer.getUserId(),
                userAnswer.getQuestionId(),
                userAnswer.getSelectedOption().name(),
                userAnswer.getId()
        );
    }

    @Override
    public void deleteAllUserAnswersByUserId(Long id) {
        String sql = "DELETE FROM "+ USER_ANSWER_NAME + " WHERE user_id = ? ";

        jdbcTemplate.update(
                sql,
                id
        );
    }



}

