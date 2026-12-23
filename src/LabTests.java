public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {

        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("artist valid fields", a.getName().equals("Aru Nova") && a.isActiveIn(2020));

        Song s = new Song("Track", a, 185);
        s.play();
        s.play();
        check("duration and like limit", s.duration().equals("3:05") && s.like() && s.like() && !s.like());

        Playlist p = new Playlist("Mix", 5);
        p.add(s);
        check("likeRate calculation", Math.abs(s.likeRate() - 1.0) < 0.0001 && p.getCount() == 1);


        Artist edgeArtist = new Artist("Edge", "rock", 1900);
        check("debutYear lower bound", edgeArtist.getDebutYear() == 1900 && edgeArtist.isActiveIn(1900));

        Playlist edgeList = new Playlist("EdgeList", 0);
        check("capacity clamped to 1", edgeList.getCapacity() == 1);

        Song edgeSong = new Song("Long", a, 3600);
        check("seconds upper bound", edgeSong.getSeconds() == 3600 && edgeSong.duration().equals("60:00"));


        Artist badArtist = new Artist(null, " ", 3000);
        check("invalid artist defaults", badArtist.getName().equals("Unknown artist")
                && badArtist.getGenre().equals("other") && badArtist.getDebutYear() == 0);

        Song badSong = new Song("", null, 0);
        check("invalid song defaults", badSong.getTitle().equals("Untitled")
                && badSong.getArtist().getName().equals("Unknown artist") && badSong.duration().equals("-:--"));

        check("duplicate and null rejected", !p.add(s) && !p.add(null) && p.remove(99) == null && !p.moveUp(0));


        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", p.get(0) == s);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
