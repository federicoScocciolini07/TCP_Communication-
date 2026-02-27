import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.BindException;
import java.net.Socket;

public class MainServer {

    public static void main(String[] args) {

        Server server = null;

        try {

            server = new Server(5000);

            while (true) {

                Socket socket = server.attendiClient();
                System.out.println("Client connesso");

                DataInputStream in = new DataInputStream(socket.getInputStream());
                DataOutputStream out = new DataOutputStream(socket.getOutputStream());

                String messaggio = in.readUTF();
                System.out.println("Client dice: " + messaggio);

                out.writeUTF("Risposta del server: " + messaggio.toUpperCase());
                out.flush();

                socket.close();
                System.out.println("Connessione chiusa con il client\n");
            }

        } catch (BindException e) {
            System.out.println("Porta già occupata! (scenario 3)");
        } catch (Exception e) {
            System.out.println("Errore nel server: " + e.getMessage());
        } finally {
            if (server != null)
                server.chiudi();
        }
    }
}