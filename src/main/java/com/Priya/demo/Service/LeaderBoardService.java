package com.Priya.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Priya.demo.Entity.LeaderBoard;
import com.Priya.demo.Repository.LeaderBoardRepository;

@Service
public class LeaderBoardService {
	
	@Autowired
	LeaderBoardRepository leaderBoardRepository;
	
	public ResponseEntity<List<LeaderBoard>> getLeaderboard(Integer quizId){

	    List<LeaderBoard> leaderboard =
	        leaderBoardRepository.findByQuizIdOrderByScoreDesc(quizId);

	    return new ResponseEntity<>(leaderboard,HttpStatus.OK);
	}
}
