package academiamvc.controller;

import java.time.LocalDate;
import java.util.List;

import academiamvc.model.Cliente;

public interface ClienteInterfaceController {

    boolean cadastrarCliente(String nome, String cpf, LocalDate dataNascimento,
            String email, String fone, String diaDePagamento, String profissao);

List<Cliente> listaClientes();

Cliente buscarClientePorId(int id);

boolean atualizarCliente(int id, String nome, String cpf, LocalDate dataNascimento,
            String email, String fone, String diaDePagamento, String profissao);

boolean removerCliente(int id);
	
}
