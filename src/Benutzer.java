import java.util.ArrayList;
import java.util.List;

public class Benutzer {
    String name;
    List<Playlist> playlistListe = new ArrayList<>();

    public Benutzer(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Playlist getPlaylistListe(int index) {
        if (index >= 0 && index < playlistListe.size()) {
            return playlistListe.get(index);
        }
        return null;
    }

    public void playlistHinzufügen(Playlist p){
        playlistListe.add(p);
    }

    public void allePlaylistListeAnzeigen(){
        if (playlistListe.isEmpty()) {
            System.out.println("Keine PayList vorhanden");
        }
        else{
            for (int i = 0; i < playlistListe.size(); i++) {
                System.out.println(i+1 +". " + playlistListe.get(i).getName());
            }
        }
    }

    

    @Override
    public String toString() {
        return "Benutzer: " + name;
    }
}
