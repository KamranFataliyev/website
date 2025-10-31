package com.kamranfataliyev.restaurantwebsite.repositories;

import com.kamranfataliyev.restaurantwebsite.models.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign,Long> {
}
