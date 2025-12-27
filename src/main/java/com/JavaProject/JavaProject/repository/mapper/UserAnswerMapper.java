package com.JavaProject.JavaProject.repository.mapper;

import com.JavaProject.JavaProject.model.SelectedOption;
import com.JavaProject.JavaProject.model.UserAnswer;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UserAnswerMapper implements RowMapper<UserAnswer> {
    @Override
    public UserAnswer mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new UserAnswer(
                rs.getLong("id"),
                rs.getLong("user_id"),
                rs.getLong("question_id"),
                SelectedOption.valueOf(rs.getString("selected_option"))
        );
    }
}
