package com.Priya.demo.Service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.Priya.demo.Entity.LeaderBoard;
import com.Priya.demo.Entity.Question;
import com.Priya.demo.Entity.Quiz;
import com.Priya.demo.Entity.Response;
import com.Priya.demo.Entity.User;
import com.Priya.demo.Entity.Wrapper;
import com.Priya.demo.Repository.LeaderBoardRepository;
import com.Priya.demo.Repository.QuestionRepository;
import com.Priya.demo.Repository.QuizRepository;
import com.Priya.demo.Repository.UserRepository;

@Service
public class QuizService {
	
@Autowired
QuizRepository quizRepository;

@Autowired
UserRepository userRepository;

@Autowired
QuestionRepository questionRepository;

@Autowired
LeaderBoardRepository leaderBoardRepository;


public ResponseEntity<String> createQuiz(String category, Integer numQ, String title) {
     numQ=5;
	List<Question> questions=questionRepository.findRandomQuestionsByCategory(category,numQ);
	 Quiz quiz=new Quiz();
	 quiz.setTitle(title);
	 quiz.setQuestions(questions);
	 quizRepository.save(quiz);
	return new ResponseEntity<>("Success",HttpStatus.CREATED);
}
public ResponseEntity<List<Wrapper>> getQuizQuestions(Integer id){
    Optional<Quiz> quiz = quizRepository.findById(id);

    List<Question> questions = quiz.get().getQuestions();

    List<Wrapper> wrappers = new ArrayList<>();

    for(Question q : questions){
        wrappers.add(new Wrapper(
            q.getId(),
            q.getQuestionTitle(),
            q.getOption1(),
            q.getOption2(),
            q.getOption3(),
            q.getOption4()
        ));
    }

    return new ResponseEntity<>(wrappers, HttpStatus.OK);
}

    

public ResponseEntity<Integer> calculateResult(Integer id, String username, List<Response> responses) {
    int right = 0;
    
    for(Response response : responses) {
        // Use findById safely
        Optional<Question> questionOpt = questionRepository.findById(response.getId());
        
        if(questionOpt.isPresent()) {
            Question question = questionOpt.get();
            if(response.getResponse() != null && response.getResponse().equals(question.getRightAnswer())) {
                right++;
            }
        }
    }

    // Leaderboard logic...
    // Note: Ensure a User with username "Guest" exists in your DB 
    // OR add a null check for the user object here.
    return new ResponseEntity<>(right, HttpStatus.OK);
}
public ResponseEntity<List<Quiz>> getAllQuizzes() {
    try {
        List<Quiz> allQuizzes = quizRepository.findAll();
        if (allQuizzes.isEmpty()) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(allQuizzes, HttpStatus.OK);
    } catch (Exception e) {
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}




}
