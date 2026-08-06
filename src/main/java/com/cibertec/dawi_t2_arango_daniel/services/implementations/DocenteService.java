package com.cibertec.dawi_t2_arango_daniel.services.implementations;

import com.cibertec.dawi_t2_arango_daniel.entities.DocenteEntity;
import com.cibertec.dawi_t2_arango_daniel.exceptions.RecursoNoEncontradoException;
import com.cibertec.dawi_t2_arango_daniel.models.Docente;
import com.cibertec.dawi_t2_arango_daniel.models.DocenteRequest;
import com.cibertec.dawi_t2_arango_daniel.repositories.DocenteRepository;
import com.cibertec.dawi_t2_arango_daniel.services.IDocenteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocenteService implements IDocenteService {

    private final DocenteRepository docenteRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Docente> listar(String criterio) {
        List<DocenteEntity> entidades = criterio == null || criterio.isBlank()
                ? docenteRepository.findAll()
                : docenteRepository.buscarPorCriterio(criterio.trim());
        return entidades.stream().map(this::toModel).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Docente obtenerPorId(Long id) {
        return docenteRepository.findById(id)
                .map(this::toModel)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el docente con ID " + id));
    }

    @Override
    @Transactional
    public Docente registrar(DocenteRequest request) {
        DocenteEntity entidad = DocenteEntity.builder()
                .nombres(normalizar(request.getNombres()))
                .apellidos(normalizar(request.getApellidos()))
                .correo(normalizar(request.getCorreo()))
                .telefono(normalizarOpcional(request.getTelefono()))
                .especialidad(normalizar(request.getEspecialidad()))
                .fechaIngreso(request.getFechaIngreso())
                .build();
        return toModel(docenteRepository.save(entidad));
    }

    @Override
    @Transactional
    public Docente actualizar(Long id, DocenteRequest request) {
        DocenteEntity entidad = docenteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No se encontró el docente con ID " + id));

        entidad.setNombres(normalizar(request.getNombres()));
        entidad.setApellidos(normalizar(request.getApellidos()));
        entidad.setCorreo(normalizar(request.getCorreo()));
        entidad.setTelefono(normalizarOpcional(request.getTelefono()));
        entidad.setEspecialidad(normalizar(request.getEspecialidad()));
        entidad.setFechaIngreso(request.getFechaIngreso());

        return toModel(docenteRepository.save(entidad));
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        if (!docenteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No se encontró el docente con ID " + id);
        }
        docenteRepository.deleteById(id);
    }

    private Docente toModel(DocenteEntity entidad) {
        return Docente.builder()
                .id(entidad.getId())
                .nombres(entidad.getNombres())
                .apellidos(entidad.getApellidos())
                .correo(entidad.getCorreo())
                .telefono(entidad.getTelefono())
                .especialidad(entidad.getEspecialidad())
                .fechaIngreso(entidad.getFechaIngreso())
                .build();
    }

    private String normalizar(String valor) {
        return valor.trim();
    }

    private String normalizarOpcional(String valor) {
        return valor == null || valor.isBlank() ? null : valor.trim();
    }
}
