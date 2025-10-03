package streams;

@FunctionalInterface
public interface Functioalinterface {
	 public abstract void test1();
	 
	 default void test2() {
		 System.out.println("default test2 method");
		 
	 }
 default void test3() {
		 
	 }
 default void test4() {
	 
 }
 public static void test5() {
	 System.out.println("static test 5 method....");
 }
 public static void test6() {
	 
 }
	 public static void main(String[] args) {
		 Functioalinterface fi=new  Functioalinterface() { //ananymous type..have unique functionality..
                  
			 // providing implementation of interface...
			
			 @Override
			public void test1() {
				System.out.println("this is test1 method....");
			}	
		 };	
			
			 
		
		 
		 fi.test1();
		 fi.test2();
		 Functioalinterface.test5();
		 
	}

}
//1...fi=many default and static methods ...but only one abstract method..
//2..to achieve the functinality of functional interface..we use lamda exoression...
