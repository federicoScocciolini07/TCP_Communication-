import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket;

    public Server(int porta) throws IOException {
        serverSocket = new ServerSocket(porta);
        System.out.println("Server avviato sulla porta " + porta);
    }

    public Socket attendiClient() throws IOException {
        System.out.println("In attesa di connessione...");
        return serverSocket.accept();
    }

    public void chiudi() {
        try {
            if (serverSocket != null)
                serverSocket.close();
            System.out.println("Server chiuso");
        } catch (IOException e) {
            System.out.println("Errore chiusura server");
        }
    }
}