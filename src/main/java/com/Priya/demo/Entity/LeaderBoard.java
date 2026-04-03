package com.Priya.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class LeaderBoard {
	
	@Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;
	
@ManyToOne
@JoinColumn(name = "user_id")
private User user;

private Integer score;
private Integer quizId;

}
