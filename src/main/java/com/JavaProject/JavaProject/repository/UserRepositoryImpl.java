package com.JavaProject.JavaProject.repository;

import com.JavaProject.JavaProject.model.User;
import com.JavaProject.JavaProject.repository.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private static final String USER_TABLE_NAME="user_entity";

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public User getUserById(Long id) {
        String sql = "SELECT * FROM " + USER_TABLE_NAME +  " WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new UserMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            System.out.println("#Warning: EmptyResultDataAccessException");
            return null;
        }
    }

    @Override
    public List<User> getAllUsers() {
        String sql = "SELECT * FROM " + USER_TABLE_NAME ;
        try {
            return jdbcTemplate.query(sql, new UserMapper());
        } catch (EmptyResultDataAccessException e) {
            System.out.println("#Warning: EmptyResultDataAccessException");
            return null;
        }
    }


    @Override
    public void createUser(User user) {
        String sql = "INSERT INTO " + USER_TABLE_NAME +
                "(first_name,last_name,email,age,address,date_of_joined) VALUES (?,?,?,?,?,?)";

        user.setDateOfJoined(LocalDate.now());

        jdbcTemplate.update(
                sql,
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAge(),
                user.getAddress(),
                user.getDateOfJoined()
        );

    }

    @Override
    public void updateUser(User user) {
        String sql = "UPDATE " + USER_TABLE_NAME +
                " SET first_name = ? , last_name = ? , email = ? , age = ?, address = ?" +
                " WHERE id = ?";

        jdbcTemplate.update(
                sql,
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAge(),
                user.getAddress(),
                user.getId()
        );
    }

    @Override
    public void deleteUser(Long id) {
        String sql = "DELETE FROM " + USER_TABLE_NAME + " WHERE id = ?";

        jdbcTemplate.update(
                sql,
                id
        );
    }
}

