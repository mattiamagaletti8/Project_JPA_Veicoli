package com.betacom.jpa.dto.input;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class VeicoliReq {

    //  Campi comuni Veicolo 

    @NotNull(groups = ValidationGroups.Update.class, message = "veicolo.no.id")
    private Integer idVeicolo;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.modello")
    @NotBlank(groups = ValidationGroups.Create.class, message = "veicolo.no.modello")
    private String modello;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.marca")
    @NotBlank(groups = ValidationGroups.Create.class, message = "veicolo.no.marca")
    private String marca;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.annoProduzione")
    @Min(value = 1886, groups = ValidationGroups.Create.class, message = "veicolo.anno.invalid")
    private Integer annoProduzione;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.colore")
    private Integer idColore;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.categoria")
    private Integer idCategoria;

    private Integer idTipoAlimentazione;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.tipoVeicolo")
    @NotBlank(groups = ValidationGroups.Create.class, message = "veicolo.no.tipoVeicolo")
    private String tipoVeicolo;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.numeroRuote")
    @Min(value = 1, groups = ValidationGroups.Create.class, message = "veicolo.ruote.invalid")
    private Integer numeroRuote;

    //  Campi Auto / Moto 

    @Pattern(
            regexp = "^[A-Z]{2}[0-9]{3}[A-Z]{2}$",
            groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
            message = "auto.targa.invalid"
    )
    private String targa;

    @Min(value = 1,
         groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
         message = "auto.cilindrata.invalid")
    private Integer cilindrata;

    //  Campi Auto 

    @Min(value = 2,
         groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
         message = "auto.porte.invalid")
    @Max(value = 5,
         groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
         message = "auto.porte.invalid")
    private Integer numeroPorte;

    //  Campi Bici 

    private String tipoFreno;

    private String tipoSospensione;

    @Min(value = 1,
         groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
         message = "bici.marce.invalid")
    @Max(value = 7,
    groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
    message = "bici.marce.invalid")
    private Integer numeroMarce;

    private Boolean pieghevole;
}