package com.concessionaria.concessionaria.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Year;

@Getter
@Setter
@Entity
@Table(name="TBL_carro")
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pk_carro;

    @Column(name = "ano_fabri")
    private Integer anoFabri;

    private String cor;
    private BigDecimal preco;
    private BigDecimal km;
    private Boolean deletado = false;

    @ManyToOne
    @JoinColumn(name = "FK_modelo")
    private Modelo modelo;

    @ManyToOne
    @JoinColumn(name = "FK_dispo")
    private Disponibilidade disponibilidade;

}
