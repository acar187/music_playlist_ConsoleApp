import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private String name;
    private List<Song> songListe = new ArrayList<>();
    private List<Podcast> podcastListe = new ArrayList<>();

    public Playlist(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void songHinzufuegen(Song song){
        songListe.add(song);
        System.out.println("Song zu Playlist hinzugefügt");
    }

    public void podcastHinzufuegen(Podcast podcast){
        podcastListe.add(podcast);
        System.out.println("Podcast zu Playlist hinzugefügt");
    }
     
    public void allSongListeAnzeigen(){
        System.out.println("\n===Alle Songs===");
        if (songListe.isEmpty()) {
            System.out.println("Playlist ist leer.");
        }else{   
        for (Song song : songListe) {
            System.out.println(song);
            }
        }
        System.out.println();
    }

    public void allPodcastListeAnzeigen(){
        System.out.println("\n===Alle Podcasts===");
        if (podcastListe.isEmpty()) {
            System.out.println("Playlist ist leer.");
        }else{   
        for (Podcast podcast : podcastListe) {
            System.out.println(podcast);
            }
        }
        System.out.println();
    }

    public int gesamtDauer(){
        int gesamtDauer = 0;
        for (Song song : songListe) {
            gesamtDauer += song.getDauer();
        }
        for (Podcast podcast : podcastListe) {
            gesamtDauer += podcast.getDauer();
        }

        return gesamtDauer;
    }


    public boolean songEntfernen(String titel){
        for (Song song : songListe) {
            if (song.getTitel().equalsIgnoreCase(titel)) {
                songListe.remove(song);
                return true;
            }
        }
        for (Podcast pc : podcastListe) {
            if (pc.getTitel().equalsIgnoreCase(titel)) {
                podcastListe.remove(pc);
                return true;
            }
        }
        return false;
    }

    public void playlistSpeichern(String dateiname){
        try (OutputStreamWriter ois = new OutputStreamWriter(new FileOutputStream(dateiname))) {
            for (Song song : songListe) {
                ois.write(song.getTitel() + ";" + song.getKuensteler() + ";" + song.getDauer() + "\n");  
            }
            System.out.println("Playlist gespeichert in " + dateiname);
        } catch (IOException e) {
            System.out.println("Datei konnte nicht abgespeichert werden: " + e.getMessage());
        }
    }

    public void playlistLaden(String dateiname){
        songListe.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(dateiname))) {
            String line;
            while ((line =reader.readLine()) != null)  {
                Object[] songArray = line.split(";");
                String t = (String)songArray[0];
                String k = (String)songArray[1];
                Integer d = Integer.valueOf((String) songArray[2]) ;
                songListe.add(new Song(t,k,d));
           }        
        
        } catch (IOException e) {
            System.out.println("Fehler bei laden: " + e.getMessage());
        }

    }
}
