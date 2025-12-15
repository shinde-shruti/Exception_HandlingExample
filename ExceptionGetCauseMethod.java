class ExceptionGetCauseMethod{
	public static void main(String[] args) {
		try{
			System.out.println("Try");
			m1();
		}catch(Exception e){
			System.out.println("Catch Block");
			System.out.println(e.getCause());
			}
		}
	
		public static void m1(){
			System.out.println("m1() start");
			try{
				System.out.println("m1() try");
				System.out.println(10/0);
			}
			catch(ArithmeticException ae){
				System.out.println("m1() catch block");
				throw new RuntimeException("Something went wrong ");
			}
			System.out.println("m1() end");
		}
		
}