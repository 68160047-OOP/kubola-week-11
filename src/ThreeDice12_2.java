public class ThreeDice12_2 {
   public static void main(String[] args) {
       Dice12_2 d1 = new Dice12_2();
       Dice12_2 d2 = new Dice12_2();
       Dice12_2 d3 = new Dice12_2();
       d1.roll(); d2.roll(); d3.roll();


       System.out.println("Dice: " + d1.value + " " + d2.value + " " + d3.value);


       if ((d1.value == d2.value && d2.value == d3.value) ||
               (d1.value % 2 != 0 && d2.value % 2 != 0 && d3.value % 2 != 0) ||
               (d1.value % 2 == 0 && d2.value % 2 == 0 && d3.value % 2 == 0))
           System.out.println("Result: Win");
       else System.out.println("Result: Lose");
   }
}
