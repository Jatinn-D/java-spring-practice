package c.example.demo.controller;

import org.springframework.web.bind.annotation.RestController;

import c.example.demo.dto.AddFoodDto;
import c.example.demo.entity.FoodItemEntity;
import c.example.demo.service.FoodService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController()
public class FoodItemController {

    @Autowired
    FoodService foodService;


    @GetMapping("/ping")
    public String ping(){
        return "pong";
    }
    
    @PostMapping("/food")
    public String addFoodItem (@RequestBody AddFoodDto request){
        return foodService.addFoodItem(request);
    }
    
    @PutMapping("/update")
    public String updateFood(@RequestBody FoodItemEntity request) {
        return foodService.updateFood(request);
    }
}

  