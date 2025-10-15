package com.symbiosis.nurserybackend.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.symbiosis.nurserybackend.model.Feedback;

@Repository
@Qualifier("feedbackRepo")
public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
	List<Feedback> findAllByEmailid(String emailid);

}

