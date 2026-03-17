package br.edu.imepac.api_student.services;

import br.edu.imepac.api_student.entities.Student;
import br.edu.imepac.api_student.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student create(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }


    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    public Student update(Long id, Student studentAtualizado) {
        Optional<Student> studentExistente = studentRepository.findById(id);
        if (studentExistente.isPresent()) {
            Student student = studentExistente.get();
            student.setNome(studentAtualizado.getNome());
            student.setEmail(studentAtualizado.getEmail());
            return studentRepository.save(student);
        }
        return null;
    }

    public boolean delete(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        if (student.isPresent()) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
