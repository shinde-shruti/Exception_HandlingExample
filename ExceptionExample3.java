class  ExceptionExample3{
	public static void main(String[] args) {
		try{
			System.out.println("try");
			System.out.println(10/0);
		}
		catch(ArithmeticException ar){
			System.out.println(" ArithmeticException catch 1");
			try{
				System.out.println("Inner try");
				System.out.println(args[0]);
			}
			catch(NullPointerException npe){
				System.out.println("NullPointerException inner catch");
			}
			catch(ArrayIndexOutOfBoundsException aie){
				System.out.println("ArrayIndexOutOfBoundsException catch 2");
			}
		}
	}
}