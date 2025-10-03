package datatypes;

public class NotificationUtil {
	public static  Notification createNotificationobject(String type) {
		Notification obj=null;
		
		switch(type){ //type=sms,push,mail..
		
		
		case "Sms":
			obj=new Sms();
			break;
		case "Push"	 :
			obj=new Push();
			break;
		case "Mail":
			obj=new Mail();
			break;
		case "Whatsup":
			obj=new Whatsup();
			break;
		default:
			break;
			
		
	}
		return obj;

}
}
