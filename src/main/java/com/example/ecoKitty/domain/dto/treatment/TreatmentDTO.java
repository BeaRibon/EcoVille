package com.example.ecoKitty.domain.dto.treatment;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TreatmentDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 7716531668609888775L;

    private int status;

    private String message;

}

