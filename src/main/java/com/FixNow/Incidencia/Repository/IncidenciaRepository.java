package com.FixNow.Incidencia.Repository;

import com.FixNow.Incidencia.Model.Incidencia;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.ArrayList;

@Repository

public class IncidenciaRepository {
    public List<Incidencia> incidencia = new ArrayList<>();
    private long id  = 1L;

    public List<Incidencia> getAll() {
        return incidencia;
    }

    public Incidencia guardar(Incidencia guardarIncidencia){
        guardarIncidencia.setId(id++);
        incidencia.add(guardarIncidencia);
        return guardarIncidencia;
    }
    public Incidencia obtenerPorId(Long id){
        for (Incidencia i : incidencia){
            if (i.getId().equals(id)){
                return i;
            }
        }
        return null;
    }
    public void borrar (Long id){
        incidencia.removeIf(i -> i.getId().equals(id));
    }

}
