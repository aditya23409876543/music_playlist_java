import java.util.Random;

/**
 * MusicPlaylist class manages a playlist using a singly linked list
 * Provides operations like add, remove, search, display, and shuffle
 */
public class MusicPlaylist {
    private Node head;
    private Node currentSong;
    private int size;
    private String playlistName;

    // Constructor
    public MusicPlaylist(String playlistName) {
        this.playlistName = playlistName;
        this.head = null;
        this.currentSong = null;
        this.size = 0;
    }

    // Add song to the end of the playlist
    public void addSong(Song song) {
        Node newNode = new Node(song);

        if (head == null) {
            head = newNode;
            currentSong = head;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
        System.out.println("[OK] Added: " + song.getTitle() + " by " + song.getArtist());
    }

    // Add song at a specific position (1-indexed)
    public void addSongAtPosition(Song song, int position) {
        if (position < 1 || position > size + 1) {
            System.out.println("[X] Invalid position! Please enter a position between 1 and " + (size + 1));
            return;
        }

        Node newNode = new Node(song);

        if (position == 1) {
            newNode.next = head;
            head = newNode;
            if (currentSong == null) {
                currentSong = head;
            }
        } else {
            Node temp = head;
            for (int i = 1; i < position - 1; i++) {
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
        }
        size++;
        System.out.println("[OK] Added: " + song.getTitle() + " at position " + position);
    }

    // Remove song by title
    public boolean removeSong(String title) {
        if (head == null) {
            System.out.println("[X] Playlist is empty!");
            return false;
        }

        // If head needs to be removed
        if (head.song.getTitle().equalsIgnoreCase(title)) {
            if (currentSong == head) {
                currentSong = head.next;
            }
            head = head.next;
            size--;
            System.out.println("[OK] Removed: " + title);
            return true;
        }

        // Search for the song to remove
        Node temp = head;
        while (temp.next != null) {
            if (temp.next.song.getTitle().equalsIgnoreCase(title)) {
                if (currentSong == temp.next) {
                    currentSong = temp.next.next != null ? temp.next.next : head;
                }
                temp.next = temp.next.next;
                size--;
                System.out.println("[OK] Removed: " + title);
                return true;
            }
            temp = temp.next;
        }

        System.out.println("[X] Song not found: " + title);
        return false;
    }

    // Display all songs in the playlist
    public void displayPlaylist() {
        if (head == null) {
            System.out.println("\n[!] Playlist is empty!");
            return;
        }

        System.out.println("\n" + "=".repeat(100));
        System.out.println("*** " + playlistName.toUpperCase() + " (" + size + " songs) ***");
        System.out.println("=".repeat(100));
        System.out.printf("%-4s | %-30s | %-20s | %-20s | %-8s%n",
                "#", "Title", "Artist", "Album", "Duration");
        System.out.println("-".repeat(100));

        Node temp = head;
        int index = 1;
        while (temp != null) {
            String marker = (temp == currentSong) ? ">" : " ";
            System.out.printf("%s%-3d | %s%n", marker, index, temp.song.toString());
            temp = temp.next;
            index++;
        }
        System.out.println("=".repeat(100));
    }

    // Search for songs by title (partial match)
    public void searchByTitle(String keyword) {
        if (head == null) {
            System.out.println("[X] Playlist is empty!");
            return;
        }

        System.out.println("\n[?] Search results for: \"" + keyword + "\"");
        System.out.println("-".repeat(100));

        Node temp = head;
        int count = 0;
        while (temp != null) {
            if (temp.song.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println((count + 1) + ". " + temp.song.toString());
                count++;
            }
            temp = temp.next;
        }

        if (count == 0) {
            System.out.println("No songs found matching \"" + keyword + "\"");
        } else {
            System.out.println("-".repeat(100));
            System.out.println("Found " + count + " song(s)");
        }
    }

    // Search for songs by artist
    public void searchByArtist(String artist) {
        if (head == null) {
            System.out.println("[X] Playlist is empty!");
            return;
        }

        System.out.println("\n[?] Songs by: \"" + artist + "\"");
        System.out.println("-".repeat(100));

        Node temp = head;
        int count = 0;
        while (temp != null) {
            if (temp.song.getArtist().toLowerCase().contains(artist.toLowerCase())) {
                System.out.println((count + 1) + ". " + temp.song.toString());
                count++;
            }
            temp = temp.next;
        }

        if (count == 0) {
            System.out.println("No songs found by \"" + artist + "\"");
        } else {
            System.out.println("-".repeat(100));
            System.out.println("Found " + count + " song(s)");
        }
    }

    // Play current song
    public void playCurrentSong() {
        if (currentSong == null) {
            System.out.println("[X] No song to play!");
            return;
        }
        System.out.println("\n[>] Now Playing: " + currentSong.song.getTitle() +
                " by " + currentSong.song.getArtist());
    }

    // Play next song
    public void playNext() {
        if (currentSong == null || currentSong.next == null) {
            System.out.println("[X] No next song available!");
            return;
        }
        currentSong = currentSong.next;
        playCurrentSong();
    }

    // Play previous song
    public void playPrevious() {
        if (head == null || currentSong == head) {
            System.out.println("[X] No previous song available!");
            return;
        }

        Node temp = head;
        while (temp.next != currentSong) {
            temp = temp.next;
        }
        currentSong = temp;
        playCurrentSong();
    }

    // Shuffle the playlist
    public void shuffle() {
        if (head == null || size < 2) {
            System.out.println("[X] Not enough songs to shuffle!");
            return;
        }

        // Convert linked list to array
        Song[] songs = new Song[size];
        Node temp = head;
        int index = 0;
        while (temp != null) {
            songs[index++] = temp.song;
            temp = temp.next;
        }

        // Fisher-Yates shuffle algorithm
        Random random = new Random();
        for (int i = size - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Song tempSong = songs[i];
            songs[i] = songs[j];
            songs[j] = tempSong;
        }

        // Rebuild linked list with shuffled songs
        head = new Node(songs[0]);
        temp = head;
        for (int i = 1; i < size; i++) {
            temp.next = new Node(songs[i]);
            temp = temp.next;
        }
        currentSong = head;

        System.out.println("[OK] Playlist shuffled!");
    }

    // Get total duration of playlist
    public String getTotalDuration() {
        int totalSeconds = 0;
        Node temp = head;
        while (temp != null) {
            totalSeconds += temp.song.getDuration();
            temp = temp.next;
        }

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        if (hours > 0) {
            return String.format("%d:%02d:%02d", hours, minutes, seconds);
        } else {
            return String.format("%d:%02d", minutes, seconds);
        }
    }

    // Check if playlist is empty
    public boolean isEmpty() {
        return head == null;
    }

    // Get playlist size
    public int getSize() {
        return size;
    }

    // Clear the entire playlist
    public void clearPlaylist() {
        head = null;
        currentSong = null;
        size = 0;
        System.out.println("[OK] Playlist cleared!");
    }
}
