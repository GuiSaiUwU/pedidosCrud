package repository;

import entidades.Pedido;

import javax.swing.text.html.Option;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PedidoRepositoryMemoria implements IPedidoRepository {
    private final Map<Integer, Pedido> pedidos = new HashMap<>();

    @Override
    public Pedido salvar(Pedido pedido) {
        pedidos.put(pedido.getId(), pedido);
        return pedido;
    }

    @Override
    public List<Pedido> listarTodos() {
        return pedidos.values().stream().toList();
    }

    @Override
    public Optional<Pedido> buscarPorId(int id) {
        return Optional.ofNullable(pedidos.get(id));
    }

    @Override
    public boolean atualizar(Pedido pedido) {
        Pedido pedidoAAtualizar = pedidos.get(pedido.getId());
        if (pedidoAAtualizar == null) {
            return false;
        }

        pedidos.put(pedido.getId(), pedidoAAtualizar);
        return true;
    }

    @Override
    public boolean deletar(int id) {
        Pedido pedidoADeletar =  pedidos.get(id);
        if (pedidoADeletar == null) {
            return false;
        }

        pedidos.remove(id);
        return true;
    }

    @Override
    public int contar() {
        return pedidos.size();
    }
}
