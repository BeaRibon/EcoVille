package com.example.ecoKitty.domain.response;

import com.example.ecoKitty.domain.EcoKitty;
import com.example.ecoKitty.domain.dto.ecoKitty.EcoKittyDTO;
import com.example.ecoKitty.domain.dto.treatment.TreatmentDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ResponseEcoKittyDTO implements Serializable {

    private TreatmentDTO treatment;
    private EcoKittyDTO dto;
    private List<EcoKittyDTO> listDto;

    // ajustar mapper
    private List<EcoKitty> listEntity;

    private String messagem;
}
