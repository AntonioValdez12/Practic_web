package com.escuela.crud.controller;

import com.escuela.crud.model.Alumno;
import com.escuela.crud.repository.AlumnoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alumnos")
public class AlumnoController {

    @Autowired
    private AlumnoRepository repo;

    // CREATE
    @PostMapping
    public Alumno guardar(@RequestBody Alumno alumno) {
        return repo.save(alumno);
    }

    // READ ALL
    @GetMapping
    public List<Alumno> listar() {
        return repo.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Optional<Alumno> buscar(@PathVariable Integer id) {
        return repo.findById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Alumno actualizar(@PathVariable Integer id, @RequestBody Alumno nuevo) {
        return repo.findById(id).map(alumno -> {
            alumno.setNombre(nuevo.getNombre());
            alumno.setCorreo(nuevo.getCorreo());
            alumno.setCarrera(nuevo.getCarrera());
            return repo.save(alumno);
        }).orElseThrow();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        repo.deleteById(id);
    }
}