package com.cibertec.dawi_t2_arango_daniel.models;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
@Schema(name = "DocenteRequest", description = "Datos requeridos para registrar o actualizar un docente")
public class DocenteRequest {

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(min = 2, max = 100, message = "Los nombres deben tener entre 2 y 100 caracteres")
    @Schema(example = "Juan Carlos", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombres;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(min = 2, max = 100, message = "Los apellidos deben tener entre 2 y 100 caracteres")
    @Schema(example = "Pérez Gómez", requiredMode = Schema.RequiredMode.REQUIRED)
    private String apellidos;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    @Size(max = 150, message = "El correo no puede superar los 150 caracteres")
    @Schema(example = "juan.perez@universidad.edu.pe", requiredMode = Schema.RequiredMode.REQUIRED)
    private String correo;

    @Size(max = 20, message = "El teléfono no puede superar los 20 caracteres")
    @Schema(example = "987654321")
    private String telefono;

    @NotBlank(message = "La especialidad es obligatoria")
    @Size(min = 2, max = 120, message = "La especialidad debe tener entre 2 y 120 caracteres")
    @Schema(example = "Ingeniería de Software", requiredMode = Schema.RequiredMode.REQUIRED)
    private String especialidad;

    @Schema(example = "2024-03-01")
    private LocalDate fechaIngreso;
}
