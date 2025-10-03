package logics;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;


public class OptionalTest {
	//optional is introduced to deal with null pointer exception...even though ..we get null pointer exc ..it will not raise exc but gives optional.empty result
	public static void main(String[] args) {
		String val=null; //handing null ptr using optional
		Optional<String> opt=Optional.ofNullable(val);
		System.out.println(opt);
		
		String data=null; //normal approach of handling null pointer exc
		
		if(data!=null) {
			System.out.println(data.toUpperCase());
		}else {
			System.out.println(" data is empty..");
			
		}
		
	List<Integer> list=Arrays.asList(1,2,55,66,77,88,99,22,33,55,42,35);
	             
		Optional<Integer> max=list.stream().filter(x -> x <100).max(Integer::compare);
		System.out.println(max);
		                                               //optional methods ...1=ifpresent,2..orelse..3..orelsethrow
		max.ifPresent(x -> System.out.println(x*10));
		
		if(max.isPresent()) {
			System.out.println(max.get());
		}
		Integer orElse=max.orElse(150);
		System.out.println(orElse);
		
		
		
    Integer v = max.orElseThrow(RuntimeException::new);
	System.out.println(v);
	}

}
