package com.JavaProject.JavaProject.controller;

import com.JavaProject.JavaProject.model.*;
import com.JavaProject.JavaProject.service.UserAnswerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/userAnswer")
public class UserAnswerController {
    @Autowired
    UserAnswerService userAnswerService;

    @GetMapping("/getUserAnswer/{id}")
    public UserAnswer getUserAnswerById(@PathVariable Long id){
        return userAnswerService.getUserAnswerById(id);
    }

    @GetMapping("/getAnswersByUser/{userId}")
    public List<UserAnswerResponse> getAllUserAnswersByUserId(@PathVariable Long userId) {
        return userAnswerService.getAllUserAnswersByUserId(userId);
    }

    @GetMapping("/getQuestionStats/{questionId}")
    public Map<SelectedOption,Long> getQuestionStats(@PathVariable Long questionId){
        return userAnswerService.getQuestionStats(questionId);
    }

    @GetMapping("/getTotalAnswersByQuestionId/{questionId}")
    public Long getTotalAnswersByQuestionId(@PathVariable Long questionId){
        return userAnswerService.getTotalAnswersByQuestionId(questionId);
    }

    @GetMapping("/getTotalQuestionAnswersByUserId/{userId}")
    public Long getTotalQuestionAnswersByUserId(@PathVariable Long userId){
        return userAnswerService.getTotalQuestionAnswersByUserId(userId);
    }

    @GetMapping("/getAllQuestionsStats")
    public List<QuestionStatsResponse> getAllQuestionsStats(){
        return userAnswerService.getAllQuestionsStats();
    }

    @PostMapping("/create")
    public void createUserAnswer(@RequestBody UserAnswer userAnswer) throws Exception {
        userAnswerService.createUserAnswer(userAnswer);
    }

    @PutMapping("/update")
    public void updateUserAnswer(@RequestBody UserAnswer userAnswer) throws Exception{
        userAnswerService.updateUserAnswer(userAnswer);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteAllUserAnswersByUserId(@PathVariable Long id){
        userAnswerService.deleteAllUserAnswersByUserId(id);
    }

}
