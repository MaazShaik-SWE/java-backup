package streams;
 //own defined ....finterface..
@FunctionalInterface
public interface Razopay {
	public String paymentprocess(String val);
	
	public static void main(String[] args) {
		Razopay  r=new Razopay () {

			@Override
			public String paymentprocess(String val) {
				//System.out.println(val);
				return val;
			}
		};

		 String result=r.paymentprocess("payment successfull");
		 System.out.println(result);
		    //System.out.println(r.paymentprocess("payment successfull") );
	
		
		 Razopay  r2=val -> val;  // lamda expression..
		 String val=r.paymentprocess("payment successfull ....2nd....");
		 System.out.println(val);

	}
}
			

			
	
	
	
	
	
	
	
	


