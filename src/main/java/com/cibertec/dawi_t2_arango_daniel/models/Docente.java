package com.cibertec.dawi_t2_arango_daniel.models;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "Docente", description = "Docente registrado en el sistema")
public class Docente {

    @Schema(example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(example = "Juan Carlos")
    private String nombres;

    @Schema(example = "Pérez Gómez")
    private String apellidos;

    @Schema(example = "juan.perez@universidad.edu.pe")
    private String correo;

    @Schema(example = "987654321")
    private String telefono;

    @Schema(example = "Ingeniería de Software")
    private String especialidad;

    @Schema(example = "2024-03-01")
    private LocalDate fechaIngreso;
}
