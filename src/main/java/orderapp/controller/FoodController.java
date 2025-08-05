package orderapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import orderapp.dto.ResponseStructure;
import orderapp.entity.Food;
import orderapp.service.FoodService;

@RestController
@RequestMapping("/food/api")
public class FoodController {
	
	@Autowired
	private FoodService foodService;
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Food>> createFood(@RequestBody Food food){
		Food saved = foodService.createFood(food);
		ResponseStructure<Food> apiResponse = new ResponseStructure<>();
		apiResponse.setData(saved);
		apiResponse.setMessage("Food added successfully!");
		apiResponse.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<>(apiResponse,HttpStatus.CREATED);
	}
	
	@GetMapping("/find/by/id")
	public ResponseEntity<ResponseStructure<Food>> getFoodById(Integer id){
		Food found = foodService.getFoodById(id);
		ResponseStructure<Food> apiResponse = new ResponseStructure<>();
		apiResponse.setData(found);
		apiResponse.setMessage("Food found successfully!");
		apiResponse.setStatusCode(HttpStatus.FOUND.value());
		
		return new ResponseEntity<>(apiResponse,HttpStatus.FOUND);
	}
	
	@GetMapping("/findAll")
	public ResponseEntity<ResponseStructure<Page>> getAllRestaurants(
			@RequestParam(defaultValue = "0",required = false) int pageNum,
			@RequestParam(defaultValue = "5", required = false) int pageSize,
			@RequestParam(defaultValue = "createdAt", required = false) String sortBy){
		Page response = foodService.getAllFood(pageNum,pageSize);
		ResponseStructure<Page> apiResponse = new ResponseStructure();
		apiResponse.setData(response);
		apiResponse.setStatusCode(HttpStatus.OK.value());
		apiResponse.setMessage("Api ran successfully");
		return ResponseEntity.ok(apiResponse);
	}
	
	@PutMapping("/{id}/update")
	public ResponseEntity<ResponseStructure<Food>> updateFood(Integer id,Food food){
		Food updatedFood = foodService.updateFood(food, id);
		ResponseStructure<Food> apiResponse = new ResponseStructure<>();
		apiResponse.setData(updatedFood);
		apiResponse.setMessage("Food updated successfully!");
		apiResponse.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<>(apiResponse,HttpStatus.OK);
	}
}
