package com.example.ecoKitty.service;

import com.example.ecoKitty.domain.dto.ecoKitty.EcoKittyDTO;
import com.example.ecoKitty.domain.response.ResponseEcoKittyDTO;
import org.springframework.http.ResponseEntity;

public interface EcoKittyService {

    ResponseEntity<ResponseEcoKittyDTO> findOrderBy();

    ResponseEntity<ResponseEcoKittyDTO> create(EcoKittyDTO dto);

    ResponseEntity<ResponseEcoKittyDTO> delete(Long id);
}
