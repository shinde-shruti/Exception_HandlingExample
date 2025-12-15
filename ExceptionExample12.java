class ExceptionExample12{
	public static void main(String[] args) {
		System.out.println("start");
		try{
			System.out.println("try block 1");
			try{
				System.out.println("inner try block ");
				System.out.println(args[0]);
			}
			catch(Exception npe){
				System.out.println("Exception handled in inner catch block");
				System.out.println(10/0);
			}
		}
		catch(ArithmeticException ae){
			System.out.println("ArithmeticException handled in catch block 1");
		}
		catch(RuntimeException re){
			System.out.println("RuntimeException handled in catch block 2");
		}
		System.out.println("ends");
	}
}