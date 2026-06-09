package DAY3;

public class constructor {
	  constructor(){               
		  System.out.println("welcome to java");               
		  System.out.println("default");        
		  }     
	  constructor(int a,int b){               
		  System.out.println("2 parameter ");       
		  }        
	  constructor(String s){                
		  System.out.println("one parameter");        
		  }        
	  constructor(int a,String f){                
		  System.out.println("mixed parameter");                  
		  }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  constructor  c=new constructor ();              
		  constructor c1=new constructor (2,"roshan");              
		  constructor c2=new constructor (2,5);                
		  constructor c3=new constructor ("raghu");
	}

}
