package DAY3;

class User1{        
	String name;        
	int age;                      
	User1(){                
		name="Guest";                
		age=5;                
		System.out.println("Guest profile created");       
	}        
	
	User1(String name,int age){               
		this.name=name;                
		this.age=age;               
		System.out.println("User creaed :"+"name "+ name +" "+ "Age :"+age);        
	} 
} 
public class User { 
	public static void main(String[] args) {      
		User1 u1=new User1();        
		User1 u2=new User1("alice",25);       
	} 
}

