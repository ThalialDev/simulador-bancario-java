import controller.ContaController;
import repository.ContaRepository;
import service.ContaService;

public class Main {
    public static void main(String[] args) {
        ContaRepository repository = new ContaRepository();
        ContaService service = new ContaService(repository);
        ContaController controller = new ContaController(service);

        controller.iniciar();
    }
}