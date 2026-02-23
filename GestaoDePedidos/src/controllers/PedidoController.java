package controllers;

import entidades.Pedido;
import services.PedidoService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class PedidoController {
    private final PedidoService service;
    private final Scanner scanner;

    public PedidoController(PedidoService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }


    public void executar() {
        while (true) {
            System.out.println("=== SISTEMA DE GESTÃO DE PEDIDOS ===");
            System.out.println("""
                    1. Cadastrar Pedido
                    2. Listar Todos os Pedidos
                    3. Buscar Pedido por ID
                    4. Atualizar Pedido
                    5. Marcar como Pago
                    6. Marcar como Enviado
                    7. Cancelar Pedido
                    8. Remover Pedido
                    0. Sair
            """);

            int opcao;
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Digite um número.");
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrarPedido();
                    break;
                case 2:
                    listarPedidos();
                    break;
                case 3:
                    buscarPedidoPorId();
                    break;
                case 4:
                    atualizarPedido();
                    break;
                case 5:
                    marcarComoPago();
                    break;
                case 6:
                    marcarComoEnviado();
                    break;
                case 7:
            }

        }
    }

    public void cadastrarPedido(){
        System.out.print("Insira o cliente: ");
        String cliente = scanner.nextLine();

        System.out.print("Insira o descricao: ");
        String descricao = scanner.nextLine();

        System.out.print("O Valor: ");
        Double valor = Double.parseDouble(scanner.nextLine());

        service.cadastrar(cliente, descricao, valor);
        System.out.println("Pedido cadastrado com sucesso!");
    }

    public void listarPedidos(){
        List<Pedido> pedidosList = service.listarPedidos();
        pedidosList.forEach(System.out::println);
    }

    private void buscarPedidoPorId() {
        System.out.print("Insira o ID do pedido: ");
        int pedidoPorId = Integer.parseInt(scanner.nextLine());

        Optional<Pedido> pedido = buscarPedidoPorId(pedidoPorId);
        pedido.ifPresent(System.out::println);
    }

    private Optional<Pedido> buscarPedidoPorId(int id){
        return service.buscarPedidoPorId(id);
    }

    public void atualizarPedido() {
        
    }
}
