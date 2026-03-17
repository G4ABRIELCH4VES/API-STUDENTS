package br.edu.imepac.api_student.repositories;

import br.edu.imepac.api_student.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository //Informar para o spring que essa classe e um repositorio

public interface StudentRepository extends JpaRepository<Student, Long> {

}
