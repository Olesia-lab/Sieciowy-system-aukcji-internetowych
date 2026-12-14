package server.model.src;

public class Konto {
    String login;
    String rola;
    boolean zablokowane;

    public String getLogin() {
        return login;
    }
    public String getRola() {
        return rola;
    }
    public void Konto (String login, String haslo, String rola){}
    public static Konto utworz (String login, String haslo, String rola){
        return null;
    }
    public void sprawdzHaslo(String haslo){}
    public boolean czyAdmin(){
        return true;
    }
    public void zablokuj(){}
    public boolean czyZablokowane(){
        return true;
    }

}
