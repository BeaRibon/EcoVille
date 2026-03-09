package com.example.ecoKitty.controller;

import com.example.ecoKitty.domain.dto.ecoKitty.EcoKittyDTO;
import com.example.ecoKitty.domain.response.ResponseEcoKittyDTO;
import com.example.ecoKitty.service.EcoKittyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("")
public class EcoKittyController {

    private final EcoKittyService service;

    public EcoKittyController(EcoKittyService service) {
        this.service = service;
    }

    @GetMapping("/score")
    public ResponseEntity<ResponseEcoKittyDTO> findOrderBy() {
        return service.findOrderBy();
    }

    @PostMapping
    public ResponseEntity<ResponseEcoKittyDTO> create(@RequestBody EcoKittyDTO dto) {

        log.info("Chamando serviço de criação, dados recebidos: {}",  dto);

        return service.create(dto);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseEcoKittyDTO> delete(Long id) {
        log.info("Chamando serviço de exclusão, id recebido: {}", id);

        return service.delete(id);
    }

}
