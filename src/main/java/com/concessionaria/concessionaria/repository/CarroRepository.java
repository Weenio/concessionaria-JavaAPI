package com.concessionaria.concessionaria.repository;


import com.concessionaria.concessionaria.entity.Carro;
import com.concessionaria.concessionaria.entity.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

public interface CarroRepository extends JpaRepository<Carro, Integer> {
    List<Carro> findByDeletadoTrue();

    /*  == Filtros ==   */
    //FILTRO: Ano
    List<Carro> findByAnoFabriAndDeletadoFalseAndDisponibilidade_NomeNot(
            Integer ano,
            String disponibilidade
    );

    //FILTRO: Cor
    List<Carro> findByCorAndDeletadoFalseAndDisponibilidade_NomeNot(
            String cor,
            String disponibilidade
    );

    //FILTRO: Preço
    List<Carro> findByPrecoBetweenAndDeletadoFalseAndDisponibilidade_NomeNot(
            BigDecimal precoMin,
            BigDecimal precoMax,
            String disponibilidade
    );


    //FILTRO: Km
    List<Carro> findByKmBetweenAndDeletadoFalseAndDisponibilidade_NomeNot(
            BigDecimal precoMin,
            BigDecimal precoMax,
            String disponibilidade
    );

    //FILTRO: Modelo
    List<Carro> findByModeloNomeAndDeletadoFalseAndDisponibilidade_NomeNot(
            String nome,
            String disponibilidade
    );

    //FILTRO: Disponibilidade
    List<Carro> findByDisponibilidade_Nome( String disponibilidade);
}
