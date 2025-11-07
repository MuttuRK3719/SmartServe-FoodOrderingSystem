package com.foodapp;

import java.util.List;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RestaurantService {
    private final RestaurantRepo repo;
    public List<Restaurant> getAllRestaurants() {
        return repo.findAll();
    }
}
