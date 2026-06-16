package com.betacom.jpa.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Entity
@Table(name = "veicolo")
public class Veicoli {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idVeicoli;

    @Column(length = 50, nullable = false)
    private String tipoVeicolo;

    @Column(nullable = false)
    private Integer numeroRuote;

    @Column(length = 100, nullable = false)
    private String modello;

    @Column(nullable = false)
    private Integer annoProduzione;

    @Column(length = 100, nullable = false)
    private String marca;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "colore_id",
            referencedColumnName = "IdColore",
            foreignKey = @ForeignKey(name = "fk_veicolo_colore")
    )
    private Colore colore;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "categoria_id",
            referencedColumnName = "IdCategoria",
            foreignKey = @ForeignKey(name = "fk_veicolo_categoria")
    )
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "tipo_alimentazione_id",
            referencedColumnName = "IdTipoAlimentazione",
            foreignKey = @ForeignKey(name = "fk_veicolo_alimentazione")
    )
    private tipoAlimentazione tipoAlimentazione;
}