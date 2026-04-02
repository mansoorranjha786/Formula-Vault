package com.postwork.formulavault.repository;


import com.postwork.formulavault.entity.Formula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface FormulaRepository extends JpaRepository<Formula, Long> {

    @Query("SELECT f FROM Formula f JOIN FETCH f.client WHERE f.id = :id")
    Optional<Formula> findByIdWithClient(@Param("id") Long id);

    @Query("SELECT f FROM Formula f JOIN FETCH f.client WHERE f.client.id = :clientId ORDER BY f.formulaDate DESC")
    List<Formula> findByClientIdOrderByFormulaDateDesc(@Param("clientId") Long clientId);

    @Query("SELECT f FROM Formula f JOIN FETCH f.client WHERE LOWER(f.productsUsed) LIKE LOWER(CONCAT('%', :product, '%')) ORDER BY f.formulaDate DESC")
    List<Formula> searchByProduct(@Param("product") String product);

    @Query("SELECT f FROM Formula f JOIN FETCH f.client WHERE LOWER(f.primaryStylist) LIKE LOWER(CONCAT('%', :stylist, '%')) ORDER BY f.formulaDate DESC")
    List<Formula> searchByStylist(@Param("stylist") String stylist);

    @Query("SELECT f FROM Formula f JOIN FETCH f.client WHERE f.formulaDate BETWEEN :startDate AND :endDate ORDER BY f.formulaDate DESC")
    List<Formula> findByDateRange(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("SELECT f FROM Formula f JOIN FETCH f.client WHERE f.client.id = :clientId AND LOWER(f.productsUsed) LIKE LOWER(CONCAT('%', :product, '%')) ORDER BY f.formulaDate DESC")
    List<Formula> findByClientIdAndProduct(@Param("clientId") Long clientId, @Param("product") String product);

    @Query("SELECT f FROM Formula f JOIN FETCH f.client ORDER BY f.formulaDate DESC")
    List<Formula> findAllWithClient();

    long countByClientId(Long clientId);
}