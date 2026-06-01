package com.timetracking.controller;
import com.timetracking.entity.Cargo;
import com.timetracking.service.CargoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cargos")
@RequiredArgsConstructor
public class CargoController {

    private final CargoService cargoService;

   @PostMapping
    public Cargo salvar(@RequestBody @Valid Cargo cargo) {
        return cargoService.salvar(cargo);
   }
   @GetMapping
    public List<Cargo> listaTosdos(){
        return cargoService.listarTodos();
   }
   @GetMapping("/{id}")
    public Cargo buscarPorId(@PathVariable Integer id){
        return cargoService.buscarPorId(id);
   }
   @PutMapping("/{id}")
    public Cargo atualizar(@PathVariable Integer id, @RequestBody Cargo cargo){
        return cargoService.atualizar(id, cargo);
   }
   @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id){
         cargoService.deletar(id);
   }

}
