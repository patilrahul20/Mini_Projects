package com.example.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Plan;
import com.example.entity.PlanCategory;
import com.example.repository.PlanCategoryRepo;
import com.example.repository.PlanRepo;

@Service
public class PlanServiceImp  implements PlanService {

	@Autowired
	private PlanCategoryRepo planCategoryRepo;
	
	@Autowired
	private PlanRepo planRepo;
	
	@Override
	public Map<Integer, String> getPlanCategories() {
		
		List<PlanCategory> categoryList = planCategoryRepo.findAll();
		
		Map<Integer, String> categoryMap= new HashMap<>();
		
		categoryList.forEach(category -> {
			categoryMap.put(category.getCategoryId(), category.getCategoryName());
		});
		
		return categoryMap;
	}

	@Override
	public boolean savePlan(Plan plan) {	
//		Plan saved = planRepo.save(plan);	
		return planRepo.save(plan) != null;
	}

	@Override
	public List<Plan> getAllPlans() {
		return planRepo.findAll();
	}

	@Override
	public Plan getPlanById(Integer planId) {
		Optional<Plan> specificPlan = planRepo.findById(planId);
		if(specificPlan.isPresent()) {
			return specificPlan.get();  //get() method gave the object.
		}
		return null;
	}

	@Override
	public boolean updatePlan(Plan plan) {
//		planRepo.save(plan);
		return planRepo.save(plan)!=null;
	}

	@Override
	public boolean deletePlanById(Integer planId) {
		boolean status= false;
		try {
			planRepo.deleteById(planId);
			status= true;	
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public boolean planStatusChange(Integer planId, String status) {
		Optional<Plan> planById = planRepo.findById(planId);
		if(planById.isPresent()) {
			Plan plan = planById.get();
			plan.setActiveSW(status);
			planRepo.save(plan);
			return true;
		}
		return false;
	}

}
