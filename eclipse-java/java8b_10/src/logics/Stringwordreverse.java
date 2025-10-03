package logics;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Stringwordreverse {
	public static void main(String[] args) {
		String name="TEJA IT YOUR JAVA STOP";
		 List<String> input=Arrays.asList(name.split(" "));
		 
		 input.stream().forEach(System .out ::println);
		 // teja=ajet
		 //it =ti
		 //your=ruoy
		 //java=avaj
		 //stop=pots
		 
		 System.out.println("==========================");
		 
		 String reverse =input.stream().map(val -> new StringBuilder(val).reverse()).collect(Collectors.joining(" "));
		 System.out.println(reverse);
	}

}
