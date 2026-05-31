package com.concessionaria.concessionaria.controller;

import com.concessionaria.concessionaria.entity.Modelo;
import com.concessionaria.concessionaria.service.ModeloService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modelos")
public class ModeloController {

    private final ModeloService modeloService;

    public ModeloController(ModeloService modeloService){
        this.modeloService = modeloService;
    }

    /*  ====== CREATES ======   */

    //POST
    @PostMapping
    public Modelo post(@RequestBody Modelo modelo){
        return modeloService.criar(modelo);
    }

    /*  ====== READS ======   */

    //GET ALL
    @GetMapping
    public List<Modelo> listarTodas(){
        return modeloService.listarTodas();
    }

    //GET BY ID
    @GetMapping("/{id}")
    public Modelo buscarPorId(@PathVariable int id){
        return modeloService.buscaPorID(id);
    }

    /*  ====== UPDATES ======   */

    //PUT
    @PutMapping("/{id}")
    public Modelo atualizarItem(@PathVariable int id, @RequestBody Modelo modelo){
        return modeloService.atualizar(id, modelo);
    }

    /*  ====== DELETES ======   */

    //HARD DELETE
    @DeleteMapping("/{id}")
    public Modelo deletarItem(@PathVariable int id){
        return modeloService.delete(id);
    }
}
