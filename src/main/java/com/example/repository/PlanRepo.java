package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.example.entity.Plan;


public interface PlanRepo extends JpaRepository<Plan, Integer>{

}
