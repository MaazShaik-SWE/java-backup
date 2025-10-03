package logics;

public class PrintnoswithoutFORLOOP {
	
		
		public static void printno(int i) {
			
		
		
		if(i<=10) {  //if condition
			System.out.println(i);
			printno(i+1); //if doeent have ++/-- soo...
			
		}
	}
		public static void main(String[] args) {
			printno(1);

}
}
