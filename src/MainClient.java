public class MainClient {


    public static void main(String[] args) {


        try {
            // Creazione client
            Client client = new Client();


            // Connessione server
            client.connetti("localhost", 5000);


            // Invio messaggio
            client.scrivi("Ciao! Dal client");


            // Ricezione risposta
            String risposta = client.leggi();
            System.out.println("Il server dice: " + risposta);




            // Chiusura connessione
            client.chiudi();


        } catch (Exception e) {
            System.out.println("Errore all'interno client");
        }
    }
}



