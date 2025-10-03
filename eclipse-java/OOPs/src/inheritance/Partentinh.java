package inheritance;

public class Partentinh extends Grandparentinh {
   public void land() {
	   System.out.println("parent land..");
   }
  
   public void bike() {
	   System.out.println("parent bike");
   }public void house() {
	   System.out.println("parent house");
   }
                                   
   public void gold() {
	   System.out.println("parent gold..");
	   super.gold();
   }
   public static void main(String[] args) {
	   Partentinh p=new Partentinh();
	   p.land();
	   p.bike();
	   p.house();
	   
	   
	   p.gold();
}
}

