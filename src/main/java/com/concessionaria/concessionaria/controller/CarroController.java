package com.concessionaria.concessionaria.controller;

import com.concessionaria.concessionaria.entity.Carro;
import com.concessionaria.concessionaria.service.CarroService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

@RestController
@RequestMapping("/carro")
public class CarroController {

    private final CarroService carroService;

    public CarroController(CarroService carroService){
        this.carroService = carroService;
    }

    /*  ====== CREATES ======   */

    //Post
    @PostMapping
    public Carro post(@RequestBody Carro carro){
        return carroService.criar(carro);
    }

    /*  ====== READS ======   */

    //GET ALL
    @GetMapping
    public List<Carro> listarTodos(){
        return carroService.listarTodos();
    }

    //GET SOFT DELETES
    @GetMapping("/Archive")
    public List<Carro> listarArquivos(){
        return carroService.listarDeletados();
    }

    //GET BY ID
    @GetMapping("/{id}")
    public Carro buscarPorId(@PathVariable int id){
        return carroService.buscarPorID(id);
    }

    /*  == Filtros ==   */

    //FILTRO: Ano
    @GetMapping("ano/{ano}")
    public List<Carro> filtrarPorAno(@PathVariable Year ano){
        return carroService.filtrarPorAno(ano);
    }

    //FILTRO: Cor
    @GetMapping("cor/{cor}")
    public List<Carro> filtrarPorAno(@PathVariable String cor){
        return carroService.filtrarPorCor(cor);
    }

    //FILTRO: Preço
    //Nota: ao usar esse Endpoint, use a request como "/carro/preco?min=[numero]&max=[numero]", podendo tirar o min, ou
    //o max
    @GetMapping("/preco")
    public List<Carro> filtrarPorPreco(
            @PathVariable(required = false) BigDecimal min,
            @PathVariable(required = false) BigDecimal max){

        return carroService.filtrarPorPreco(min, max);
    }

    //FILTRO: Km
    //Nota: ao usar esse Endpoint, use a request como "/carro/km?min=[numero]&max=[numero]", podendo tirar o min, ou o
    //max
    @GetMapping("/km")
    public List<Carro> filtrarPorKm(
            @PathVariable(required = false) BigDecimal min,
            @PathVariable(required = false) BigDecimal max){

        return carroService.filtrarPorKm(min, max);
    }

    //FILTRO: Modelo
    @GetMapping("modelo/{modelo}")
    public List<Carro> filtrarPorModelo(@PathVariable String modelo){
        return carroService.filtrarPorModelo(modelo);
    }

    //FILTRO: Disponibilidade
    @GetMapping("dispo/{disponibilidade}")
    public List<Carro> filtrarPorDisponibilidade(@PathVariable String disponibilidade){
        return carroService.filtrarPorDisponibilidade(disponibilidade);
    }

    /*  ====== UPDATES ======   */

    //Put
    @PutMapping("/{id}")
    public Carro atualizarItem(@PathVariable int id, @RequestBody Carro carro){
        return carroService.atualizar(id, carro);
    }

    //Revert do soft delete
    @PatchMapping("/Archive/{id}")
    public Carro reverterDeletar(@PathVariable int id){
        return carroService.revertDelete(id);
    }

    /*  ====== DELETES ======   */

    //Soft Delete
    @PatchMapping("/arquivar/{id}")
    public Carro marcarDeletado(@PathVariable int id){
        return carroService.softDelete(id);
    }

    //Hard Delete
    @DeleteMapping("/{id}")
    public Carro deletarItem(@PathVariable int id){
        return carroService.delete(id);
    }
}
