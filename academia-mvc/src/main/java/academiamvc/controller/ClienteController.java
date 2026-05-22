package academiamvc.controller;

import academiamvc.dao.ClienteDAO;
import academiamvc.model.Cliente;

import java.time.LocalDate;
import java.util.List;

public class ClienteController implements ClienteInterfaceController {

    private ClienteDAO clienteDAO;

    public ClienteController() {
        this.clienteDAO = new ClienteDAO();
    }

    @Override
    public boolean cadastrarCliente(String nome, String cpf, LocalDate dataNascimento,
                                  String email, String fone, String diaDePagamento, String profissao) {

        Cliente cliente = new Cliente(0, nome, cpf, dataNascimento, email, fone, diaDePagamento, profissao);
        return clienteDAO.inserir(cliente);
    }

    @Override
    public List<Cliente> listaClientes() {
        return clienteDAO.listar();
    }

    @Override
    public Cliente buscarClientePorId(int id) {
        return clienteDAO.buscarPorId(id);
    }

    @Override
    public boolean atualizarCliente(int id, String nome, String cpf, LocalDate dataNascimento,
                                  String email, String fone, String diaDePagamento, String profissao) {

        Cliente cliente = clienteDAO.buscarPorId(id);

        if (cliente == null) {
            return false;
        }

        if (nome != null && !nome.trim().isEmpty()) {
            cliente.setNome(nome);
        }
        if (cpf != null && !cpf.trim().isEmpty()) {
            cliente.setCpf(cpf);
        }
        if (dataNascimento != null) {
            cliente.setDataNascimento(dataNascimento);
        }
        if (email != null && !email.trim().isEmpty()) {
            cliente.setEmail(email);
        }
        if (fone != null && !fone.trim().isEmpty()) {
            cliente.setFone(fone);
        }
        if (diaDePagamento != null && !diaDePagamento.trim().isEmpty()) {
            cliente.setDiaDePagamento(diaDePagamento);
        }
        if (profissao != null && !profissao.trim().isEmpty()) {
            cliente.setProfissao(profissao);
        }

        return clienteDAO.atualizar(cliente);
    }

    @Override
    public boolean removerCliente(int id) {
        return clienteDAO.remover(id);
    }
}