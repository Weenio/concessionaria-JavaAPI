package com.concessionaria.concessionaria.service;

import com.concessionaria.concessionaria.entity.Disponibilidade;
import com.concessionaria.concessionaria.repository.CarroRepository;
import com.concessionaria.concessionaria.repository.DisponibilidadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

//CRUD básico para os estados de disponibilidade

@Service
public class DisponibilidadeService {

    private final DisponibilidadeRepository disponibilidadeRepository;

    public DisponibilidadeService(DisponibilidadeRepository disponibilidadeRepository, CarroRepository carroRepository) {
        this.disponibilidadeRepository = disponibilidadeRepository;
    }

    //Get ALL
    public List<Disponibilidade> listarTodas() {
        return  disponibilidadeRepository.findAll();
    }

    //Get by ID
    public Disponibilidade buscarPorID(int id){
        return disponibilidadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estádo de disponibilidade não cadastrado ou indisponível."));
    }

    //Post
    public Disponibilidade criar(Disponibilidade disponibilidade){
        return disponibilidadeRepository.save(disponibilidade);
    }

    public Disponibilidade atualizar(int id, Disponibilidade novosDados){

        Disponibilidade disponibilidade = buscarPorID(id);

        disponibilidade.setNome(novosDados.getNome());

        return disponibilidadeRepository.save(disponibilidade);
    }

    public Disponibilidade delete(int id) {
        Disponibilidade disponibilidade = buscarPorID(id);

        disponibilidadeRepository.delete(disponibilidade);

        return disponibilidade;
    }
}
