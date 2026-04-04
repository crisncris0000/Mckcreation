package com.mckcreation.be_app.repository;

import com.mckcreation.be_app.model.PlacedOrder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlacedOrderRepository extends JpaRepository<PlacedOrder, Long> {

    List<PlacedOrder> findByUserId(Long userId);

    Page<PlacedOrder> findByUserId(Long userId, Pageable pageable);

    @Query("SELECT COUNT(*) FROM PlacedOrder placedOrder")
    int countPlacedOrders();
}
