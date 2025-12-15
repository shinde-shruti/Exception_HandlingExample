class ExceptionExample10{
	public static void main(String[] args) {
		System.out.println("start");
		try{
			System.out.println("try block 1");
			System.out.println(10/0);
			try{
				System.out.println("iiner try block ");
				System.out.println(args[0]);//try block can handled only one exception 
				//they skip all stmt after the first exception...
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