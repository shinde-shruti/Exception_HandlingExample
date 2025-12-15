class ExceptionExample13{
	public static void main(String[] args) {
		System.out.println("Start");
		try{
			System.out.println("Try block 1");
			try{
				System.out.println("Inner try block ");
				System.out.println(args[0]);
			}
			catch(Exception e){
				System.out.println("Exception handled in inner catch block");
				String [] arr =new String[-1];
			}
		}
		catch(ArithmeticException ae){
			System.out.println("ArithmeticException handled in catch block 1");
		}
		catch(RuntimeException re){
			System.out.println("RuntimeException handled in catch block 2");
		}
		System.out.println("Ends");
	}
}