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

    public void cadastrar(String cliente, String descricao, double valor){
        if (cliente == null || cliente.isEmpty() || cliente.trim().length() < 3) {
            throw new IllegalArgumentException("Cliente tem nome inválido");
        }

        if (descricao == null || descricao.isEmpty() || cliente.trim().length() < 5) {
            throw new IllegalArgumentException("Descrição inválida");
        }

        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        StatusPedido statusPedido = StatusPedido.CRIADO;

        Pedido pedido = new Pedido(cliente, descricao, valor, statusPedido);
        repository.salvar(pedido);
    }

    public List<Pedido> listarPedidos(){
        return repository.listarTodos();
    }

    public Optional<Pedido> buscarPedidoPorId(int id){
        return repository.buscarPorId(id);
    }

    public boolean atualizarPedido(Pedido pedido){
        return repository.atualizar(pedido);
    }

    public boolean removerPedido(int id){
        return repository.deletar(id);
    }

    public void marcarComoPago(Pedido pedido){
        StatusPedido status = pedido.getStatus();

        if (status == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Não é possível pagar pedidos cancelados");
        }

        pedido.setStatus(StatusPedido.PAGO);
    }

    public void marcarComoEnviado(Pedido pedido){
        StatusPedido status = pedido.getStatus();

        if (status == StatusPedido.CANCELADO) {
            throw new IllegalArgumentException("Não é possível pagar pedidos cancelados");
        }

        if (!(status == StatusPedido.PAGO)) {
            throw new IllegalArgumentException("Não é possivel enviar um pedido antes de paga-lo");
        }

        pedido.setStatus(StatusPedido.PAGO);
    }

    public void cancelarPedido(Pedido pedido){
        pedido.setStatus(StatusPedido.CANCELADO);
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