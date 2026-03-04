public class TestBottle14 {
   public static void main(String[] args) {
       // สร้างวัตถุขวดน้ำ b1 ขนาด 3 ลิตร และ b2 ขนาด 5 ลิตร ตามโจทย์
       Bottle14 b1 = new Bottle14(3, 0);
       Bottle14 b2 = new Bottle14(5, 0);


       System.out.println("---------- Start ----------");
       b1.showInfo();
       b2.showInfo();


       System.out.println("---- After fill bottle b2 (5L) ----");
       b1.showInfo();
       b2.showInfo();


       b2.pourUntilFull(b1);
       System.out.println("---- After pour bottle b2 to b1 until full ----");
       b1.showInfo();
       b2.showInfo();
   }
}
