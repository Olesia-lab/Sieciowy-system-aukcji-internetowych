package server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.LinkedBlockingQueue;

//Jedno połączenie TCP z klientem
public class SesjaKlienta {
    private final Socket gniazdo;
    private final LinkedBlockingQueue<Polecenie> polecenia;
    private final LinkedBlockingQueue<String> doWyslania = new LinkedBlockingQueue<>();

    public SesjaKlienta(Socket gniazdo, LinkedBlockingQueue<Polecenie> polecenia) {
        this.gniazdo = gniazdo;
        this.polecenia = polecenia;
    }

    public void uruchom() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                wysylajLinie();
            }
        }, "zapis-" + gniazdo.getPort()).start();

        new Thread(new Runnable() {
            @Override
            public void run() {
                czytajLinie();
            }
        }, "odczyt-" + gniazdo.getPort()).start();
    }

    private void czytajLinie() {
        try {
            BufferedReader wejscie = new BufferedReader(
                    new InputStreamReader(gniazdo.getInputStream(), StandardCharsets.UTF_8));
            String linia;
            while ((linia = wejscie.readLine()) != null) {
                // Na razie pokazujemy tylko nazwę polecenia, bez loginu i hasła.
                String nazwa = linia.split("\\|", 2)[0];
                polecenia.add(new Polecenie() {
                    @Override
                    public void wykonaj(SystemAukcyjny system) {
                        System.out.println("Odebrano polecenie: " + nazwa);
                    }
                });
            }
        } catch (IOException e) {
            if (!gniazdo.isClosed()) {
                System.err.println("Przerwano odczyt: " + e.getMessage());
                zamknij();
            }
        } finally {
            zakonczWysylanie();
        }
    }

    //Dodaje odpowiedź do kolejki tylko tego klienta
    public void wyslij(String linia) {
        doWyslania.add(linia);
    }

    private void wysylajLinie() {
        try {
            BufferedWriter wyjscie = new BufferedWriter(
                    new OutputStreamWriter(gniazdo.getOutputStream(), StandardCharsets.UTF_8));
            while (true) {
                String linia = doWyslania.take();
                if (linia.isEmpty()) {
                    return;
                }
                wyjscie.write(linia);
                wyjscie.newLine();
                wyjscie.flush();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            if (!gniazdo.isClosed()) {
                System.err.println("Przerwano zapis: " + e.getMessage());
            }
        } finally {
            zamknij();
        }
    }

    //Pozwala wysłać ostatnie odpowiedzi po zakończeniu odczytu
    void zakonczWysylanie() {
        doWyslania.add("");
    }

    //Zamknięcie gniazda budzi readLine(), pusty tekst budzi take()
    public void zamknij() {
        try {
            gniazdo.close();
        } catch (IOException e) {
            System.err.println("Blad zamkniecia gniazda: " + e.getMessage());
        }
        zakonczWysylanie();
    }
}
