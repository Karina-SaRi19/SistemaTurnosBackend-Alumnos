package mx.edu.uteq.alumnos.controller;

import java.util.List;
import java.util.Optional;

import org.hibernate.service.spi.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import mx.edu.uteq.alumnos.model.entity.Alumnos;
import mx.edu.uteq.alumnos.service.AlumnoService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoService alumnoService;

    // Obtener todos los alumnos
    @GetMapping
    public ResponseEntity<List<Alumnos>> getAllAlumnos() {
        return ResponseEntity.ok(alumnoService.getAll());
    }

    // Obtener alumno por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getAlumnoById(@PathVariable int id) {
        Optional<Alumnos> opt = alumnoService.getById(id);
        return opt.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por matrícula
    @GetMapping("/matricula/{matricula}")
    public ResponseEntity<?> getByMatricula(@PathVariable String matricula) {
        Optional<Alumnos> opt = alumnoService.getByMatricula(matricula);
        return opt.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por nombre
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<List<Alumnos>> getByNombre(@PathVariable String nombre) {
        List<Alumnos> alumnos = alumnoService.findByNombreContaining(nombre);
        return alumnos.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(alumnos);
    }

    // Buscar por grupo
    @GetMapping("/grupo/{grupo}")
    public ResponseEntity<List<Alumnos>> getByGrupo(@PathVariable int idGrupo) {
        List<Alumnos> alumnos = alumnoService.findByIdGrupo(idGrupo);
        return alumnos.isEmpty() ? ResponseEntity.notFound().build() : ResponseEntity.ok(alumnos);
    }

    // Crear nuevo alumno (con validación de matrícula única)
    @PostMapping
    public ResponseEntity<?> createAlumno(@RequestBody Alumnos alumno) {
        Optional<Alumnos> existing = alumnoService.getByMatricula(alumno.getMatricula());
        if (existing.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                                 .body("Ya existe un alumno con la matrícula: " + alumno.getMatricula());
        }
        Alumnos saved = alumnoService.save(alumno);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // Actualizar alumno
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAlumno(@PathVariable int id, @RequestBody Alumnos alumno) {
        Optional<Alumnos> updated = alumnoService.update(id, alumno);
        return updated.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    // Eliminar alumno
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAlumno(@PathVariable int id) {
        boolean deleted = alumnoService.delete(id);
        return deleted ? ResponseEntity.status(HttpStatus.NO_CONTENT).build()
                       : ResponseEntity.notFound().build();
    }

   // Obtener alumnos esto se conecta con microservicio solicitudes
    @PostMapping("/por-ids")
    public ResponseEntity<List<Alumnos>> getAlumnosByIds(@RequestBody List<Integer> ids) {
        try {
            return ResponseEntity.ok(alumnoService.findAlumnosByIds(ids));
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
