class ExceptionExample17{
	public static void main(String[] args) {
		System.out.println("Start");
		try{
			System.out.println("Try block 1");
			try{
				System.out.println(" inner try block ");
			    System.out.println(args[0]);
			}
			catch(ArrayIndexOutOfBoundsException are){
				System.out.println("Inner Catch block");
				String str=null;
				str.length();
			}
			finally{
				System.out.println("Inner finally block");
			}
		}
		catch(ArithmeticException ae){
			System.out.println("ArithmeticException catch block 1");
		}
		catch(NullPointerException npe){
				System.out.println("NullPointerException catch block 2");
			}
		finally{
			System.out.println("Finally block");
		}
		System.out.println("Ends");
	}
}