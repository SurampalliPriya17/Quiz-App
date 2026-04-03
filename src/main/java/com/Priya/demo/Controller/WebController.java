package com.Priya.demo.Controller;

import java.util.List;

import com.Priya.demo.Entity.Response;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.Priya.demo.Entity.ResponseForm;

import com.Priya.demo.Entity.Quiz;
import com.Priya.demo.Entity.Wrapper;
import com.Priya.demo.Service.QuizService;

import org.springframework.ui.Model;

@Controller
public class WebController {

    @Autowired
    QuizService quizService;

    @GetMapping("/viewQuiz/{id}")
    public String viewQuiz(@PathVariable Integer id, Model model) {
        List<Wrapper> questions = quizService.getQuizQuestions(id).getBody();
        
        // 1. Create the form container
        ResponseForm responseForm = new ResponseForm();
        
        // 2. Pre-fill the list with empty Response objects so Thymeleaf has something to bind to
        List<Response> emptyResponses = new java.util.ArrayList<>();
        for(int i = 0; i < questions.size(); i++) {
            emptyResponses.add(new Response());
        }
        responseForm.setResponses(emptyResponses);
        
        model.addAttribute("responseForm", responseForm);
        model.addAttribute("questions", questions);
        model.addAttribute("quizId", id);
        
        return "quizPage";
    }

    @PostMapping("/submitQuiz")
    public String submitQuiz(@RequestParam Integer quizId, 
                             @ModelAttribute ResponseForm responseForm, 
                             Model model) {
        
        List<Response> responses = responseForm.getResponses();
        
        // Pass "Guest" or any default string to satisfy the username requirement
        Integer score = quizService.calculateResult(quizId, "Guest", responses).getBody();
        
        model.addAttribute("score", score);
        return "resultPage";
    }
}
