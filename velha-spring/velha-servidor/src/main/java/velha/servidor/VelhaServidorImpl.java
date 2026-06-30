package velha.servidor;

import velha.comum.VelhaInterface;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class VelhaServidorImpl extends UnicastRemoteObject implements VelhaInterface {

    private final String[] tabuleiro = new String[9];
    private int vez = 1;
    private String status = "AGUARDANDO";
    private String nomeJogador1 = null;
    private String nomeJogador2 = null;

    private static final int[][] COMBINACOES_VITORIA = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
            {0, 4, 8}, {2, 4, 6}
    };

    public VelhaServidorImpl() throws RemoteException {
        super();
        for (int i = 0; i < 9; i++) {
            tabuleiro[i] = "";
        }
    }

    @Override
    public synchronized int conectarJogador(String nome) throws RemoteException {
        if (nomeJogador1 == null) {
            nomeJogador1 = (nome == null || nome.isBlank()) ? "Jogador 1" : nome;
            return 1;
        } else if (nomeJogador2 == null) {
            nomeJogador2 = (nome == null || nome.isBlank()) ? "Jogador 2" : nome;
            status = "EM_ANDAMENTO";
            return 2;
        } else {
            return -1;
        }
    }

    @Override
    public synchronized String[] getTabuleiro() throws RemoteException {
        return tabuleiro.clone();
    }

    @Override
    public synchronized boolean jogar(int jogadorId, int posicao) throws RemoteException {
        if (!"EM_ANDAMENTO".equals(status)) return false;
        if (jogadorId != 1 && jogadorId != 2) return false;
        if (jogadorId != vez) return false;
        if (posicao < 0 || posicao > 8) return false;
        if (!tabuleiro[posicao].isEmpty()) return false;

        String simbolo = (jogadorId == 1) ? "X" : "O";
        tabuleiro[posicao] = simbolo;

        if (verificarVitoria(simbolo)) {
            status = (jogadorId == 1) ? "VITORIA_X" : "VITORIA_O";
        } else if (tabuleiroCheio()) {
            status = "EMPATE";
        } else {
            vez = (jogadorId == 1) ? 2 : 1;
        }
        return true;
    }

    @Override
    public synchronized int getJogadorDaVez() throws RemoteException {
        return vez;
    }

    @Override
    public synchronized String getStatusJogo() throws RemoteException {
        return status;
    }

    @Override
    public synchronized String getNomeJogador(int jogadorId) throws RemoteException {
        return jogadorId == 1 ? nomeJogador1 : nomeJogador2;
    }

    @Override
    public synchronized void reiniciar() throws RemoteException {
        for (int i = 0; i < 9; i++) {
            tabuleiro[i] = "";
        }
        vez = 1;
        status = (nomeJogador1 != null && nomeJogador2 != null) ? "EM_ANDAMENTO" : "AGUARDANDO";
    }

    private boolean verificarVitoria(String simbolo) {
        for (int[] combo : COMBINACOES_VITORIA) {
            if (tabuleiro[combo[0]].equals(simbolo)
                    && tabuleiro[combo[1]].equals(simbolo)
                    && tabuleiro[combo[2]].equals(simbolo)) {
                return true;
            }
        }
        return false;
    }

    private boolean tabuleiroCheio() {
        for (String casa : tabuleiro) {
            if (casa.isEmpty()) return false;
        }
        return true;
    }
}
