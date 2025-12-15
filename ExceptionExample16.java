class ExceptionExample16{
	public static void main(String[] args) {
		System.out.println("Start");
		try{
			System.out.println("Try block");
			try{
				System.out.println("Inner try block ");
				System.out.println(args[0]);
			}
			catch(ArrayIndexOutOfBoundsException are){
				System.out.println("ArrayIndexOutOfBoundsException handled in inner block");
				String str=null;
				str.length();
			}
		}
		catch(ArithmeticException ae){
			System.out.println("ArithmeticException catch block 1");
			String str=null;
			str.length();//CTE Exception occcured in catch block we cant handled.
		}
		catch(NullPointerException npe){
			System.out.println(" NullPointerException catch block 2");
		}
		finally{
			System.out.println("Finally block");
		}
		System.out.println("Ends");
	}
}