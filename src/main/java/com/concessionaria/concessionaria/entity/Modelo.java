package com.concessionaria.concessionaria.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name="TBL_modelo")
public class Modelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pk_modelo;

    private String nome;

    @ManyToOne
    @JoinColumn(name = "FK_marca")
    private Marca marca;
}
