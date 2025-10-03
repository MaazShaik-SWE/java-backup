package second;

public class Newclass {
	//marker interface=which doesnt  contain any methods...but contain a piece of functionality without methods..
	//1...SErializable...
	// =convert object code to byte code-serialization.
	//=convert byte code to object code-deserialization..
	// our java code(object code)-byte code-machine(gives byte code results)
	//object code -byte code=serialization
	//again byte code -object code..
	
	//1...SErializable...=when we transfer data to multiple servers data has to be SErializable(object to byte)...
	//by adding keyword-transient and static data can not be serializable..
	//for data do not be mismatch in ser or de sera we have to use serailversionUiD..uid can be what ever we given
	//will be consider while converstions..
	
	
	//2...clonable..to copy objects while using clone()..it a marker interface..while using it class must be implemnts
	//to clonable interface..if not then it shows clone not support exception...
	//compare to shallow copy it gives better performance and less time execution...
	
	//deep copy=copying properties to properties..
	//shallow copy=copying object to object....
	 //this all copying is used if in our requirements we are using multiple times duplicate values...so 
	//it is better to copy dupliacte data rather than re initialize it many times...

}
