//prgm using getStackTrace() : it is used to know the StackTrace element
class ExceptionGetStackTraceMethod{
	public static void main(String[] args) {
		try{
			System.out.println("Try");
			m1();
		}catch(ArithmeticException ae){
			System.out.println("Catch Block");
			StackTraceElement[] arr=ae.getStackTrace();
			for(StackTraceElement ele:arr){
				System.out.println(ele);
			}
		}
	}
		public static void m1(){
			m2();
		}
		public static void m2(){
			System.out.println(10/0);
		}
	
}