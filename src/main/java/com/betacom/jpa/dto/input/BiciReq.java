package com.betacom.jpa.dto.input;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BiciReq {

    // Solo per Update
    @NotNull(groups = ValidationGroups.Update.class, message = "bici.no.id")
    private Integer idBici;

    //  Campi comuni Veicolo 

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.modello")
    @NotBlank(groups = ValidationGroups.Create.class, message = "veicolo.no.modello")
    private String modello;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.marca")
    @NotBlank(groups = ValidationGroups.Create.class, message = "veicolo.no.marca")
    private String marca;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.annoProduzione")
    @Min(value = 1886, groups = {ValidationGroups.Create.class, ValidationGroups.Update.class}, message = "veicolo.anno.invalid")
    private Integer annoProduzione;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.colore")
    private Integer idColore;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.categoria")
    private Integer idCategoria;

  

    // ── Campi specifici Bici 

    @NotNull(groups = ValidationGroups.Create.class, message = "bici.no.tipoFreno")
    @NotBlank(groups = ValidationGroups.Create.class, message = "bici.no.tipoFreno")
    private String tipoFreno;

    @NotNull(groups = ValidationGroups.Create.class, message = "bici.no.tipoSospensione")
    @NotBlank(groups = ValidationGroups.Create.class, message = "bici.no.tipoSospensione")
    private String tipoSospensione;

    @NotNull(groups = ValidationGroups.Create.class, message = "bici.no.numeroMarce")
    @Min(value = 1, groups = {ValidationGroups.Create.class, ValidationGroups.Update.class}, message = "bici.marce.invalid")
    @Max(value = 7,
    groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
    message = "bici.marce.invalid")
    private Integer numeroMarce;
   

    @NotNull(groups = ValidationGroups.Create.class, message = "bici.no.pieghevole")
    private Boolean pieghevole;
}