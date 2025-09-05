public class Podcast {
    
    private String titel;
    private String moderator;
    private int folgeNr;
    private int dauer;

    public Podcast(String titel, String moderator,int folgeNr, int dauer){
        this.titel = titel;
        this.moderator = moderator;
        this.folgeNr = folgeNr;
        this.dauer = dauer;
    }

    public String getTitel() {
        return titel;
    }

    public String getModerator() {
        return moderator;
    }

    public int getFolgeNr() {
        return folgeNr;
    }

    public int getDauer() {
        return dauer;
    }

    @Override
    public String toString() {
        int minuten = dauer / 60;
        int sekunden = dauer % 60;
        return "\"" + titel + "\" moderiert von " + moderator + ", FolgeNr: " + folgeNr +" (" + minuten + ":" + String.format("%02d", sekunden) + ")";
    }

}
