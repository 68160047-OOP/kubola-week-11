public class Customer8 {
   private int id;
   private Fullname8 name;
   private String tel;


   public void setId(int id) { this.id = id; }
   public int getId() { return id; }
   public void setName(Fullname8 name) { this.name = name; }
   public Fullname8 getName() { return name; }
   public void setTel(String t) { this.tel = t; }
   public String getTel() { return tel; }


   public void display() {
       System.out.print(id + " ");
       name.display(); 
       System.out.println(" " + tel);
   }
}

