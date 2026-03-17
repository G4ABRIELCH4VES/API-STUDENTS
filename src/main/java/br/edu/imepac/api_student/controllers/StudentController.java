package br.edu.imepac.api_student.controllers;

import br.edu.imepac.api_student.entities.Student;
import br.edu.imepac.api_student.services.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE - Criar um novo aluno
    @PostMapping
    public ResponseEntity<Student> cadastrar(@RequestBody Student student) {
        Student studentSaved = studentService.create(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(studentSaved);
    }

    // READ - Buscar todos os alunos
    @GetMapping
    public ResponseEntity<List<Student>> listarTodos() {
        List<Student> students = studentService.findAll();
        return ResponseEntity.ok(students);
    }

    // READ - Buscar aluno por ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> buscarPorId(@PathVariable Long id) {
        Optional<Student> student = studentService.findById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }
        return ResponseEntity.notFound().build();
    }

    // UPDATE - Atualizar um aluno existente
    @PutMapping("/{id}")
    public ResponseEntity<Student> atualizar(@PathVariable Long id, @RequestBody Student student) {
        Student studentAtualizado = studentService.update(id, student);
        if (studentAtualizado != null) {
            return ResponseEntity.ok(studentAtualizado);
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE - Deletar um aluno por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean deletado = studentService.delete(id);
        if (deletado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
