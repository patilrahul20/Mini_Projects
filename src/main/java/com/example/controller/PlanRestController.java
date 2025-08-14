package com.example.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.constant.AppConstant;
import com.example.entity.Plan;
import com.example.properties.AppProperties;
import com.example.service.PlanService;

@RestController
public class PlanRestController {
	
//@Autowired
	private PlanService planService;

//Step 1	
//	@Autowired
//	private AppProperties appProperties;
	
	private Map<String, String> messages;
	
// Step 2
// If class have only one parameterized constructor @Autowired is not necessary. This is constructor injection.
	public PlanRestController(PlanService planService, AppProperties appProperties) {
	this.planService = planService;
	this.messages = appProperties.getMessages();
}


	@GetMapping("/categories")
	public ResponseEntity<Map<Integer, String>> getPlanCategories(){
		Map<Integer, String> planCategories = planService.getPlanCategories();	
		return new ResponseEntity<>(planCategories, HttpStatus.OK);
	}
	
	
	@PostMapping("/plan")
	public ResponseEntity<String> savePlan(@RequestBody Plan plan){
		String responseMessage= AppConstant.EMPTY_STR;
//		Map<String, String> messages = appProperties.getMessages();
		boolean isPlanSaved = planService.savePlan(plan);
		if(isPlanSaved) {
			//responseMessage="Plan saved.";
//			responseMessage=messages.get("planSaveSucc");
			responseMessage=messages.get(AppConstant.PLAN_SAVE_SUCC);

		}else {
//			responseMessage="Plan Not Saved.";
//			responseMessage=messages.get("planSaveFail");
			responseMessage=messages.get(AppConstant.PLAN_SAVE_FAIL);
		}
		return new ResponseEntity<>(responseMessage, HttpStatus.CREATED);
	}
	
	@PutMapping("/updatePlan")
	public ResponseEntity<String> updatePlan(@RequestBody Plan plan){
		String responseMessage= "";
//		Map<String, String> messages = appProperties.getMessages();
		boolean isPlanUpdated = planService.updatePlan(plan);
		if(isPlanUpdated) {
//			responseMessage="Plan updated.";
//			responseMessage=messages.get("planUpdateSucc");
			responseMessage=messages.get(AppConstant.PLAN_UPDATE_SUCC);

		}else {
//			responseMessage="Plan not updtaed.";
//			responseMessage=messages.get("planUpdateFail");
			responseMessage=messages.get(AppConstant.PLAN_UPDATE_FAIL);

		}
		return new ResponseEntity<>(responseMessage, HttpStatus.OK);
	}
	
	@GetMapping("/plans")
	public ResponseEntity<List<Plan>> getAllPlans(){
		List<Plan> allPlans = planService.getAllPlans();
		return new ResponseEntity<>(allPlans, HttpStatus.OK);
	}
	
	@GetMapping("/plan/{planId}")
	public ResponseEntity<Plan> getPlanById(@PathVariable Integer planId){
		Plan planById = planService.getPlanById(planId);
		return new ResponseEntity<>(planById, HttpStatus.OK);
	}
	
	@DeleteMapping("/plan/{planId}")
	public ResponseEntity<String> deletePlanById(@PathVariable Integer planId){
		boolean isPlanDelete = planService.deletePlanById(planId);
		String responseMessage= "";
//		Map<String, String> messages = appProperties.getMessages();
		if(isPlanDelete) {
//			responseMessage="Plan deleted.";
//			responseMessage=messages.get("planDeleteSucc");
			responseMessage=messages.get(AppConstant.PLAN_DELETE_SUCC);

		}else {
//			responseMessage="Plan not deleted.";
//			responseMessage=messages.get("planDeleteFail");
			responseMessage=messages.get(AppConstant.PLAN_DELETE_FAIL);
		}
		return new ResponseEntity<>(responseMessage, HttpStatus.OK);
	}
	
	@PutMapping("/status-change/{planId}/{status}")
	public ResponseEntity<String> planStatusChange(@PathVariable Integer planId, @PathVariable String status){
		boolean isPlanStatusChanged = planService.planStatusChange(planId, status);
		String responseMessage= "";
//		Map<String, String> messages = appProperties.getMessages();
		if(isPlanStatusChanged) {
//			responseMessage="status  changed.";
//			responseMessage=messages.get("planStatusChange");
			responseMessage=messages.get(AppConstant.PLAN_STATUS_CHANGE);

		}else {
//			responseMessage="status not changed.";
//			responseMessage=messages.get("planStatusChangeFail");
			responseMessage=messages.get(AppConstant.PLAN_STATUS_CHANGE_FAIL);

		}
		return new ResponseEntity<>(responseMessage, HttpStatus.OK);
	}

}
