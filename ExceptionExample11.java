class ExceptionExample11{
	public static void main(String[] args) {
		System.out.println("start");
		try{
			System.out.println("try block 1");
			try{
				System.out.println("inner try block ");
				System.out.println(args[0]);
			}
			catch(NullPointerException npe){
				System.out.println("NullPointerException handled in inner catch block");
			}
		}
		catch(ArithmeticException ae){
			System.out.println("ArithmeticException handled in catch block 1");
		}
		catch(ArrayIndexOutOfBoundsException are){
			System.out.println("ArrayIndexOutOfBoundsException handled in catch block 2");
		}
		System.out.println("ends");
	}
}