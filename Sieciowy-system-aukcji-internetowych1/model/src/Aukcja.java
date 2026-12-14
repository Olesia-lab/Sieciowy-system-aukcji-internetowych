package server.model.src;
import server.model.src.Konto;
import java.util.ArrayList;

public class Aukcja {
    Konto wlasciciel;
    int id;
    String tytul;
    String opis;
    String kategoria;
    long cenaGr;
    long startGr;
    long koniecMs;
    Konto lider;
    boolean aktywna;
    ArrayList<Oferta> oferty;

    public int getId() {
        return id;
    }
    public Konto getWlasciciel() {
        return wlasciciel;
    }
    public String getTytul() {
        return tytul;
    }
    public String getOpis() {
        return opis;
    }
    public String getKategoria() {
        return kategoria;
    }
    public Konto getLider() {
        return lider;
    }
    public long getCenaGr() {
        return cenaGr;
    }
    public long getStartGr() {
        return startGr;
    }
    public long getKoniecMs() {
        return koniecMs;
    }
    public ArrayList<Oferta> getOferty() {
        return oferty;
    }

    public void Aukcja (int id, Konto wlasciciel, String tytul, String opis, String kategoria, long startGr, long koniecMs){}
    public boolean zlozOferte(Konto autor, long kwotaGr, long terazMs){
        return true;
    }
    private boolean czyKwotaWystarcza(long kwotaGr){
        return true;
    }
    public boolean zamknij(long terazMs){
        return true;
    }
    public boolean czyAktywna(){
        return true;
    }

}
