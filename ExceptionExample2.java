class ExceptionExample2 {
	public static void main(String[] args) {
		System.out.println("Start");
		try{
			System.out.println("try");
			System.out.println(10/0);
		}
		catch(ArithmeticException ae){
			System.out.println("catch ");
		}
		System.out.println("Ends");
	}
}