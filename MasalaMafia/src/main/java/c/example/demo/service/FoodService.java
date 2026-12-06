package c.example.demo.service;

import java.sql.Timestamp;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import c.example.demo.dto.AddFoodDto;
import c.example.demo.entity.FoodItemEntity;
import c.example.demo.repo.FoodItemRepo;

@Service
public class FoodService {

    @Autowired
    FoodItemRepo foodRepo;

    public String addFoodItem (AddFoodDto request) {

        FoodItemEntity foodItem = new FoodItemEntity();

        foodItem.setCalories(request.getCalories());
        foodItem.setCuisine(request.getCuisine());
        foodItem.setPrice(request.getPrice());
        foodItem.setName(request.getName());

        foodItem.setActive(true);
        foodItem.setCreatedBy("Admin");
        foodItem.setUpdatedBy("Admin");
        foodItem.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        foodItem.setUpdatedAt(new Timestamp(System.currentTimeMillis()));
        
        
        foodRepo.save(foodItem);
        
        return "Data Added Successfully!!";

    }
    
    public String updateFood(FoodItemEntity request) {
        System.out.println("Adding data to Db");
        System.out.println("Request is -> name" + request.getName());

        Optional<FoodItemEntity> food = foodRepo.findById(request.getId());
        if (food.isEmpty())
            return "FoodItem is not present in the DB! Update Failed";
        foodRepo.save(request);
        return "FoodItem updated successfully";
    }
    
    

}