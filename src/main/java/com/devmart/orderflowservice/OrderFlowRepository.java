package com.devmart.orderflowservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderFlowRepository extends JpaRepository<OrderRecordEntity, Long> {

    List<OrderRecordEntity> findByCustomerId(Long customerId);
    List<OrderRecordEntity> findByShopId(Long shopId);
}
