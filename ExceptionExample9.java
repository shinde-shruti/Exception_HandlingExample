class ExceptionExample9{
	public static void main(String[] args) {
    System.out.println("start");
	try{
		System.out.println("Try block 1");
	    System.out.println(10/0);
	}
	catch(ArithmeticException ae){
		System.out.println("ArithmeticException handled in catch block 1");
		try{
			System.out.println("Inner try block");
		    System.out.println(args[0]);//CTE the exception occured in catch block cant be propogeted.
		}
		catch(NullPointerException npe){
			System.out.println("NullPointerException handled in inner catch block ");
		}
	}
	catch(ArrayIndexOutOfBoundsException are){
		System.out.println("ArrayIndexOutOfBoundsException handled in catch block 2");
	}
	}
}