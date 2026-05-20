/**
 * File for a Song class to be used in the Playlist Project
 * @author
 * @version
 */
public class Song {
    //Fields-- what information do we want each Song to store?
    private String name;
    private String artist;
    private int duration; // duration in seconds
    private boolean liked;




    /**
     * Constructor-- what information needs to be given to make a Song?
     * How will you handle 'liked' songs? It makes sense for a Song not be 'liked' by default
     */
    public Song(String n, String a, int d) {
        name = n;
        artist = a;
        duration = d;
        liked = false;


    }



     /**
      * Methods-- what will you want each Song to do?
      * Consider all the getter methods (getName, getArtist, etc.)
      * You should probably have a toString method to be able to get the information for the full
      * song easily as well!
      * What kind of mutator (setter) methods will you need?
      */

    public String getName() {
        return name;
    }
    public String getArtist() {
        return artist;
    }
    public int getDuration() {
        return duration;
    }

    public void like() {
        liked = !liked;
    }

    public boolean isLiked() {
        return liked;
    }

    public String toString() {
    String s = name + " by " + artist + " (" + duration + " seconds)";
    if(liked){
        s += " -- liked";

    }
    return s;
    }
}

