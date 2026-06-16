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
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Entity
@Table(
        name = "auto",
        uniqueConstraints = {
            @UniqueConstraint(name = "uk_auto_targa", columnNames = "targa")
        }
)

public class Auto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idAuto;

    @Column(length = 10, nullable = false, unique = true)
    private String targa;

    @Column(nullable = false)
    private Integer cilindrata;

    @Column(nullable = false)
    private Integer numeroPorte;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(
            name = "veicolo_id",
            referencedColumnName = "idVeicoli",
            foreignKey = @ForeignKey(name = "fk_auto_veicolo")
    )
    private Veicoli veicolo;
}