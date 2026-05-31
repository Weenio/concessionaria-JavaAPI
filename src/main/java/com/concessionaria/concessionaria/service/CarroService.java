package com.concessionaria.concessionaria.service;

//CRUD básico para os carros

import com.concessionaria.concessionaria.entity.Carro;
import com.concessionaria.concessionaria.repository.CarroRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.View;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

@Service
public class CarroService {

    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository, View error)
    {
        this.carroRepository = carroRepository;
    }

    /*  ====== CREATES ======   */

    //Post
    public Carro criar(Carro carro){
        return carroRepository.save(carro);
    }

    /*  ====== READS ======   */

    //Get ALL
    public List<Carro> listarTodos(){
        return carroRepository.findAll();
    }

    //Get by Id
    public Carro buscarPorID(int id){
        return carroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID de item não encontrado"));
    }

    //Get deleted
    public List<Carro> listarDeletados(){
        return carroRepository.findByDeletadoTrue();
    }

        /*  == Filtros ==   */

    //FILTRO: Ano
    public List<Carro> filtrarPorAno(Integer ano){
        return carroRepository
                .findByAnoFabriAndDeletadoFalseAndDisponibilidade_NomeNot(
                        ano,
                        "Vendido"
                );
    }

    //FILTRO: Cor
    public List<Carro> filtrarPorCor(String cor){
        return carroRepository
                .findByCorAndDeletadoFalseAndDisponibilidade_NomeNot(
                        cor,
                        "Vendido"
                );
    }
    //FILTRO: Preço
    public List<Carro> filtrarPorPreco(BigDecimal precoMin, BigDecimal precoMax){

        if(precoMin == null)
            precoMin = BigDecimal.ZERO;

        if(precoMax == null)
            precoMax = BigDecimal.valueOf(999999.99);

        return carroRepository
                .findByPrecoBetweenAndDeletadoFalseAndDisponibilidade_NomeNot(
                        precoMin,
                        precoMax,
                        "Vendido");
    }

    //FILTRO: Km
    public List<Carro> filtrarPorKm(BigDecimal kmMin, BigDecimal kmMax){

        if(kmMin == null)
            kmMin = BigDecimal.ZERO;

        if(kmMax == null)
            kmMax = BigDecimal.valueOf(999999.99);

        return carroRepository
                .findByKmBetweenAndDeletadoFalseAndDisponibilidade_NomeNot(
                        kmMin,
                        kmMax,
                        "Vendido");
    }
    //FILTRO: Modelo
    public List<Carro> filtrarPorModelo(String modelo){
        return carroRepository
                .findByModeloNomeAndDeletadoFalseAndDisponibilidade_NomeNot(
                        modelo,
                        "Vendido"
                );
    }

    //FILTRO: Disponibilidade
    public List<Carro> filtrarPorDisponibilidade(String disponibilidade){
        return carroRepository
                .findByDisponibilidade_Nome(disponibilidade);
    }

    /*  ====== UPDATES ======   */

    //PUT
    public Carro atualizar(int id, Carro novosDados) {

        Carro carro = buscarPorID(id);

        carro.setAnoFabri(novosDados.getAnoFabri());
        carro.setCor(novosDados.getCor());
        carro.setPreco(novosDados.getPreco());
        carro.setKm(novosDados.getKm());
        carro.setModelo(novosDados.getModelo());
        carro.setDisponibilidade(novosDados.getDisponibilidade());

        return carroRepository.save(carro);
    }

    //Revert delete
    public Carro revertDelete(int id){
        Carro carro = buscarPorID(id);

        if(carro.getDeletado())
            carro.setDeletado(false);
        else
            throw new RuntimeException("Esse item não foi arquivado/marcado para deleção");

        return carroRepository.save(carro);
    }

    /*  ====== DELETES ======   */

    //soft delete
    public Carro softDelete(int id){

        Carro carro = buscarPorID(id);

        carro.setDeletado(true);

        return carroRepository.save(carro);
    }

    //hard delete muito perigoso
    public Carro delete(int id){
        Carro carro = buscarPorID(id);

        if(carro.getDeletado())
            carroRepository.delete(carro);
        else
            throw new RuntimeException("Não é possivel realizar a exclusão do item diretamente");

        return carro;
    }
}
