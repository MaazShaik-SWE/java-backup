package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Stringstreameg {
	public static void main(String[] args) {
		List<String> fruits=Arrays.asList("apple","mango","banana","orange","grapes","pears","pappaya","watermelon","orange");
		 fruits.stream()
		     .filter(x-> x.contains("n"))
		     .map(String::toUpperCase)
		     .distinct()
		     .sorted()
		     .limit(3)
		     .skip(1)
		     
		     .forEach(System.out::println);
          System.out.println("===========================");
          
          List<String>  sfruits=fruits.stream().filter(x -> x.endsWith("s")).collect(Collectors.toList());
          sfruits.stream().forEach(System.out::println);
          
          String findFirst=fruits.stream().findFirst().get();
          Optional<String> findany=fruits.stream().findAny();
          
		 boolean anyMatch =fruits.stream().anyMatch(x -> x.startsWith("a"));
		 boolean allmatch =fruits.stream().allMatch(x -> x.length()>2);
		 boolean nonmatch=fruits.stream().noneMatch(x -> x.contains("z"));
	}

}
