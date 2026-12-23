public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist qazaq = new Artist("Dala Sound", "indie", 2021);
        Artist invalidArtist = new Artist("   ", "", 1800);

        Song s1 = new Song("Night Bus", aru, 185);
        Song s2 = new Song("Salima", aru, 210);
        Song s3 = new Song("Steppe Wind", qazaq, 245);
        Song s4 = new Song("Late Tram", qazaq, 160);
        Song invalidSong = new Song("", null, -5);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();

        Playlist mainList = new Playlist("Evening Mix", 10);
        Playlist backupList = new Playlist("Shared", 5);

        mainList.add(s1);
        mainList.add(s2);
        mainList.add(s3);
        mainList.add(s4);

        backupList.add(s2);
        backupList.add(s4);

        mainList.playAll();
        mainList.playAll();
        mainList.playAll();

        s2.like();
        s2.like();
        s1.like();
        backupList.playAll();
        s2.like();

        System.out.println("--- Reports ---");
        mainList.printReport();
        backupList.printReport();

        System.out.println();
        System.out.println("Shared song plays in mainList: " + mainList.get(1).getPlays());
        System.out.println("Shared song plays in backupList: " + backupList.get(0).getPlays());

        System.out.println("Move s3 up: " + mainList.moveUp(2));
        System.out.println("Removed from mainList: " + mainList.remove(3).getTitle());
        System.out.println("Most played in mainList: " + mainList.mostPlayed());

        Song[] snapshot = mainList.getSongs();
        Song firstBefore = mainList.get(0);
        snapshot[0] = null;
        System.out.println("Copy check -> playlist still has first song: " + (mainList.get(0) == firstBefore));
    }
}