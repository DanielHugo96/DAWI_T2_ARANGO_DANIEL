package com.cibertec.dawi_t2_arango_daniel.services;

import com.cibertec.dawi_t2_arango_daniel.models.Docente;
import com.cibertec.dawi_t2_arango_daniel.models.DocenteRequest;

import java.util.List;

public interface IDocenteService {

    List<Docente> listar(String criterio);

    Docente obtenerPorId(Long id);

    Docente registrar(DocenteRequest request);

    Docente actualizar(Long id, DocenteRequest request);

    void eliminar(Long id);
}
