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
public class AutoReq {

    
    @NotNull(groups = ValidationGroups.Update.class, message = "auto.no.id")
    private Integer idAuto;

    //Campi comuni Veicolo

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.modello")
    @NotBlank(groups = ValidationGroups.Create.class, message = "veicolo.no.modello")
    private String modello;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.marca")
    @NotBlank(groups = ValidationGroups.Create.class, message = "veicolo.no.marca")
    private String marca;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.annoProduzione")
    @Min(value = 1886, groups = {ValidationGroups.Create.class, ValidationGroups.Update.class}, message = "veicolo.anno.invalid")
    @Max(value = 1886, groups = {ValidationGroups.Create.class, ValidationGroups.Update.class}, message = "veicolo.anno.invalid")
    private Integer annoProduzione;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.colore")
    private Integer idColore;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.categoria")
    private Integer idCategoria;

    @NotNull(groups = ValidationGroups.Create.class, message = "veicolo.no.alimentazione")
    private Integer idTipoAlimentazione;

    //Campi specifici Auto

    @NotNull(groups = ValidationGroups.Create.class, message = "auto.no.targa")
    @NotBlank(groups = ValidationGroups.Create.class, message = "auto.no.targa")
    @Pattern(
            regexp = "^[A-Z]{2}[0-9]{3}[A-Z]{2}$",
            groups = {ValidationGroups.Create.class, ValidationGroups.Update.class},
            message = "auto.targa.invalid"
    )
    private String targa;

    @NotNull(groups = ValidationGroups.Create.class, message = "auto.no.cilindrata")
    @Min(value = 1, groups = {ValidationGroups.Create.class, ValidationGroups.Update.class}, message = "auto.cilindrata.invalid")
    private Integer cilindrata;

    @NotNull(groups = ValidationGroups.Create.class, message = "auto.no.porte")
    @Min(value = 2, groups = {ValidationGroups.Create.class, ValidationGroups.Update.class}, message = "auto.porte.invalid")
    @Max(value = 5, groups = {ValidationGroups.Create.class, ValidationGroups.Update.class}, message = "auto.porte.invalid")
    private Integer numeroPorte;
}