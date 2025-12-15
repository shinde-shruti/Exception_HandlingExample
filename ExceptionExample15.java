class ExceptionExample15{
	public static void main(String[] args) {
		System.out.println("Start");
		try{
			System.out.println("Try block 1");
			System.out.println(10/0);
		}
		catch(ArithmeticException ae){
			System.out.println("catch block 1");
			try{
				System.out.println("Inner try block");
				System.out.println(args[0]);//CTE it cant handled 
			}
			catch(NullPointerException npe){
				System.out.println("Inner catch block");
			}
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("catch block 2");
		}
		finally{
			System.out.println("Finally block");
		}
		System.out.println("Ends");
	}
}