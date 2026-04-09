package com.FixNow.Incidencia.Controller;

import com.FixNow.Incidencia.Model.Estado;
import com.FixNow.Incidencia.Model.Incidencia;
import com.FixNow.Incidencia.Service.IncidenciaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/incidencia")
@RestController
public class IncidenciaController{
    private IncidenciaService  service;
    public IncidenciaController (IncidenciaService service ){
        this.service = service;
    }

    @GetMapping
    public List<Incidencia> obtenerTodo(){
        return service.obtenerTodos();
    }
    @PostMapping
    public Incidencia crear(@RequestBody Incidencia incidencia){
        return service.Crear(incidencia);
    }
    @GetMapping("/{id}")
    public Incidencia obtenerPorId (@PathVariable Long id){
        return service.obtenerPorId(id);
    }
    @DeleteMapping("{id}")
    public void borrar(@PathVariable Long id){
        service.borrar(id);
    }
    @GetMapping("(Estado/estado")
    public List<Incidencia> obtenerPorEstado(@PathVariable Estado estado ){
        return service.obtenerEstado(estado);
    }
}

