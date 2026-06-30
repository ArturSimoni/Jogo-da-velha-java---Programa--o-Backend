package velha.comum;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface VelhaInterface extends Remote {
    int conectarJogador(String nome) throws RemoteException;
    String[] getTabuleiro() throws RemoteException;
    boolean jogar(int jogadorId, int posicao) throws RemoteException;
    int getJogadorDaVez() throws RemoteException;
    String getStatusJogo() throws RemoteException;
    String getNomeJogador(int jogadorId) throws RemoteException;
    void reiniciar() throws RemoteException;
}
