# Music Playlist Manager - Java Project

## Overview
A comprehensive music playlist management system implemented in Java using **Singly Linked List** data structure. This project demonstrates core linked list operations and object-oriented programming concepts.

## Features

### Core Functionality
- **Add Songs**: Add songs to the end or at specific positions
- **Remove Songs**: Remove songs by title
- **Display Playlist**: View all songs with formatted output
- **Search**: Search songs by title or artist
- **Playback Controls**: Play current, next, or previous song
- **Shuffle**: Randomize playlist order using Fisher-Yates algorithm
- **Playlist Info**: View total songs and duration

### Data Structure
- **Singly Linked List**: Custom implementation without using Java Collections
- **Node-based**: Each node contains a Song object and reference to next node
- **Dynamic Size**: Playlist grows/shrinks dynamically

## Project Structure

```
music_playlist_java/
├── Song.java           # Song class with title, artist, album, duration
├── Node.java           # Linked list node class
├── MusicPlaylist.java  # Playlist operations and linked list logic
├── Main.java           # Interactive menu-driven interface
└── README.md           # This file
```

## Classes

### 1. Song.java
Represents a music track with properties:
- Title
- Artist
- Album
- Duration (in seconds)

Methods:
- Getters and setters
- `getFormattedDuration()`: Converts seconds to MM:SS format
- `toString()`: Formatted string representation
- `equals()`: Compare songs by title and artist

### 2. Node.java
Linked list node containing:
- `Song song`: The song data
- `Node next`: Reference to next node

### 3. MusicPlaylist.java
Manages the playlist using linked list operations:
- `addSong(Song)`: Add to end
- `addSongAtPosition(Song, int)`: Add at specific position
- `removeSong(String)`: Remove by title
- `displayPlaylist()`: Show all songs
- `searchByTitle(String)`: Search by title keyword
- `searchByArtist(String)`: Search by artist name
- `playCurrentSong()`: Display current song
- `playNext()`: Move to next song
- `playPrevious()`: Move to previous song
- `shuffle()`: Randomize playlist
- `getTotalDuration()`: Calculate total playlist duration
- `clearPlaylist()`: Remove all songs

### 4. Main.java
Interactive menu-driven interface with:
- User input handling
- Menu display
- Sample songs preloaded
- Error handling for invalid inputs

## How to Compile and Run

### Compilation
```bash
javac *.java
```

### Execution
```bash
java Main
```

## Usage Example

```
============================================================
*** WELCOME TO MUSIC PLAYLIST MANAGER ***
============================================================

Enter playlist name: My Favorites

[*] Loading sample songs...
[OK] Added: Shape of You by Ed Sheeran
[OK] Added: Blinding Lights by The Weeknd
[OK] Added: Levitating by Dua Lipa
[OK] Added: Bohemian Rhapsody by Queen
[OK] Added: Hotel California by Eagles
[OK] Sample songs loaded successfully!

============================================================
MENU
============================================================
1.  [+] Add Song
2.  [-] Remove Song
3.  [*] Display Playlist
4.  [?] Search Songs
5.  [>] Play Current Song
6.  [>>] Play Next Song
7.  [<<] Play Previous Song
8.  [~] Shuffle Playlist
9.  [i] Playlist Info
10. [D] Clear Playlist
0.  [X] Exit
============================================================

Enter your choice: 3
```

## Key Concepts Demonstrated

### Linked List Operations
1. **Insertion**: At end and at specific position
2. **Deletion**: By value (song title)
3. **Traversal**: Display and search operations
4. **Navigation**: Current, next, previous pointers

### OOP Concepts
- **Encapsulation**: Private fields with public methods
- **Abstraction**: Song and Node classes
- **Data Hiding**: Internal linked list structure hidden from user

### Algorithms
- **Fisher-Yates Shuffle**: O(n) randomization algorithm
- **Linear Search**: For finding songs
- **Sequential Insertion/Deletion**: O(n) operations

## Sample Output

```
====================================================================================================
*** MY FAVORITES (5 songs) ***
====================================================================================================
#    | Title                          | Artist               | Album                | Duration
----------------------------------------------------------------------------------------------------
>1   | Shape of You                   | Ed Sheeran           | Divide               | 3:53
 2   | Blinding Lights                | The Weeknd           | After Hours          | 3:20
 3   | Levitating                     | Dua Lipa             | Future Nostalgia     | 3:23
 4   | Bohemian Rhapsody              | Queen                | A Night at the Opera | 5:54
 5   | Hotel California               | Eagles               | Hotel California     | 6:31
====================================================================================================
```

## Time Complexity

| Operation | Time Complexity |
|-----------|----------------|
| Add to end | O(n) |
| Add at position | O(n) |
| Remove | O(n) |
| Search | O(n) |
| Display | O(n) |
| Shuffle | O(n) |
| Play next/previous | O(1) / O(n) |

## Future Enhancements

- Implement doubly linked list for O(1) previous song navigation
- Add circular linked list for continuous playback
- Save/load playlist from file
- Sort playlist by various criteria
- Create multiple playlists
- Add repeat and loop modes

## Author
Created as a Java mini project demonstrating linked list implementation.

## License
Free to use for educational purposes.
