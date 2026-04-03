package com.Priya.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Priya.demo.Entity.Question;

@Repository
public interface QuestionRepository extends JpaRepository<Question,Integer> {

	public List<Question> findByCategory(String category);
	
	@Query(value = "SELECT * FROM question q WHERE q.category = :category ORDER BY RAND() LIMIT :numQ",
		       nativeQuery = true)
		List<Question> findRandomQuestionsByCategory(
		        @org.springframework.data.repository.query.Param("category") String category,
		        @org.springframework.data.repository.query.Param("numQ") int numQ);
	
	
	

}
