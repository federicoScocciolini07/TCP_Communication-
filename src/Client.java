import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;


public class Client {


    private Socket socket;
    private DataInputStream input;
    private DataOutputStream output;


    // Connessione al server
    public void connetti(String host, int porta) throws IOException {
        socket = new Socket(host, porta);
        input = new DataInputStream(socket.getInputStream());
        output = new DataOutputStream(socket.getOutputStream());
    }


    // Invio messaggio al server
    public void scrivi(String messaggio) throws IOException {
        output.writeUTF(messaggio);
    }


    // Lettura risposta del server
    public String leggi() throws IOException {
        return input.readUTF();
    }


    // Chiusura connessione
    public void chiudi() throws IOException {
        socket.close();
    }
}






