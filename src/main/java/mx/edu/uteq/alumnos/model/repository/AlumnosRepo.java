package mx.edu.uteq.alumnos.model.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.edu.uteq.alumnos.model.entity.Alumnos;

public interface AlumnosRepo extends JpaRepository<Alumnos, Integer> {
    Optional<Alumnos> findByMatricula(String matricula);
    List<Alumnos> findByNombreContainingIgnoreCase(String nombre);
    List<Alumnos> findByIdGrupo(int idGrupo);

    // solicitudes
    List<Alumnos> findAllById(Iterable<Integer> ids);
}
