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
public class BiciDTO {
    private Integer idBici;
    private String tipoFreno;
    private String tipoSospensione;
    private Integer numeroMarce;
    private Boolean pieghevole;
    private VeicoliDTO veicolo;
}