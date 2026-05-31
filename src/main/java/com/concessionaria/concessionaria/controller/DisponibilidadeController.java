package com.concessionaria.concessionaria.controller;

import com.concessionaria.concessionaria.entity.Disponibilidade;
import com.concessionaria.concessionaria.service.CarroService;
import com.concessionaria.concessionaria.service.DisponibilidadeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/disponibilidade")
public class DisponibilidadeController {

    private final DisponibilidadeService disponibilidadeService;

    public DisponibilidadeController(DisponibilidadeService disponibilidadeService, CarroService carroService) {
        this.disponibilidadeService = disponibilidadeService;
    }

    /*  ====== CREATES ======   */

    //POST
    @PostMapping
    public Disponibilidade post(@RequestBody Disponibilidade disponibilidade){
        return disponibilidadeService.criar(disponibilidade);
    }

    /*  ====== READS ======   */

    //GET ALL
    @GetMapping
    public List<Disponibilidade> listarTodas(){
        return disponibilidadeService.listarTodas();
    }

    //GET BY ID
    @GetMapping("/{id}")
    public Disponibilidade buscarPorId(@PathVariable int id){
        return disponibilidadeService.buscarPorID(id);
    }

    /*  ====== UPDATES ======   */

    //PUT
    @PutMapping("/{id}")
    public Disponibilidade atualizarItem(@PathVariable int id, @RequestBody Disponibilidade disponibilidade){
        return disponibilidadeService.atualizar(id, disponibilidade);
    }

    /*  ====== DELETES ======   */

    //HARD DELETE
    @DeleteMapping("/{id}")
    public Disponibilidade deletarItem(@PathVariable int id){
        return disponibilidadeService.delete(id);
    }
}
