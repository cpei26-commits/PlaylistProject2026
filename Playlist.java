import java.util.ArrayList;

/**
 * The Playlist class, which will keep track of a playlist of Song objects
 * Refer to the project description to make sure you have access to all available methods
 */
public class Playlist {
    /**
     * Fields-- This will likely just need to be the ArrayList of Songs. Reference our previous problems
     * (CarDealership, Zoo) for structure on how this will look
     */
    private ArrayList<Song> songs;

     /**
      * Constructor-- this doesn't need any parameters. You should just initialize the ArrayList and
      * then use additional methods to add Songs in one-by-one
      */

    public Playlist() {
        songs = new ArrayList<Song>();
    }


      

      /**
       * Methods-- Remember that you need to be able to complete all of the following:
       * Adding a song
       * 'liking' a song
       * Removing a specific song
       * Examining all Songs (a String return or void print makes sense here)
       * Examining a sublist of all liked songs
       * Determining the total duration of all songs
       * Removing all unliked songs from the playlist (careful with this one!)
       */
      public void addSong(Song toAdd) {
          songs.add(toAdd);
      }

      public void likeSong(int pos){
          songs.get(pos).like();
    }

       public void removeSong(int pos) {
          songs.remove(pos);
      }

      public void examine(){
        for(Song s : songs){
            System.out.println(s.toString());
        }
      }
public void printSongs() {
          for (Song song : songs) {
              System.out.println(song);
          }
      }
      

      public void removeUnlikedSongs() {
          songs.removeIf(song -> !song.isLiked());
      }

      public void printLikedSongs() {
          for (Song song : songs) {
              if (song.isLiked()) {
                  System.out.println(song);
              }
          }
      }

      public int getTotalDuration() {
          int totalSeconds = 0;
          for (Song song : songs) {
              totalSeconds += song.getDuration();
              
          }
          return totalSeconds;
          
      }

 



      




      
}
