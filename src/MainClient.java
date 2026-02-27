import java.util.Scanner;

public class MainClient {

    public static void main(String[] args) {

        Client client = new Client();
        Scanner scanner = new Scanner(System.in);

        try {

            System.out.println("Inserisci host:");
            String host = scanner.nextLine();

            client.connetti(host, 5000);

            System.out.println("Inserisci messaggio:");
            String messaggio = scanner.nextLine();

            client.scrivi(messaggio);

            String risposta = client.leggi();
            System.out.println("Il server dice: " + risposta);

        } catch (Exception e) {
            System.out.println("Errore nel client: " + e.getMessage());
        } finally {
            client.chiudi();
            scanner.close();
        }
    }
}
