package mx.edu.uteq.alumnos.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mx.edu.uteq.alumnos.model.entity.Alumnos;
import mx.edu.uteq.alumnos.model.repository.AlumnosRepo;

@Service
public class AlumnoService {

    @Autowired
    private AlumnosRepo repo;

    @Transactional(readOnly = true)
    public List<Alumnos> getAll() {
        return repo.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Alumnos> getById(int id) {
        return repo.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Alumnos> getByMatricula(String matricula) {
        return repo.findByMatricula(matricula);
    }

    @Transactional(readOnly = true)
    public List<Alumnos> findByNombreContaining(String nombre) {
        return repo.findByNombreContainingIgnoreCase(nombre);
    }

    @Transactional(readOnly = true)
    public List<Alumnos> findByGrupo(String grupo) {
        return repo.findByGrupo(grupo);
    }

    @Transactional
    public Alumnos save(Alumnos alumno) {
        return repo.save(alumno);
    }

    @Transactional
    public Optional<Alumnos> update(int id, Alumnos alumno) {
        Optional<Alumnos> opt = repo.findById(id);
        if (opt.isPresent()) {
            Alumnos a = opt.get();
            a.setNombre(alumno.getNombre());
            a.setMatricula(alumno.getMatricula());
            a.setGrupo(alumno.getGrupo());
            return Optional.of(repo.save(a));
        }
        return Optional.empty();
    }

    @Transactional
    public boolean delete(int id) {
        Optional<Alumnos> opt = repo.findById(id);
        if (opt.isPresent()) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
