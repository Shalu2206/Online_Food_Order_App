package orderapp.service.implementation;

import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import orderapp.entity.Food;
import orderapp.entity.Restaurant;
import orderapp.repository.FoodRepository;
import orderapp.service.FoodService;

@Service
public class FoodServiceImplementation implements FoodService{
	
	@Autowired
	private FoodRepository foodRepository;

	@Override
	public Food createFood(Food food) {
		return foodRepository.save(food);
	}

	@Override
	public Food getFoodById(Integer id) {
		return foodRepository.findById(id).orElseThrow(()->new NoSuchElementException("Food with ID: "+id+" not found"));
	}

	@Override
	public Page<Food> getAllFood(int pageNum, int pageSize) {
		Pageable pageable = PageRequest.of(pageNum, pageSize);
		Page page = foodRepository.findAll(pageable);
		return page;
	}

	@Override
	public Food updateFood(Food food, Integer id) {
		Food existing = getFoodById(id);
		existing.setName(food.getName());
		existing.setDescription(food.getDescription());
		existing.setPrice(food.getPrice());
		
		return foodRepository.save(food);
	}

	@Override
	public void deleteFood(Integer id) {
		
	}
	
	

}
