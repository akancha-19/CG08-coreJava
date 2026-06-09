package DAY3;
class Father
 {
	int money=90000;
	 String car="bmw";

	 void drinking() {
	 System.out.println("coffe");
	 }
}
class Son extends Father{
	 String cycle="pink";

	 void read() {
	 System.out.println("java");
	 }
	}

public class inheritance{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Father f=new Father();
		 f.drinking();
		 Son s=new Son();
		 System.out.println(s.money);
		 System.out.println(s.car);
		 s.drinking();
		 System.out.println(s.cycle);
		 s.read();


	}

}
