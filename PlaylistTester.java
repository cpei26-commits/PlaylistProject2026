/**
 * Sample of a tester file for the Playlist class. This file should demonstrate all the capability of your
 * playlist in the main method. You don't need to follow the testing specifications of this exactly
 * if you want to write your own separate tester instead.
 * Note that there's no need for a Scanner in this project-- all of the playlist can be 'hardcoded' into main.
 * @author
 * @version
 */
public class PlaylistTester {
    public static void main(String[] args) {
        System.out.println("Initializing a Playlist...\n");
        //Make your playlist here

        Playlist playlist = new Playlist();

        System.out.println("Adding songs to the Playlist...\n");
        /**
         * Add some songs here. Note that the format for adding a Song to a Playlist p
         * is something like...
         * p.addSong(new Song(..., ..., ...))
         */

        playlist.addSong(new Song("Song1", "Artist1", 210));
        playlist.addSong(new Song("Song2", "Artist2", 180));
        playlist.addSong(new Song("Song3", "Artist3", 240));
        playlist.addSong(new Song("Song4", "Artist4", 150));
        playlist.addSong(new Song("Song5", "Artist5", 250));




        System.out.println("Printing the songs...\n");
        //Print out all the songs in the playlist to verify it's working correctly
        playlist.printSongs();

        

        System.out.println("\nLiking the songs in position X, Y, Z, etc....\n");
        //Once your songs are 'liked', this should be reflected in the next printout



        playlist.likeSong(1); // Liking Song2
        playlist.likeSong(3); // Liking Song4
    

        System.out.println("Printing the songs...\n");
        playlist.printSongs();
        


        System.out.println("\nRemoving the song in position A, B, C, etc...\n");

        playlist.removeSong(2); // Removing Song3

        System.out.println("Printing the songs...\n");
        playlist.printSongs();


        System.out.println("\nPrinting only the liked songs...\n");
        //Your Playlist should be able to do this without looping while in main!

        playlist.printLikedSongs();

        System.out.println("\nPrinting the total duration of all songs...\n");
        //Note that the format should look something like minutes:seconds
        int totalDuration = playlist.getTotalDuration();
        System.out.println("Total Duration: " + totalDuration + "\n");


        System.out.println("\nRemoving all unliked songs from the playlist...\n");
        //This should be doable with a single method call
        playlist.removeUnlikedSongs();


        System.out.println("Printing all songs...\n");

        //This should now look like only the liked songs list from before
        playlist.printSongs();

    }

}
