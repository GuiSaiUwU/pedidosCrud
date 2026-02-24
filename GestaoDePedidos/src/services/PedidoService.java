package services;

import entidades.Pedido;
import entidades.StatusPedido;
import repository.IPedidoRepository;

import java.util.List;
import java.util.Optional;

public class PedidoService {
    private final IPedidoRepository repository;
    public PedidoService(IPedidoRepository repository) {
        this.repository = repository;
    }

    public boolean validarPedido(String cliente, String descricao, double valor) {
        if (cliente == null || cliente.isEmpty() || cliente.trim().length() < 3) {
            System.out.println("Cliente tem nome inválido");
            return false;
        }

        if (descricao == null || descricao.isEmpty() || cliente.trim().length() < 5) {
            System.out.println("Descrição inválida");
            return false;
        }

        if (valor <= 0) {
            System.out.println("Valor inválido");
            return false;
        }

        return true;
    }

    public void cadastrarPedido(String cliente, String descricao, double valor){
        if (validarPedido(cliente, descricao, valor)) {
            StatusPedido statusPedido = StatusPedido.CRIADO;
            Pedido pedido = new Pedido(cliente, descricao, valor, statusPedido);
            repository.salvar(pedido);
        }
    }

    public List<Pedido> listarPedidos(){
        return repository.listarTodos();
    }

    public Optional<Pedido> buscarPedidoPorId(int id){
        return repository.buscarPorId(id);
    }

    public boolean atualizarPedido(Pedido pedido, String cliente, String descricao, double valor){
        if (validarPedido(cliente, descricao, valor)) {
            pedido.setCliente(cliente);
            pedido.setDescricao(descricao);
            pedido.setValor(valor);
            return repository.atualizar(pedido);
        }
        return false;
    }

    public boolean removerPedido(int id){
        Optional<Pedido> pedido = buscarPedidoPorId(id);
        if (pedido.isPresent()) {
            if (pedido.get().getStatus() != StatusPedido.ENVIADO) {
                return repository.deletar(id);
            }
        }

        System.out.println("Não é possivel remover um pedido já enviado");
        return false;
    }

    public void marcarComoPago(Pedido pedido){
        StatusPedido status = pedido.getStatus();

        if (status == StatusPedido.CANCELADO) {
            System.out.println("Não é possível pagar pedidos cancelados");
            return;
        }

        pedido.setStatus(StatusPedido.PAGO);
        repository.salvar(pedido);
    }

    public void marcarComoEnviado(Pedido pedido){
        StatusPedido status = pedido.getStatus();

        if (status == StatusPedido.CANCELADO) {
            System.out.println("Não é possível pagar pedidos cancelados");
            return;
        }

        if (!(status == StatusPedido.PAGO)) {
            System.out.println("Não é possivel enviar um pedido antes de paga-lo");
            return;
        }

        pedido.setStatus(StatusPedido.ENVIADO);
        repository.salvar(pedido);
    }

    public void cancelarPedido(Pedido pedido){
        if (pedido.getStatus().equals(StatusPedido.ENVIADO)) {
            System.out.println("Não pode ser cancelado um pedido já enviado");
            return;
        }
        pedido.setStatus(StatusPedido.CANCELADO);
        repository.salvar(pedido);
    }

// Métodos:
// - cadastrarPedido()
// - listarPedidos()
// - buscarPedidoPorId()
// - atualizarPedido()
// - removerPedido()
// - marcarComoPago()
// - marcarComoEnviado()
// - cancelarPedido()
}