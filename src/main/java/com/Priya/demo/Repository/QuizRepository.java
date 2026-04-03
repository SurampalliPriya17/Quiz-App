package com.Priya.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Priya.demo.Entity.Quiz;

@Repository
public interface QuizRepository extends JpaRepository<Quiz,Integer>{



}
