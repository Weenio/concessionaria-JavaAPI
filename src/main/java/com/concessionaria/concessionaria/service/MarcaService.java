package com.concessionaria.concessionaria.service;

import com.concessionaria.concessionaria.entity.Marca;
import com.concessionaria.concessionaria.entity.Modelo;
import com.concessionaria.concessionaria.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//Configuração do CRUD para Marcas

@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    //Get ALL
    public List<Marca> listarTodas(){
        return  marcaRepository.findAll();
    }

    //Get by ID
    public Marca buscaPorID(int id){
        return marcaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca não encontrada"));
    }

    //Post
    public Marca criar(Marca marca){

        return marcaRepository.save(marca);
    }

    //Put
    public Marca atualizar(int id, Marca novosDados) {

        Marca marca = buscaPorID(id);

        marca.setNome(novosDados.getNome());

        return marcaRepository.save(marca);
    }

    //Hard delete
    public Marca delete(int id){

        Marca marca = buscaPorID(id);

        marcaRepository.delete(marca);

        return marca;
    }
}
