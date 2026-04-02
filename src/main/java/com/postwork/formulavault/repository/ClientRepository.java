package com.postwork.formulavault.repository;


import com.postwork.formulavault.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query("SELECT c FROM Client c LEFT JOIN FETCH c.formulas WHERE c.id = :id")
    Optional<Client> findByIdWithFormulas(@Param("id") Long id);

    @Query("SELECT DISTINCT c FROM Client c LEFT JOIN FETCH c.formulas WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Client> searchByName(@Param("name") String name);

    @Query("SELECT DISTINCT c FROM Client c LEFT JOIN FETCH c.formulas WHERE c.phone LIKE CONCAT('%', :phone, '%')")
    List<Client> searchByPhone(@Param("phone") String phone);

    @Query("SELECT DISTINCT c FROM Client c LEFT JOIN FETCH c.formulas WHERE " +
            "LOWER(c.name) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "c.phone LIKE CONCAT('%', :query, '%')")
    List<Client> searchByNameOrPhone(@Param("query") String query);

    boolean existsByPhoneAndIdNot(String phone, Long id);

    boolean existsByPhone(String phone);
}