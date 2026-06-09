package DAY4;

class Notification{
    String message="Default notification";
}

class Pushnotification extends Notification{
    String message="push notification from whstp";  
    
    void notification() {
            System.out.println("child message :"+message);
            System.out.println("parent message :"+super.message);
    }
}


public class Supervariable {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Pushnotification p=new Pushnotification();                
        p.notification();   

	}

}
