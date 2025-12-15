class ExceptionExample7{
  public static void main(String[] args) {
	System.out.println("start");
	try{
		System.out.println("Try block 1");
	    System.out.println(10/0);
	}
	catch(NullPointerException npe){
		System.out.println("NullPointerException handled in catch block 1");
	}
	catch(ArithmeticException ae){
		System.out.println("ArithmeticException handled in catch block 2");
	}
	catch(Exception e){
		System.out.println("Exception handled in catch block 3");
	}
 }
}