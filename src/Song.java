public class Song{
    private String titel;
    private String kuensteler;
    private int dauer;

    public Song(String titel, String kuenstler, int dauer){
        this.titel = titel;
        this.kuensteler = kuenstler;
        this.dauer = dauer;
    }

    public int getDauer() {
        return dauer;
    }
    public String getTitel() {
        return titel;
    }

    public String getKuensteler() {
        return kuensteler;
    }

    @Override
    public String toString() {
        int minuten = dauer / 60;
        int sekunden = dauer % 60;
        return "\"" + titel + "\" von " + kuensteler +" (" + minuten + ":" + String.format("%02d", sekunden) + ")";
    }
}