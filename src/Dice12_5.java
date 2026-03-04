public class Dice12_5 {
   private int value;
   public Dice12_5() {
       roll();
   }


   public void roll() {
       value = (int)(Math.random() * 6) + 1;
   }


   public int getValue() {
       return value;
   }
}

