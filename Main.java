import java.util.Scanner;

/**
 * Main class - Interactive Music Playlist Manager
 * Provides a menu-driven interface to manage music playlists
 */
public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static MusicPlaylist playlist;

    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("*** WELCOME TO MUSIC PLAYLIST MANAGER ***");
        System.out.println("=".repeat(60));

        System.out.print("\nEnter playlist name: ");
        String playlistName = scanner.nextLine();
        playlist = new MusicPlaylist(playlistName);

        // Add some sample songs for demonstration
        addSampleSongs();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("\nEnter your choice: ");

            switch (choice) {
                case 1:
                    addSongMenu();
                    break;
                case 2:
                    removeSongMenu();
                    break;
                case 3:
                    playlist.displayPlaylist();
                    break;
                case 4:
                    searchMenu();
                    break;
                case 5:
                    playlist.playCurrentSong();
                    break;
                case 6:
                    playlist.playNext();
                    break;
                case 7:
                    playlist.playPrevious();
                    break;
                case 8:
                    playlist.shuffle();
                    break;
                case 9:
                    playlistInfo();
                    break;
                case 10:
                    clearPlaylistMenu();
                    break;
                case 0:
                    running = false;
                    System.out.println("\nThank you for using Music Playlist Manager!");
                    System.out.println("Keep the music playing!\n");
                    break;
                default:
                    System.out.println("[X] Invalid choice! Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MENU");
        System.out.println("=".repeat(60));
        System.out.println("1.  [+] Add Song");
        System.out.println("2.  [-] Remove Song");
        System.out.println("3.  [*] Display Playlist");
        System.out.println("4.  [?] Search Songs");
        System.out.println("5.  [>] Play Current Song");
        System.out.println("6.  [>>] Play Next Song");
        System.out.println("7.  [<<] Play Previous Song");
        System.out.println("8.  [~] Shuffle Playlist");
        System.out.println("9.  [i] Playlist Info");
        System.out.println("10. [D] Clear Playlist");
        System.out.println("0.  [X] Exit");
        System.out.println("=".repeat(60));
    }

    private static void addSongMenu() {
        System.out.println("\n--- Add Song ---");
        System.out.print("Enter song title: ");
        String title = scanner.nextLine();

        System.out.print("Enter artist name: ");
        String artist = scanner.nextLine();

        System.out.print("Enter album name: ");
        String album = scanner.nextLine();

        int duration = getIntInput("Enter duration in seconds: ");

        Song song = new Song(title, artist, album, duration);

        System.out.println("\n1. Add to end");
        System.out.println("2. Add at specific position");
        int choice = getIntInput("Choose option: ");

        if (choice == 1) {
            playlist.addSong(song);
        } else if (choice == 2) {
            int position = getIntInput("Enter position (1 to " + (playlist.getSize() + 1) + "): ");
            playlist.addSongAtPosition(song, position);
        } else {
            System.out.println("[X] Invalid option!");
        }
    }

    private static void removeSongMenu() {
        if (playlist.isEmpty()) {
            System.out.println("[X] Playlist is empty!");
            return;
        }

        System.out.println("\n--- Remove Song ---");
        System.out.print("Enter song title to remove: ");
        String title = scanner.nextLine();
        playlist.removeSong(title);
    }

    private static void searchMenu() {
        if (playlist.isEmpty()) {
            System.out.println("[X] Playlist is empty!");
            return;
        }

        System.out.println("\n--- Search Songs ---");
        System.out.println("1. Search by Title");
        System.out.println("2. Search by Artist");
        int choice = getIntInput("Choose option: ");

        if (choice == 1) {
            System.out.print("Enter title keyword: ");
            String keyword = scanner.nextLine();
            playlist.searchByTitle(keyword);
        } else if (choice == 2) {
            System.out.print("Enter artist name: ");
            String artist = scanner.nextLine();
            playlist.searchByArtist(artist);
        } else {
            System.out.println("[X] Invalid option!");
        }
    }

    private static void playlistInfo() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("[i] PLAYLIST INFORMATION");
        System.out.println("=".repeat(60));
        System.out.println("Total Songs: " + playlist.getSize());
        System.out.println("Total Duration: " + playlist.getTotalDuration());
        System.out.println("=".repeat(60));
    }

    private static void clearPlaylistMenu() {
        if (playlist.isEmpty()) {
            System.out.println("[X] Playlist is already empty!");
            return;
        }

        System.out.print("\nAre you sure you want to clear the entire playlist? (yes/no): ");
        String confirm = scanner.nextLine();
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            playlist.clearPlaylist();
        } else {
            System.out.println("[OK] Clear operation cancelled.");
        }
    }

    private static void addSampleSongs() {
        System.out.println("\n[*] Loading sample songs...");
        playlist.addSong(new Song("Shape of You", "Ed Sheeran", "Divide", 233));
        playlist.addSong(new Song("Blinding Lights", "The Weeknd", "After Hours", 200));
        playlist.addSong(new Song("Levitating", "Dua Lipa", "Future Nostalgia", 203));
        playlist.addSong(new Song("Bohemian Rhapsody", "Queen", "A Night at the Opera", 354));
        playlist.addSong(new Song("Hotel California", "Eagles", "Hotel California", 391));
        System.out.println("[OK] Sample songs loaded successfully!");
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("[X] Invalid input! Please enter a number.");
            }
        }
    }
}
