import controllers.PedidoController;
import repository.IPedidoRepository;
import repository.PedidoRepositoryMemoria;
import services.PedidoService;

public class LojaApp {
    public static void main(String[] args) {
        IPedidoRepository repository = new PedidoRepositoryMemoria();
        PedidoService service = new PedidoService(repository);
        PedidoController controller = new PedidoController(service);
        controller.executar();
    }
}