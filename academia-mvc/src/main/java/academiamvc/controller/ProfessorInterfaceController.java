package academiamvc.controller;

import java.time.LocalDate;
import java.util.List;

import academiamvc.model.Professor;

public interface ProfessorInterfaceController {

    boolean cadastrarProfessor(String nome, String cpf, String email,
                                 String fone,
                                 LocalDate dataNascimento);

    List<Professor> listaProfessores();

    Professor buscarProfessorPorId(int id);

    boolean atualizarProfessor(int id, String nome, String cpf,
                                 String email, String fone,
                                 LocalDate dataNascimento);

    boolean removerProfessor(int id);
}
