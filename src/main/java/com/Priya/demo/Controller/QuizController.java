package com.Priya.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Priya.demo.Entity.LeaderBoard;
import com.Priya.demo.Entity.Quiz;
import com.Priya.demo.Entity.Response;
import com.Priya.demo.Entity.Wrapper;
import com.Priya.demo.Service.LeaderBoardService;
import com.Priya.demo.Service.QuizService;
import com.Priya.demo.Service.UserService;

@RestController
@RequestMapping("Smartquiz")
public class QuizController {
	@Autowired
	QuizService quizService;
	
	@Autowired
	UserService userService;
	
	
	@Autowired
	LeaderBoardService leaderBoardService;
	
	@PostMapping("create")
	public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam Integer numQ,@RequestParam String title){
		return quizService.createQuiz(category,numQ,title);
	}
	
	
	@GetMapping("/get/{id}")
	public ResponseEntity<List<Wrapper>> getQuizQuestions(@PathVariable Integer id){
	    return quizService.getQuizQuestions(id);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Quiz>> getAllQuizzes() {
	    return quizService.getAllQuizzes();
	}

	@PostMapping("/submit/{id}/{username}")
	public ResponseEntity<Integer> submitQuiz(
	        @PathVariable Integer id,
	        @PathVariable String username,
	        @RequestBody List<Response> responses){

	    return quizService.calculateResult(id, username, responses);
	}
	
	@GetMapping("/leaderboard/{quizId}")
	public ResponseEntity<List<LeaderBoard>> getLeaderboard(@PathVariable Integer quizId){
	    return leaderBoardService.getLeaderboard(quizId);
	}
}
