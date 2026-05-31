package com.concessionaria.concessionaria.controller;

import com.concessionaria.concessionaria.entity.Marca;
import com.concessionaria.concessionaria.service.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    /*  ====== CREATES ======   */

    //POST
    @PostMapping
    public Marca post(@RequestBody Marca marca){
        return marcaService.criar(marca);
    }

    /*  ====== READS ======   */

    //GET ALL
    @GetMapping
    public List<Marca> listarTodas(){
        return marcaService.listarTodas();
    }

    //GET BY ID
    @GetMapping("/{id}")
    public Marca buscarPorId(@PathVariable int id){
        return marcaService.buscaPorID(id);
    }

    /*  ====== UPDATES ======   */

    //PUT
    @PutMapping("/{id}")
    public Marca atualizarItem(@PathVariable int id, @RequestBody Marca marca){
        return marcaService.atualizar(id, marca);
    }
    /*  ====== DELETES ======   */

    //HARD DELETE
    @DeleteMapping("/{id}")
    public Marca deletarItem(@PathVariable int id){
        return marcaService.delete(id);
    }
}
