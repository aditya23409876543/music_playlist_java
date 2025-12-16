/**
 * Song class represents a music track with its properties
 */
public class Song {
    private String title;
    private String artist;
    private String album;
    private int duration; // in seconds
    
    // Constructor
    public Song(String title, String artist, String album, int duration) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.duration = duration;
    }
    
    // Getters
    public String getTitle() {
        return title;
    }
    
    public String getArtist() {
        return artist;
    }
    
    public String getAlbum() {
        return album;
    }
    
    public int getDuration() {
        return duration;
    }
    
    // Setters
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setArtist(String artist) {
        this.artist = artist;
    }
    
    public void setAlbum(String album) {
        this.album = album;
    }
    
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    // Format duration from seconds to MM:SS
    public String getFormattedDuration() {
        int minutes = duration / 60;
        int seconds = duration % 60;
        return String.format("%d:%02d", minutes, seconds);
    }
    
    @Override
    public String toString() {
        return String.format("%-30s | %-20s | %-20s | %s", 
                            title, artist, album, getFormattedDuration());
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Song song = (Song) obj;
        return title.equalsIgnoreCase(song.title) && 
               artist.equalsIgnoreCase(song.artist);
    }
}
