package datatypes;

public class FactoryDesign {
	Notification notificationobj=null;
	public FactoryDesign(String type) {   //constructor
		 notificationobj=NotificationUtil.createNotificationobject(type);
		                     
	}
	public void send() {                          //one instance method..
		notificationobj.sendNotification();
	}

}
