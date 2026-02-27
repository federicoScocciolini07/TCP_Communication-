import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {

    private Socket socket;
    private DataInputStream input;
    private DataOutputStream output;

    // Connessione al server
    public void connetti(String host, int porta) throws IOException {
        try {
            socket = new Socket(host, porta);
            input = new DataInputStream(socket.getInputStream());
            output = new DataOutputStream(socket.getOutputStream());
            System.out.println("Connesso al server");
        } catch (UnknownHostException e) {
            System.out.println("Host non trovato (es. locaost)");
            throw e;
        } catch (ConnectException e) {
            System.out.println("Server non attivo sulla porta " + porta);
            throw e;
        }
    }

    // Invio messaggio
    public void scrivi(String messaggio) throws IOException {
        output.writeUTF(messaggio);
        output.flush();
    }

    // Lettura risposta
    public String leggi() throws IOException {
        return input.readUTF();
    }

    // Chiusura connessione
    public void chiudi() {
        try {
            if (socket != null)
                socket.close();
            System.out.println("Connessione chiusa");
        } catch (IOException e) {
            System.out.println("Errore chiusura client");
        }
    }
}