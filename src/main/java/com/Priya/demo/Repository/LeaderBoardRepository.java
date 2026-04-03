package com.Priya.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Priya.demo.Entity.LeaderBoard;

public interface LeaderBoardRepository extends JpaRepository<LeaderBoard,Integer>{

	List<LeaderBoard> findByQuizIdOrderByScoreDesc(Integer quizId);

}
