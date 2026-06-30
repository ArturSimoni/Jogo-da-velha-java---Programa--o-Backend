package velha.cliente;

import velha.comum.VelhaInterface;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

@Service
public class GameClientService {

    @Value("${velha.host:localhost}")
    private String host;

    @Value("${velha.rmiPort:1099}")
    private int rmiPort;

    @Value("${velha.nome:Jogador}")
    private String nome;

    private VelhaInterface jogo;
    private int meuId;

    @PostConstruct
    public void conectar() throws Exception {
        Registry registry = LocateRegistry.getRegistry(host, rmiPort);
        jogo = (VelhaInterface) registry.lookup("Velha");
        meuId = jogo.conectarJogador(nome);
        System.out.println("Conectado como jogador " + meuId);
    }

    public EstadoDTO getEstado() throws RemoteException {
        EstadoDTO dto = new EstadoDTO();
        dto.tabuleiro = jogo.getTabuleiro();
        dto.vez = jogo.getJogadorDaVez();
        dto.status = jogo.getStatusJogo();
        dto.meuId = meuId;
        dto.meuNome = nome;
        dto.simbolo = meuId == 1 ? "X" : (meuId == 2 ? "O" : "");
        dto.nomeJogador1 = jogo.getNomeJogador(1);
        dto.nomeJogador2 = jogo.getNomeJogador(2);
        dto.nomeAdversario = meuId == 1 ? dto.nomeJogador2 : dto.nomeJogador1;
        return dto;
    }

    public boolean jogar(int posicao) throws RemoteException {
        return jogo.jogar(meuId, posicao);
    }

    public void reiniciar() throws RemoteException {
        jogo.reiniciar();
    }
}
