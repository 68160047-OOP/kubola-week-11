public class Bottle14 {
   int capacity;
   int waterVolume;


   public Bottle14(int capacity, int waterVolume) {
       this.capacity = capacity;
       this.waterVolume = waterVolume;
   }


   public void filled() {
       waterVolume = capacity;
   }


   public void pourAll(Bottle14 b) {
       b.addWaterVolume(waterVolume);
       waterVolume = 0;
   }


   public void pourAll() {
       waterVolume = 0;
   }


   private void addWaterVolume(int wv) {
       waterVolume = waterVolume + wv;
   }


   public void pourUntilFull(Bottle14 b) {
       waterVolume = waterVolume - (b.capacity - b.waterVolume);
       b.waterVolume = b.capacity;
   }


   public void showInfo() {
       System.out.println("Bottle: " + capacity + " litre, Water volume: " + waterVolume + " litre.");
   }
}
