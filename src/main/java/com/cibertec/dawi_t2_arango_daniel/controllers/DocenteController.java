package com.cibertec.dawi_t2_arango_daniel.controllers;

import com.cibertec.dawi_t2_arango_daniel.models.Docente;
import com.cibertec.dawi_t2_arango_daniel.models.DocenteRequest;
import com.cibertec.dawi_t2_arango_daniel.services.IDocenteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/docentes")
@RequiredArgsConstructor
@Tag(name = "Docentes", description = "Operaciones relacionadas con docentes")
public class DocenteController {

    private final IDocenteService docenteService;

    @GetMapping
    @Operation(operationId = "obtenerDocentes", summary = "Obtener todos los docentes", description = "Lista todos los docentes o filtra por nombre, apellido, correo o especialidad mediante q.")
    @ApiResponse(responseCode = "200", description = "Lista de docentes")
    public ResponseEntity<List<Docente>> obtenerDocentes(
            @Parameter(name = "q", in = ParameterIn.QUERY, description = "Criterio opcional de búsqueda", example = "Software")
            @RequestParam(required = false) String q) {
        return ResponseEntity.ok(docenteService.listar(q));
    }

    @PostMapping
    @Operation(operationId = "registrarDocente", summary = "Registrar un nuevo docente")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Docente registrado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content(schema = @Schema(implementation = com.cibertec.dawi_t2_arango_daniel.models.ErrorResponse.class)))
    })
    public ResponseEntity<Docente> registrarDocente(@Valid @RequestBody DocenteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(docenteService.registrar(request));
    }

    @GetMapping("/{id}")
    @Operation(operationId = "obtenerDocentePorId", summary = "Obtener un docente por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Docente encontrado"),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado")
    })
    public ResponseEntity<Docente> obtenerDocentePorId(@PathVariable Long id) {
        return ResponseEntity.ok(docenteService.obtenerPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(operationId = "actualizarDocente", summary = "Actualizar un docente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Docente actualizado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado")
    })
    public ResponseEntity<Docente> actualizarDocente(
            @PathVariable Long id,
            @Valid @RequestBody DocenteRequest request) {
        return ResponseEntity.ok(docenteService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(operationId = "eliminarDocente", summary = "Eliminar un docente")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Docente eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Docente no encontrado")
    })
    public ResponseEntity<Void> eliminarDocente(@PathVariable Long id) {
        docenteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
