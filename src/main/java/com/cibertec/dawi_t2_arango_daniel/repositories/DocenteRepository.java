package com.cibertec.dawi_t2_arango_daniel.repositories;

import com.cibertec.dawi_t2_arango_daniel.entities.DocenteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DocenteRepository extends JpaRepository<DocenteEntity, Long> {

    @Query("""
            SELECT d FROM DocenteEntity d
            WHERE LOWER(d.nombres) LIKE LOWER(CONCAT('%', :criterio, '%'))
               OR LOWER(d.apellidos) LIKE LOWER(CONCAT('%', :criterio, '%'))
               OR LOWER(d.correo) LIKE LOWER(CONCAT('%', :criterio, '%'))
               OR LOWER(d.especialidad) LIKE LOWER(CONCAT('%', :criterio, '%'))
            ORDER BY d.id
            """)
    List<DocenteEntity> buscarPorCriterio(@Param("criterio") String criterio);
}
