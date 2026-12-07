package com.shopmanager.repository;

import com.shopmanager.model.Sale;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    @Query("select coalesce(sum(s.unitSellingPrice * s.quantity), 0) from Sale s where s.soldAt >= :start and s.soldAt < :end")
    BigDecimal totalRevenueBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("select coalesce(sum((s.unitSellingPrice - s.unitBuyingPrice) * s.quantity), 0) from Sale s where s.soldAt >= :start and s.soldAt < :end")
    BigDecimal totalProfitBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("select s.product.name, sum(s.quantity) from Sale s group by s.product.id, s.product.name order by sum(s.quantity) desc")
    List<Object[]> findBestSellingProducts();

    List<Sale> findTop10ByOrderBySoldAtDesc();
}
