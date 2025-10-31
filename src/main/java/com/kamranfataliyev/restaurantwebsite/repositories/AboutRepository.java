package com.kamranfataliyev.restaurantwebsite.repositories;

import com.kamranfataliyev.restaurantwebsite.models.About;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AboutRepository extends JpaRepository<About,Long> {
}
