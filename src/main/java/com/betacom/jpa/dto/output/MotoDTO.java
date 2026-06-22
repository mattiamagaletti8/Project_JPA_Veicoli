package com.betacom.jpa.dto.output;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MotoDTO {
    private Integer idMoto;
    private String targa;
    private Integer cilindrata;
    private VeicoliDTO veicolo;
}