package br.edu.imepac.api_student.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "aluno") // Nome da tabela no Banco de Dados.

public class Student {
    @Id // Colocar acima do id para o id ser primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto incrementar
    private Long id;
    private String nome;
    private String email;
}
