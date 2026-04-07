package com.FixNow.Incidencia.Controller;

import com.FixNow.Incidencia.Service.IncidenciaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("api/incidencia")
@RestController
public class IncidenciaController{
    private IncidenciaService  service;
    public IncidenciaController (IncidenciaService service ){
        this.service = service;
    }
}

