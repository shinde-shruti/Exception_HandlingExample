class ExceptionExample5{
	public static void main(String[] args) {
		System.out.println("Start");
		try{
             System.out.println("try block 1");
             System.out.println(10/0);
		}
		catch(ArithmeticException ae){
			System.out.println("ArithmeticException catch block 1");
			System.out.println(args[0]);//cte
		}
		//we cant handled other catch block exception in other try catch block
		try{
			System.out.println("try block 2");
			System.out.println("hello".charAt(6));
			System.out.println();
		}
		catch(StringIndexOutOfBoundsException aie){
			System.out.println(" ArrayIndexOutOfBoundsException catch 2");
		}
		System.out.println("ends");
	}
}