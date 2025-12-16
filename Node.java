/**
 * Node class for the linked list structure
 * Each node contains a Song and a reference to the next node
 */
public class Node {
    Song song;
    Node next;

    // Constructor
    public Node(Song song) {
        this.song = song;
        this.next = null;
    }
}
