package org.example.servise;

import org.example.DAO.*;
import org.example.model.*;
import org.example.model.HistoricoEntrega;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LogisticaEntregas {

    private static final Scanner sc = new Scanner(System.in);

    private static final ClienteDAO clienteDAO = new ClienteDAO();
    private static final MotoristaDAO motoristaDAO = new MotoristaDAO();
    private static final PedidoDAO pedidoDAO = new PedidoDAO();
    private static final EntregaDAO entregaDAO = new EntregaDAO();
    private static final HistoricoEntregaDAO historicoDAO = new HistoricoEntregaDAO();

    public static void inicio() {
        boolean sair = false;
        while (!sair) {
            System.out.println("\n=== SISTEMA DE LOGÍSTICA DE ENTREGAS ===");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Cadastrar Motorista");
            System.out.println("3 - Criar Pedido");
            System.out.println("4 - Atribuir Pedido a Motorista (Gerar Entrega)");
            System.out.println("5 - Registrar Evento de Entrega");
            System.out.println("6 - Atualizar Status da Entrega");
            System.out.println("7 - Listar Todas as Entregas");
            System.out.println("8 - Relatório: Total de Entregas por Motorista");
            System.out.println("9 - Relatório: Clientes com Maior Volume Entregue");
            System.out.println("10 - Relatório: Pedidos Pendentes por Estado");
            System.out.println("11 - Relatório: Entregas Atrasadas por Cidade");
            System.out.println("12 - Buscar Pedido por CPF/CNPJ do Cliente");
            System.out.println("13 - Cancelar Pedido");
            System.out.println("14 - Excluir Entrega");
            System.out.println("15 - Excluir Cliente");
            System.out.println("16 - Excluir Motorista");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1->{
                    cadastrarCliente();
                }
                case 2->{
                    cadastrarMotorista();
                }
                case 3->{
                    criarPedido();
                }
                case 4-> {
                    gerarEntrega();
                }
                case 5->{
                    registrarEvento();
                }
                case 6 ->{
                    atualizarStatusEntrega();
                }
                case 7->{
                    listarEntregas();
                }
                case 8->{
                    relatorioEntregasPorMotorista();
                }
                case 9->{
                    relatorioClientesMaiorVolume();
                }
                case 10->{
                    relatorioPedidosPendentesPorEstado();
                }
                case 11->{
                    relatorioEntregasAtrasadasPorCidade();
                }
                case 12->{
                    buscarPedidoPorCpf();
                }
                case 13->{
                    cancelarPedido();
                }
                case 14->{
                    excluirEntrega();
                }
                case 15->{
                    excluirCliente();
                }
                case 16->{
                    excluirMotorista();
                }
                case 0->{
                    sair = true;
                }
            }
        }
    }

    private static void cadastrarCliente() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CPF/CNPJ: ");
        String cpf = sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Cidade: ");
        String cidade = sc.nextLine();
        System.out.print("Estado: ");
        String estado = sc.nextLine();

        Cliente c = new Cliente();
        c.setNome(nome);
        c.setCPF_CNPJ(cpf);
        c.setEndereco(endereco);
        c.setCidade(cidade);
        c.setEstado(estado);

        int id = clienteDAO.criar(c);
        System.out.println(id > 0 ? "Cliente cadastrado com ID: " + id : "Erro ao cadastrar cliente.");
    }

    private static void buscarPedidoPorCpf() {
        System.out.print("CPF/CNPJ do Cliente: ");
        String cpf = sc.nextLine();
        Cliente c = clienteDAO.buscarPorCpf(cpf);
        if (c != null) {
            System.out.println("Cliente: " + c);
            List<Pedido> pedidos = pedidoDAO.listarPorCliente(c.getId());
            if (!pedidos.isEmpty()) {
                pedidos.forEach(System.out::println);
            } else {
                System.out.println("Este cliente não possui pedidos.");
            }
        } else System.out.println("Cliente não encontrado.");
    }

    private static void excluirCliente() {
        System.out.print("ID do Cliente: ");
        int id = sc.nextInt();
        sc.nextLine();
        List<Pedido> pedidos = pedidoDAO.listarPorCliente(id);
        if (!pedidos.isEmpty()) {
            System.out.println("Não é possível excluir cliente com pedidos cadastrados.");
            return;
        }
        if (clienteDAO.excluir(id)) System.out.println("Cliente excluído.");
        else System.out.println("Erro ao excluir cliente.");
    }

    private static void cadastrarMotorista() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("CNH: ");
        String cnh = sc.nextLine();
        System.out.print("Veículo: ");
        String veiculo = sc.nextLine();
        System.out.print("Cidade Base: ");
        String cidadeBase = sc.nextLine();

        Motorista m = new Motorista();
        m.setNome(nome);
        m.setCnh(cnh);
        m.setVeiculo(veiculo);
        m.setCidade_base(cidadeBase);

        int id = motoristaDAO.criar(m);
        System.out.println(id > 0 ? "Motorista cadastrado com ID: " + id : "Erro ao cadastrar motorista.");
    }

    private static void excluirMotorista() {
        System.out.print("ID do Motorista: ");
        int id = sc.nextInt();
        sc.nextLine();
        List<Entrega> entregas = entregaDAO.listarPorMotorista(id);
        if (!entregas.isEmpty()) {
            System.out.println("Não é possível excluir motorista com entregas atribuídas.");
            return;
        }
        if (motoristaDAO.excluir(id)) System.out.println("Motorista excluído.");
        else System.out.println("Erro ao excluir motorista.");
    }

    // ======= PEDIDO =======
    private static void criarPedido() {
        System.out.print("ID do Cliente: ");
        int clienteId = sc.nextInt();
        sc.nextLine();
        System.out.print("Data do pedido (yyyy-MM-dd): ");
        LocalDate dataPedido = LocalDate.parse(sc.nextLine());
        System.out.print("Volume (m3): ");
        double volume = sc.nextDouble();
        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();
        sc.nextLine();

        Pedido p = new Pedido();
        p.setCliente_id(clienteId);
        p.setDataPedido(dataPedido);
        p.setVolume_m3(volume);
        p.setPeso_kg(peso);
        p.setStatus(Pedido.Status.valueOf("PENDENTE"));

        int id = pedidoDAO.criar(p);
        System.out.println(id > 0 ? "Pedido criado com ID: " + id : "Erro ao criar pedido.");
    }

    private static void cancelarPedido() {
        System.out.print("ID do Pedido: ");
        int id = sc.nextInt();
        sc.nextLine();
        if (pedidoDAO.atualizarStatus(id, "CANCELADO")) System.out.println("Pedido cancelado.");
        else System.out.println("Erro ao cancelar pedido.");
    }

    // ======= ENTREGA =======
    private static void gerarEntrega() {
        System.out.print("ID do Pedido: ");
        int pedidoId = sc.nextInt();
        sc.nextLine();
        System.out.print("ID do Motorista: ");
        int motoristaId = sc.nextInt();
        sc.nextLine();

        Entrega e = new Entrega();
        e.setPedido_id(pedidoId);
        e.setMotorista_id(motoristaId);
        e.setData_saida(LocalDate.now());
        e.setStatus(Entrega.Status.valueOf("EM_ROTA"));

        int id = entregaDAO.criar(e);
        System.out.println(id > 0 ? "Entrega gerada com ID: " + id : "Erro ao gerar entrega.");
    }

    private static void registrarEvento() {
        System.out.print("ID da Entrega: ");
        int entregaId = sc.nextInt();
        sc.nextLine();
        System.out.print("Descrição do evento: ");
        String desc = sc.nextLine();

        HistoricoEntrega h = new HistoricoEntrega();
        h.setEntregaId(entregaId);
        h.setDataEvento(LocalDate.now());
        h.setDescricao(desc);

        int id = historicoDAO.criar(h);
        System.out.println(id > 0 ? "Evento registrado." : "Erro ao registrar evento.");
    }

    private static void atualizarStatusEntrega() {
        System.out.print("ID da Entrega: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Novo status (EM_ROTA, ENTREGUE, ATRASADA): ");
        String status = sc.nextLine();
        if (entregaDAO.atualizarStatus(id, status)) System.out.println("Status atualizado.");
        else System.out.println("Erro ao atualizar status.");
    }

    private static void excluirEntrega() {
        System.out.print("ID da Entrega: ");
        int id = sc.nextInt();
        sc.nextLine();
        List<HistoricoEntrega> eventos = historicoDAO.listarPorEntrega(id);
        if (!eventos.isEmpty()) {
            System.out.println("Não é possível excluir entrega com histórico de eventos.");
            return;
        }
        if (entregaDAO.excluir(id)) System.out.println("Entrega excluída.");
        else System.out.println("Erro ao excluir entrega.");
    }

    private static void listarEntregas() {
        List<Entrega> entregas = entregaDAO.listarTodos();
        for (Entrega e : entregas) {
            Pedido p = pedidoDAO.buscarPorId(e.getPedido_id().getId());
            Motorista m = motoristaDAO.buscarPorId(e.getMotorista_id().getId());
            System.out.println("Entrega ID: " + e.getId() +
                    " | Pedido: " + (p != null ? p.getId() : "N/A") +
                    " | Cliente: " + (p != null ? clienteDAO.buscarPorId(p.getCliente_id()).getNome() : "N/A") +
                    " | Motorista: " + (m != null ? m.getNome() : "N/A") +
                    " | Status: " + e.getStatus());
        }
    }

    // ======= RELATÓRIOS =======
    private static void relatorioEntregasPorMotorista() {
        List<Motorista> motoristas = motoristaDAO.listarTodos();
        for (Motorista m : motoristas) {
            List<Entrega> entregas = entregaDAO.listarPorMotorista(m.getId());
            System.out.println("Motorista: " + m.getNome() + " | Total de entregas: " + entregas.size());
        }
    }

    private static void relatorioClientesMaiorVolume() {
        System.out.println("Clientes com maior volume entregue:");
        clienteDAO.listarTodos().forEach(c -> {
            double totalVolume = pedidoDAO.listarPorCliente(c.getId())
                    .stream().mapToDouble(Pedido::getVolume_m3).sum();
            System.out.println(c.getNome() + " | Volume total: " + totalVolume);
        });
    }

    private static void relatorioPedidosPendentesPorEstado() {
        System.out.println("Pedidos pendentes por estado:");
        clienteDAO.listarTodos().forEach(c -> {
            long count = pedidoDAO.listarPorCliente(c.getId()).stream()
                    .filter(p -> "PENDENTE".equals(p.getStatus())).count();
            if (count > 0) System.out.println(c.getEstado() + " | Cliente: " + c.getNome() + " | Pedidos pendentes: " + count);
        });
    }

    private static void relatorioEntregasAtrasadasPorCidade() {
        System.out.println("Entregas atrasadas por cidade:");
        entregaDAO.listarTodos().stream()
                .filter(e -> "ATRASADA".equals(e.getStatus()))
                .forEach(e -> {
                    Pedido p = pedidoDAO.buscarPorId(e.getPedido_id().getId());
                    Cliente c = p != null ? clienteDAO.buscarPorId(p.getCliente_id()) : null;
                    if (c != null) System.out.println("Cidade: " + c.getCidade() + " | Entrega ID: " + e.getId());
                });
    }
}
