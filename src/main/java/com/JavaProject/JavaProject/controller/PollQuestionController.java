package com.JavaProject.JavaProject.controller;

import com.JavaProject.JavaProject.model.PollQuestion;
import com.JavaProject.JavaProject.service.PollQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class PollQuestionController {

    @Autowired
    PollQuestionService pollQuestionService;

    @GetMapping("/get/{id}")
    public PollQuestion getPollQuestionById(@PathVariable Long id) {
        return pollQuestionService.getPollQuestionById(id);
    }

    @GetMapping("/getAll")
    public List<PollQuestion> getAllPollQuestions() {
        return pollQuestionService.getAllPollQuestions();
    }

    @PostMapping("/create")
    public void createPollQuestion(@RequestBody PollQuestion pollQuestion) {
        pollQuestionService.createPollQuestion(pollQuestion);
    }

    @PutMapping("/update")
    public void updatePollQuestion(@RequestBody PollQuestion pollQuestion) {
        pollQuestionService.updatePollQuestion(pollQuestion);
    }

    @DeleteMapping("/delete/{id}")
    public void deletePollQuestion(@PathVariable Long id) {
        pollQuestionService.deletePollQuestion(id);
    }

}
