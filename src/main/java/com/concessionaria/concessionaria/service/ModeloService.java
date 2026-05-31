package com.concessionaria.concessionaria.service;

//Configuração do CRUD para os modelos

import com.concessionaria.concessionaria.entity.Modelo;
import com.concessionaria.concessionaria.repository.ModeloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeloService {

    private final ModeloRepository modeloRepository;

    public ModeloService(ModeloRepository modeloRepository){
        this.modeloRepository = modeloRepository;
    }

    //Get ALL
    public List<Modelo> listarTodas(){
        return modeloRepository.findAll();
    }

    //Get by ID
    public Modelo buscaPorID(int id){
        return modeloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modelo não encontrado"));
    }

    //Post
    public Modelo criar(Modelo modelo){
        return modeloRepository.save(modelo);
    }

    //Put
    public Modelo atualizar(int id, Modelo novosDados){

        Modelo modelo = buscaPorID(id);

        modelo.setNome(novosDados.getNome());
        modelo.setMarca(novosDados.getMarca());

        return modeloRepository.save(modelo);
    }

    //Hard delete
    public Modelo delete(int id){

        Modelo modelo = buscaPorID(id);

        modeloRepository.delete(modelo);

        return modelo;
    }
}
