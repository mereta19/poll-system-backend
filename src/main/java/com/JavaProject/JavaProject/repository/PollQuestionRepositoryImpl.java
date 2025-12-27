package com.JavaProject.JavaProject.repository;

import com.JavaProject.JavaProject.model.PollQuestion;
import com.JavaProject.JavaProject.repository.mapper.PollQuestionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

    @Repository
    public class PollQuestionRepositoryImpl implements PollQuestionRepository {

        private static final String QUESTION_TABLE_NAME="poll_question";

        @Autowired
        JdbcTemplate jdbcTemplate;

        @Override
        public PollQuestion getPollQuestionById(Long id) {
            String sql = "SELECT * FROM " + QUESTION_TABLE_NAME +  " WHERE id = ?";
            try {
                return jdbcTemplate.queryForObject(sql, new PollQuestionMapper(), id);
            } catch (EmptyResultDataAccessException e) {
                System.out.println("#Warning: EmptyResultDataAccessException");
                return null;
            }
        }

        public List<PollQuestion> getAllPollQuestions() {
            String sql = "SELECT * FROM " + QUESTION_TABLE_NAME ;
            try {
                return jdbcTemplate.query(sql, new PollQuestionMapper());
            } catch (EmptyResultDataAccessException e) {
                System.out.println("#Warning: EmptyResultDataAccessException");
                return null;
            }
        }

        @Override
        public void createPollQuestion(PollQuestion pollQuestion) {
            String sql = " INSERT INTO " + QUESTION_TABLE_NAME +
                    " (title,first_answer,second_answer,third_answer,fourth_answer)  VALUES (?,?,?,?,?)";

            jdbcTemplate.update(
                    sql,
                    pollQuestion.getTitle(),
                    pollQuestion.getFirstAnswer(),
                    pollQuestion.getSecondAnswer(),
                    pollQuestion.getThirdAnswer(),
                    pollQuestion.getFourthAnswer()
            );
        }

        @Override
        public void updatePollQuestion(PollQuestion pollQuestion) {
            String sql = "UPDATE " + QUESTION_TABLE_NAME +
                    " SET title = ? , first_answer = ? , second_answer = ? , third_answer = ?, fourth_answer = ?" +
                    " WHERE id = ?";

            jdbcTemplate.update(
                    sql,
                    pollQuestion.getTitle(),
                    pollQuestion.getFirstAnswer(),
                    pollQuestion.getSecondAnswer(),
                    pollQuestion.getThirdAnswer(),
                    pollQuestion.getFourthAnswer(),
                    pollQuestion.getId()
            );
        }

        @Override
        public void deletePollQuestion(Long id) {
            String sql = "DELETE FROM " + QUESTION_TABLE_NAME + " WHERE id = ?";

            jdbcTemplate.update(
                    sql,
                    id
            );
        }
    }
