public class GameSeven114 {
   private Dice d1;
   private Dice d2;
   private int total;
   
   public GameSeven114() {
	   d1 = new Dice();
	   d2 = new Dice();
   }
   
   public void play() {
	   d1.Dice();
	   d2.Dice();
	   
	   System.out.println(d1.score + " " + d2.score);
		
		total = d1.score + d2.score;
		
		if (total == 7)
			System.out.println("You win.");
		else
			System.out.println("You lose.");
	   
   }
}

