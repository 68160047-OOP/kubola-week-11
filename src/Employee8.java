public class Employee8 {
   private int id;
   private Fullname8 name;
   private double salary;


   public void setId(int id) { this.id = id; }
   public int getId() { return id; }
   public void setName(Fullname8 name) { this.name = name; }
   public Fullname8 getName() { return name; }
   public void setSalary(double s) { this.salary = s; }
   public double getSalary() { return salary; }


   public void display() {
       System.out.print(id + " ");
       name.display();
       System.out.println(" " + salary);
   }
}

