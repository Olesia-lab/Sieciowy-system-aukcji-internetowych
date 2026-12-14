package server.server;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.LinkedBlockingQueue;

public class Serwer { // Przyjmuje połączenia lokalne i uruchamia jednego wykonawcę poleceń
    private ServerSocket nasluch;
    private final LinkedBlockingQueue<Polecenie> kolejka = new LinkedBlockingQueue<>();
    private final SystemAukcyjny system;

    public Serwer(SystemAukcyjny system) {
        this.system = system;
    }

    public static void main(String[] args) throws IOException {
        int port;
        if (args.length == 0) {
            port = 5000;
        } else {
            port = Integer.parseInt(args[0]);
        }

        SystemAukcyjny system = new SystemAukcyjny();
        Serwer serwer = new Serwer(system);
        serwer.uruchom(port);
    }

    public void uruchom(int port) throws IOException {
        InetAddress adres = InetAddress.getByName("127.0.0.1");
        nasluch = new ServerSocket(port, 50, adres);
        try (ServerSocket otwarty = nasluch) {
            Thread wykonawca = new Thread(new Runnable() {
                @Override
                public void run() {
                    wykonujPolecenia();
                }
            }, "wykonawca");
            wykonawca.setDaemon(true);
            wykonawca.start();

            System.out.println("Serwer 127.0.0.1:" + otwarty.getLocalPort());
            przyjmujKlientow();
        }
    }

    private void przyjmujKlientow() throws IOException {
        while (true) {
            Socket gniazdo = nasluch.accept();
            SesjaKlienta sesja = new SesjaKlienta(gniazdo, kolejka);
            sesja.uruchom();
        }
    }

    private void wykonujPolecenia() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Polecenie nastepne = kolejka.take();
                nastepne.wykonaj(system);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (RuntimeException e) {
                // Błąd jednego zadania nie może zatrzymać całej kolejki.
                e.printStackTrace();
            }
        }
    }

}
