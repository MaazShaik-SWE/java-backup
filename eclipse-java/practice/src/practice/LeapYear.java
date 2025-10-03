package practice;

import java.util.Scanner;

public class LeapYear {
	public static void main(String[] args) {
		System.out.println("plz enter ");
		Scanner sc=new Scanner(System.in);
		int y=sc.nextInt();
		
		
		if(y % 4 == 0 ) {
			System.out.println("leap year");
			
		}else {
			System.out.println("not leap year");
		}
	}

}
