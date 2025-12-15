class ExceptionExample8{
	public static void main(String[] args) {
		System.out.println("start");
	try{
		System.out.println("Try block 1");
	    System.out.println(10/0);
	}
	catch(ArithmeticException ae){
		System.out.println("ArithmeticException handled in catch block 1");
		System.out.println(args[0]);//CTE
	}
	catch(ArrayIndexOutOfBoundsException are){
		System.out.println("ArrayIndexOutOfBoundsException handled in catch block 2");
	}
	}
}