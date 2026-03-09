package com.example.ecoKitty.domain.repository;

import com.example.ecoKitty.domain.EcoKitty;
import com.example.ecoKitty.domain.dto.ecoKitty.EcoKittyDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EcoKittyRepository extends JpaRepository<EcoKitty, Long> {

     List<EcoKitty> findAllByOrderByScoreDesc();

    EcoKitty findTopByOrderByIdDesc();

}
