package com.Priya.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Priya.demo.Entity.Question;
import com.Priya.demo.Repository.QuestionRepository;

@Service
public class QuestionService {
	@Autowired
	
	QuestionRepository questionRepository;

	public ResponseEntity<List<Question>> getAllQuestions() {
		try {
			return new ResponseEntity<>(questionRepository.findAll(),HttpStatus.OK);
		}
		catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
		}
	
	}

	public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
		try {
			return new ResponseEntity<>(questionRepository.findByCategory(category),HttpStatus.OK);
		}
		catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
		}
		
	}

	public ResponseEntity<String> addQuestion(Question question) {
		questionRepository.save(question);
		return new ResponseEntity<>("Successfully added question!",HttpStatus.CREATED);
		
	}

	public ResponseEntity<String> deleteQuestion(Integer id) {
		if(questionRepository.existsById(id)) {
			questionRepository.deleteById(id);
			return new ResponseEntity<>("Successfully deleted question!",HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>("Question with given Id doesn't exist!",HttpStatus.NOT_FOUND);
		}
		
		
	}

	

	
}
