class ExceptionExample14{
	public static void main(String[] args) {
		System.out.println("Start");
		try{
			System.out.println("Try block");
			System.out.println(10/0);
		}
		catch(ArithmeticException ae){
			System.out.println("catch block");
			String str=null;
			str.length();//CTE Exception occcured in catch block we cant handled.
		}
		catch(Exception e){
			System.out.println("catch block 2");
		}
		finally{
			System.out.println("Finally block");
		}
		System.out.println("Ends");
	}
}