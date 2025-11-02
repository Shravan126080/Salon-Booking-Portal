package com.salonTop.repository;



import com.salonTop.entity.ServiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ServiceItemRepository extends JpaRepository<ServiceItem, Long> {

    List<ServiceItem> findByCategoryId(Long categoryId);

    @Query("SELECT s FROM ServiceItem s WHERE s.price BETWEEN :minPrice AND :maxPrice")
    List<ServiceItem> findByPriceRange(Double minPrice, Double maxPrice);

    @Query("SELECT s FROM ServiceItem s WHERE s.durationInMinutes BETWEEN :minDuration AND :maxDuration")
    List<ServiceItem> findByDurationRange(Integer minDuration, Integer maxDuration);
}
