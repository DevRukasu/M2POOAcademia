package academiamvc.view;

import java.time.LocalDate;
import java.util.List;

import academiamvc.controller.ProfessorController;
import academiamvc.controller.ProfessorInterfaceController;
import academiamvc.model.Professor;

import academiamvc.controller.ClienteController;
import academiamvc.controller.ClienteInterfaceController;
import academiamvc.model.Cliente;

public class Main {

    public static void main(String[] args) {

        ProfessorInterfaceController profController = new ProfessorController();
        ClienteInterfaceController clienteController = new ClienteController();

        System.out.println("=== SISTEMA DE ACADEMIA - TESTE DE CRUD TOTAL ===");


        System.out.println("\n>>> [1] OPERAÇÕES COM PROFESSOR <<<");

        System.out.println("\n--- Listagem inicial de professores ---");
        listarProfessores(profController);

        System.out.println("\n--- Cadastro de um novo Professor ---");
        boolean cadastrouProf = profController.cadastrarProfessor(
                "Daniel Rocha", "444.555.666-77", "daniel@email.com", "47988880004", LocalDate.of(1987, 6, 12)
        );
        System.out.println(cadastrouProf ? "Professor cadastrado!" : "Falha ao cadastrar Professor.");

        System.out.println("\n--- Busca de professor por ID 2 ---");
        Professor profBuscado = profController.buscarProfessorPorId(2);
        System.out.println(profBuscado != null ? "Encontrado: " + profBuscado : "Professor não encontrado.");

        System.out.println("\n--- Atualização parcial do Professor 3 ---");
        boolean atualizouProf = profController.atualizarProfessor(
                3, "Carla Mendes Silva", null, "carla.novo@email.com", null, null
        );
        if (atualizouProf) {
            System.out.println("Professor após atualização:\n" + profController.buscarProfessorPorId(3));
        }

        System.out.println("\n--- Remoção do Professor 1 ---");
        boolean removeuProf = profController.removerProfessor(1);
        System.out.println(removeuProf ? "Professor 1 removido com sucesso." : "Falha ao remover.");

        System.out.println("\n--- Lista Final de Professores ---");
        listarProfessores(profController);

        System.out.println("\n\n>>> [2] OPERAÇÕES COM CLIENTE <<<");

        System.out.println("\n--- Listagem inicial de clientes (Dados do Banco) ---");
        listarClientes(clienteController);

        System.out.println("\n--- Cadastro de um novo Cliente ---");
        boolean cadastrouCliente = clienteController.cadastrarCliente(
                "Lucas Baron", 
                "555.666.777-88", 
                LocalDate.of(2004, 9, 22), 
                "lucas@email.com", 
                "47999993333", 
                "Dia 15", 
                "Modelador"
        );
        System.out.println(cadastrouCliente ? "Cliente cadastrado com sucesso!" : "Falha ao cadastrar Cliente.");

        System.out.println("\n--- Busca de cliente por ID 2 ---");
        Cliente clienteBuscado = clienteController.buscarClientePorId(2);
        System.out.println(clienteBuscado != null ? "Encontrado: " + clienteBuscado : "Cliente não encontrado.");

        System.out.println("\n--- Atualização do Cliente 2 (Mudança de pagamento e profissão) ---");
        boolean atualizouCliente = clienteController.atualizarCliente(
                2, null, null, null, null, null, "Dia 20", "Gerente de Projetos"
        );
        if (atualizouCliente) {
            System.out.println("Cliente 2 após atualização:\n" + clienteController.buscarClientePorId(2));
        }

        System.out.println("\n--- Remoção do Cliente 1 ---");
        boolean removeuCliente = clienteController.removerCliente(1);
        System.out.println(removeuCliente ? "Cliente 1 removido com sucesso." : "Falha ao remover.");

        System.out.println("\n--- Lista Final de Clientes após operações ---");
        listarClientes(clienteController);
    }

    // Métodos auxiliares para exibição limpa no console
    private static void listarProfessores(ProfessorInterfaceController controller) {
        List<Professor> professores = controller.listaProfessores();
        if (professores.isEmpty()) {
            System.out.println("Nenhum professor cadastrado.");
        } else {
            for (Professor p : professores) {
                System.out.println(p);
            }
        }
    }

    private static void listarClientes(ClienteInterfaceController controller) {
        List<Cliente> clientes = controller.listaClientes();
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Cliente c : clientes) {
                System.out.println(c);
            }
        }
    }
}