package com.JavaProject.JavaProject.repository.mapper;

import com.JavaProject.JavaProject.model.PollQuestion;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PollQuestionMapper implements RowMapper<PollQuestion> {
    @Override
    public PollQuestion mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new PollQuestion(
                rs.getLong("id"),
                rs.getString("title"),
                rs.getString("first_answer"),
                rs.getString("second_answer"),
                rs.getString("third_answer"),
                rs.getString("fourth_answer")
        );
    }
}
