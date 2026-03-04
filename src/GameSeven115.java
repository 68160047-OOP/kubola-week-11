public class GameSeven115 {
	   private Dice d1;
	   private Dice d2;
	   private int total;
	   
	   public void GameSeven() {
		   d1 = new Dice();
		   d2 = new Dice();
	   }
	   
	   public void play() {
                  rollDices();
		   
		   showDiceScore();
		   
		   addDiceScore();


		   showGameResult();
	   }
	   private void rollDices() {
		   d1.Dice();
		   d2.Dice();
	   }
	   private void showDiceScore() {
		   System.out.println(d1.score() + " " + d2.score());
	   }
	   private void addDiceScore() {
		   
		   total = d1.score + d2.score;
	   }
	   private void showGameResult() {
			if (total == 7)
				System.out.println("You win.");
			else
				System.out.println("You lose."); 
	   }
}

