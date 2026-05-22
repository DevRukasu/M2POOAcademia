package academiamvc.controller;

import academiamvc.dao.ProfessorDAO;
import academiamvc.model.Professor;

import java.time.LocalDate;
import java.util.List;

public class ProfessorController implements ProfessorInterfaceController {

    private ProfessorDAO professorDAO;

    public ProfessorController() {
        this.professorDAO = new ProfessorDAO();
    }

    @Override
    public boolean cadastrarProfessor(String nome, String cpf, String email,
                                     String fone, LocalDate dataNascimento) {
        
        // Criamos o objeto (ID 0 auto-incremental no banco de dados)
        Professor professor = new Professor(0, nome, cpf, email, fone, dataNascimento);
        return professorDAO.inserir(professor);
    }

    @Override
    public List<Professor> listaProfessores() {
        return professorDAO.listar();
    }

    @Override
    public Professor buscarProfessorPorId(int id) {
        return professorDAO.buscarPorId(id);
    }

    @Override
    public boolean atualizarProfessor(int id, String nome, String cpf,
                                        String email, String fone,
                                        LocalDate dataNascimento) {

        // Busca o registo existente no banco
        Professor professor = professorDAO.buscarPorId(id);

        if (professor == null) {
            return false;
        }

        // Atualiza apenas os campos que foram enviados com dados válidos
        if (nome != null && !nome.trim().isEmpty()) {
            professor.setNome(nome);
        }

        if (cpf != null && !cpf.trim().isEmpty()) {
            professor.setCpf(cpf);
        }

        if (email != null && !email.trim().isEmpty()) {
            professor.setEmail(email);
        }

        if (fone != null && !fone.trim().isEmpty()) {
            professor.setFone(fone);
        }
        
        if (dataNascimento != null) {
            professor.setDataNascimento(dataNascimento);
        }

        // Salva as alterações de volta no banco de dados
        return professorDAO.atualizar(professor);
    }

    @Override
    public boolean removerProfessor(int id) {
        return professorDAO.remover(id);
    }
}