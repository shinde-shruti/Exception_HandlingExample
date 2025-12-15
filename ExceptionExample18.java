//Using getMesssage() method to give the msg Why exception occcured
import java.util.Scanner;
class ExceptionExampleGetMessage18{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		m1(sc.nextInt(),sc.nextInt());
	}
	public  static void m1(int num1,int num2){
		System.out.println("Start");
		try{
			System.out.println("try block");
			if(num2==0){
				//it throw arithmetic Exception using throw keyword
				throw new ArithmeticException("/BY ZERO");
			}
			System.out.println(num1/num2);
		}
		catch(ArithmeticException ae){
			System.out.println("ArithmeticException handled in catch block");
			System.out.println(ae.getClass().getName()+" : "+ae.getMessage());
		}
		System.out.println("Ends");
	}
}