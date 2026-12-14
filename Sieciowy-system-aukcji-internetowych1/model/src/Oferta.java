package server.model.src;
import server.model.src.Konto;
public class Oferta {
    Konto autor;
    long kwotaGr;
    long czasMs;

    public Konto getAutor() {
        return autor;
    }
    public long getKwotaGr() {
        return kwotaGr;
    }
    public long getCzasMs() {
        return czasMs;
    }
    public void Oferta (Konto autor, long kwotaGr, long czasMs){}
}
