import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private static List<Benutzer> benutzerListe = new ArrayList<>();
    private static Benutzer aktiverBenutzer = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Hauptmenü ===");
            System.out.println("1. Benutzer anlegen");
            System.out.println("2. Benutzer auswählen");
            System.out.println("3. Alle Benutzer anzeigen");
            System.out.println("4. Playlists des aktiven Benutzers verwalten");
            System.out.println("0. Beenden");
            System.out.print("Auswahl: ");
            int wahl = scanner.nextInt();
            scanner.nextLine();

            switch (wahl) {
                case 1 -> benutzerAnlegen(scanner);
                case 2 -> benutzerAuswaehlen(scanner);
                case 3 -> alleBenutzerAnzeigen();
                case 4 -> playlistVerwaltung(scanner);
                case 0 -> running = false;
                default -> System.out.println("❌ Ungültige Auswahl!");
            }
        }

        scanner.close();
        System.out.println("Programm beendet.");
    }

    private static void benutzerAnlegen(Scanner scanner) {
        System.out.print("Name des Benutzers: ");
        String name = scanner.nextLine();
        Benutzer b = new Benutzer(name);
        benutzerListe.add(b);
        System.out.println("✅ Benutzer '" + name + "' angelegt.");
    }

    private static void benutzerAuswaehlen(Scanner scanner) {
        if (benutzerListe.isEmpty()) {
            System.out.println("❌ Keine Benutzer vorhanden.");
            return;
        }
        System.out.println("=== Benutzerliste ===");
        for (int i = 0; i < benutzerListe.size(); i++) {
            System.out.println((i + 1) + ". " + benutzerListe.get(i).getName());
        }
        System.out.print("Benutzer wählen: ");
        int auswahl = scanner.nextInt();
        scanner.nextLine();

        if (auswahl > 0 && auswahl <= benutzerListe.size()) {
            aktiverBenutzer = benutzerListe.get(auswahl - 1);
            System.out.println("👉 Aktiver Benutzer: " + aktiverBenutzer.getName());
        } else {
            System.out.println("❌ Ungültige Auswahl.");
        }
    }

    private static void alleBenutzerAnzeigen() {
        if (benutzerListe.isEmpty()) {
            System.out.println("❌ Keine Benutzer vorhanden.");
        } else {
            for (Benutzer b : benutzerListe) {
                System.out.println("- " + b.getName());
            }
        }
    }

    private static void playlistVerwaltung(Scanner scanner) {
        if (aktiverBenutzer == null) {
            System.out.println("❌ Kein Benutzer ausgewählt.");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n=== Playlist-Verwaltung für " + aktiverBenutzer.getName() + " ===");
            System.out.println("1. Neue Playlist anlegen");
            System.out.println("2. Playlist auswählen");
            System.out.println("3. Alle Playlists anzeigen");
            System.out.println("0. Zurück");
            System.out.print("Auswahl: ");
            int wahl = scanner.nextInt();
            scanner.nextLine();

            switch (wahl) {
                case 1 -> {
                    System.out.print("Name der Playlist: ");
                    String pname = scanner.nextLine();
                    Playlist p = new Playlist(pname);
                    aktiverBenutzer.playlistHinzufügen(p);
                    System.out.println("✅ Playlist '" + pname + "' erstellt.");
                }
                case 2 -> playlistAuswaehlen(scanner);
                case 3 -> aktiverBenutzer.allePlaylistListeAnzeigen();
                case 0 -> running = false;
                default -> System.out.println("❌ Ungültige Auswahl!");
            }
        }
    }

    private static void playlistAuswaehlen(Scanner scanner) {
        aktiverBenutzer.allePlaylistListeAnzeigen();
        System.out.print("Welche Playlist wählen? ");
        int index = scanner.nextInt();
        scanner.nextLine();
        Playlist ausgewaehlt = aktiverBenutzer.getPlaylistListe(index - 1);

        if (ausgewaehlt == null) {
            System.out.println("❌ Ungültige Auswahl.");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n=== Playlist-Menü: " + ausgewaehlt.getName() + " ===");
            System.out.println("1. Song hinzufügen");
            System.out.println("2. Podcast hinzufügen");
            System.out.println("3. Songs anzeigen");
            System.out.println("4. Podcasts anzeigen");
            System.out.println("5. Song löschen");
            System.out.println("6. Podcast löschen");
            System.out.println("7. Gesamtdauer anzeigen");
            System.out.println("0. Zurück");
            System.out.print("Auswahl: ");
            int wahl = scanner.nextInt();
            scanner.nextLine();

            switch (wahl) {
                case 1 -> {
                    System.out.print("Songtitel: ");
                    String titel = scanner.nextLine();
                    System.out.print("Künstler: ");
                    String kuenstler = scanner.nextLine();
                    System.out.print("Dauer (in Minuten): ");
                    int dauer = scanner.nextInt();
                    scanner.nextLine();
                    ausgewaehlt.songHinzufuegen(new Song(titel, kuenstler, dauer));
                }
                case 2 -> {
                    System.out.print("Podcasttitel: ");
                    String titel = scanner.nextLine();
                    System.out.print("Moderator: ");
                    String moderator = scanner.nextLine();
                    System.out.print("Folgenummer: ");
                    int folgeNr = scanner.nextInt();
                    System.out.print("Dauer (in Minuten): ");
                    int dauer = scanner.nextInt();
                    scanner.nextLine();
                    ausgewaehlt.podcastHinzufuegen(new Podcast(titel, moderator, folgeNr, dauer));
                }
                case 3 -> ausgewaehlt.allSongListeAnzeigen();
                case 4 -> ausgewaehlt.allPodcastListeAnzeigen();
                case 5 -> {
                    System.out.print("Titel des Songs zum Löschen: ");
                    String titel = scanner.nextLine();
                    ausgewaehlt.songEntfernen(titel);
                }
                case 6 -> {
                    System.out.print("Titel des Podcasts zum Löschen: ");
                    String titel = scanner.nextLine();
                    ausgewaehlt.songEntfernen(titel);
                }
                case 7 -> System.out.println("Gesamtdauer: " + ausgewaehlt.gesamtDauer() + " Minuten");
                case 0 -> running = false;
                default -> System.out.println("❌ Ungültige Auswahl!");
            }
        }
    }
}