package server.server;

// Wspólny typ zadań, które jeden wykonawca pobiera z kolejki serwera
public interface Polecenie {
    void wykonaj(SystemAukcyjny system);
}
