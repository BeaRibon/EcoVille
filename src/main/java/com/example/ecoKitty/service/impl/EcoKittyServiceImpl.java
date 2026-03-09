package com.example.ecoKitty.service.impl;

import com.example.ecoKitty.domain.EcoKitty;
import com.example.ecoKitty.domain.dto.ecoKitty.EcoKittyDTO;
import com.example.ecoKitty.domain.dto.treatment.TreatmentDTO;
import com.example.ecoKitty.domain.repository.EcoKittyRepository;
import com.example.ecoKitty.domain.response.ResponseEcoKittyDTO;
import com.example.ecoKitty.service.EcoKittyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class EcoKittyServiceImpl implements EcoKittyService {


    @Autowired
    private EcoKittyRepository repository;


    @Override
    public ResponseEntity<ResponseEcoKittyDTO> findOrderBy() {
        ResponseEcoKittyDTO response = new ResponseEcoKittyDTO();

        try {

            log.info("Iniciando serviço de lista score");

            log.info("Iniciando chamada do repository");

            List<EcoKitty> list = repository.findAllByOrderByScoreDesc();

            log.info("Fim da chamada do repository");

            if (list.size() <= 0) {
                return createResponseEntity(response, "NÃO FORAM ENCONTRADOS REGISTROS", HttpStatus.NOT_FOUND);
            }

            response.setListEntity(list);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("ERRO AO LISTAR SCORE: {}", response);

            return createResponseEntity(response, "ERRO AO LISTAR SCORE",
                    HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }

    @Override
    public ResponseEntity<ResponseEcoKittyDTO> create(EcoKittyDTO dto) {
        ResponseEcoKittyDTO response = new ResponseEcoKittyDTO();

        try {

            log.info("Iniciando serviço de criação, dados recebidos: {}",  dto);

            if (dto == null) {
                return  createResponseEntity(response, "ERRO AO CRIAR USER",
                        HttpStatus.BAD_REQUEST);
            }

            EcoKitty entity = EcoKitty.builder()
                    .name(dto.getName())
                    .score(dto.getScore())
                    .build();

            repository.save(entity);

            response.setDto(dto);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception e) {
            log.error("ERRO AO CRIAR USER, dados recebidos: {}",  dto);

            return createResponseEntity(response, "ERRO AO CRIAR USER",
                    HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }

    @Override
    public ResponseEntity<ResponseEcoKittyDTO> delete(Long id) {
        ResponseEcoKittyDTO response = new ResponseEcoKittyDTO();

        try {

            log.info("Iniciando serviço de exclusão");

            log.info("Iniciando chamada do repository");

            Optional<EcoKitty> entity = repository.findById(id);

            log.info("Fim da chamada do repository");

            if (entity.isEmpty()) {
                return createResponseEntity(response, "NÃO FORAM ENCONTRADOS REGISTROS", HttpStatus.NOT_FOUND);
            }

            repository.deleteById(id);

            response.setMessagem("User deletado!");

            return ResponseEntity.status(HttpStatus.OK).body(response);

        } catch (Exception e) {
            log.error("ERRO AO DELETAR USER: {}", response);

            return createResponseEntity(response, "ERRO AO LISTAR SCORE",
                    HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }


    private ResponseEntity<ResponseEcoKittyDTO> createResponseEntity(
            ResponseEcoKittyDTO response, String message, HttpStatus status) {
        response.setTreatment(TreatmentDTO.builder().status(status.value()).message(message).build());
        return ResponseEntity.status(status).body(response);

    }

}
