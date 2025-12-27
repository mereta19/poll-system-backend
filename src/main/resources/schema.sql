DROP TABLE IF EXISTS user_entity;
DROP TABLE IF EXISTS poll_question;
DROP TABLE IF EXISTS user_answer;

CREATE TABLE user_entity(
    id INT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(100) NOT NULL DEFAULT '',
    last_name VARCHAR(100) NOT NULL DEFAULT '',
    email VARCHAR(100) NOT NULL DEFAULT '',
    age INT NOT NULL DEFAULT 0,
    address VARCHAR(100) NOT NULL DEFAULT '',
    date_of_joined DATE NOT NULL DEFAULT CURRENT_DATE
);

CREATE TABLE poll_question(
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL DEFAULT '',
    first_answer VARCHAR(100) NOT NULL DEFAULT '',
    second_answer VARCHAR(100) NOT NULL DEFAULT '',
    third_answer VARCHAR(100) NOT NULL DEFAULT '',
    fourth_answer VARCHAR(100) NOT NULL DEFAULT ''
);

CREATE TABLE user_answer(
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    question_id INT NOT NULL,
    selected_option VARCHAR(1) NOT NULL DEFAULT '',
    FOREIGN KEY (user_id) REFERENCES user_entity(id),
    FOREIGN KEY (question_id) REFERENCES poll_question(id)
);

