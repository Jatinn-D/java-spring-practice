package c.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import c.example.demo.entity.FoodItemEntity;

@Repository
public interface FoodItemRepo extends JpaRepository<FoodItemEntity, Long> {
}