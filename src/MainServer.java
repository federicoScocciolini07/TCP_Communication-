import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;


public class MainServer {


    public static void main(String[] args) {


        try {
            // Creazione server sulla porta 5000
            Server server = new Server(5000);


            while (true) {
                // Attesa della connessione di un client
                Socket socket = server.attendiClient();
                System.out.println("Client connesso");


                // Stream utile alla ricezione e all'invio di dati
                DataInputStream in = new DataInputStream(socket.getInputStream());
                DataOutputStream out = new DataOutputStream(socket.getOutputStream());


                // Lettura del messaggio inviato dal client
                String messaggio = in.readUTF();
                System.out.println("Client dice: " + messaggio);


                // Invio della risposta al client
                out.writeUTF("Risposta del server: " + messaggio.toUpperCase());


                // Chiusura della connessione
                socket.close();
            }


        } catch (Exception e) {
            System.out.println("Errore nel server");
        }
    }
}







