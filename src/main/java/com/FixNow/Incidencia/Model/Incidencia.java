package com.FixNow.Incidencia.Model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor


public class Incidencia {

    @Setter
    @Getter

    @NotNull
    private Long id;
    @NotBlank
    private String titulo;
    private String descripcion;
    private String usuarioReportante;
    private LocalDate fechaRegistro;
    private Estado estado;
    private Prioridad prioridad;


}
