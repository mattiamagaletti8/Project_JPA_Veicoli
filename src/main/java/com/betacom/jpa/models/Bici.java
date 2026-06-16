package com.betacom.jpa.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Entity
@Table(name = "bici")
@NamedQuery(name = "bici.selectByFilter", query = "select b from Bici b")
public class Bici {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idBici;

    @Column(length = 50, nullable = false)
    private String tipoFreno;

    @Column(length = 50, nullable = false)
    private String tipoSospensione;

    @Column(nullable = false)
    private Integer numeroMarce;

    @Column(nullable = false)
    private Boolean pieghevole;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(
            name = "veicolo_id",
            referencedColumnName = "idVeicoli",
            foreignKey = @ForeignKey(name = "fk_bici_veicolo")
    )
    private Veicoli veicolo;
}