package velha.cliente;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.rmi.RemoteException;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class VelhaController {

    private final GameClientService client;

    public VelhaController(GameClientService client) {
        this.client = client;
    }

    @GetMapping("/estado")
    public EstadoDTO estado() throws RemoteException {
        return client.getEstado();
    }

    @PostMapping("/jogar")
    public Map<String, Boolean> jogar(@RequestParam int pos) throws RemoteException {
        return Map.of("ok", client.jogar(pos));
    }

    @PostMapping("/reiniciar")
    public Map<String, Boolean> reiniciar() throws RemoteException {
        client.reiniciar();
        return Map.of("ok", true);
    }
}
