package server.server;

import java.net.Socket;
import java.util.concurrent.LinkedBlockingQueue;

public class SesjaKlienta {

    private Socket gniazdo;
    private LinkedBlockingQueue<Polecenie> polecenia;

    public SesjaKlienta(Socket gniazdo, LinkedBlockingQueue<Polecenie> polecenia) {
        this.gniazdo = gniazdo;
        this.polecenia = polecenia;
    }

    // Uruchomienie obsługi klienta
    public void uruchom() {

    }

    // Odczytywanie wiadomości od klienta
    private void czytajLinie() {

    }

    // Wysyłanie wiadomości do klienta
    public void wyslij(String linia) {

    }

    // Zamykanie połączenia
    public void zamknij() {

    }
}
