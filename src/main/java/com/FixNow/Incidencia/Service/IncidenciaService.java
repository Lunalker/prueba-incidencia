package com.FixNow.Incidencia.Service;


import com.FixNow.Incidencia.Model.Estado;
import com.FixNow.Incidencia.Model.Incidencia;
import com.FixNow.Incidencia.Repository.IncidenciaRepository;
import org.springframework.stereotype.Service;
import org.springframework.validation.beanvalidation.SpringValidatorAdapter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class IncidenciaService {
   private IncidenciaRepository repository;

   public IncidenciaService(IncidenciaRepository repo ){
       this.repository = this.repository;
   }
   //Get para obtener todos los id
   public List<Incidencia> obtenerTodos(){
       return repository.getAll();
   }
   public Incidencia Crear(Incidencia incidencia ){
       incidencia.setFechaRegistro(LocalDate.now());
       return repository.guardar(incidencia);
   }
   //get para obtener por el id
    public Incidencia obtenerPorId(Long id){
       return repository.obtenerPorId(id);
    }
    //delete para borrar por id
    public void borrar(Long id){
       repository.borrar(id);
    }

    public List<Incidencia> obtenerEstado(Estado estado){
       List<Incidencia> incidencias = new ArrayList<>();
        for (Incidencia i : repository.getAll()){
            if (i.getEstado() == estado){
                incidencias.add(i);
            }
        }
        return incidencias;
    }
}
