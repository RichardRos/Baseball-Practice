public class PlayerDriver {
    public static void main(String[] args){

        Player p1 = new Player("Derek", "Yankees", 0.310, 90 );
        CleanupHitter c1 = new CleanupHitter("Babe", "Red Sox", 0.342, 85, "Home Run swing", 10 );
        Pitch pp1 = new Pitch("Fastball", 95, 30);


        System.out.println("Regular Player:");
        System.out.println(p1);
        System.out.println();
        System.out.println("Cleanup Hitter:");
        System.out.println(c1);
        System.out.println();
        c1.bat(pp1);

    }
}
