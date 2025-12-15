//Prgm for Explicit exception.
class ExplicitExceptionEX1{
	public static void main(String[] args) {
		System.out.println("Start");
		try{
			throw new NullPointerException("Referance is pointing towards null.");
		 }
		 catch(NullPointerException npe){
		 	System.out.println("NullPointerException handled");
		 	System.out.println(npe.getMessage());
		 }
		 System.out.println("End");
	}
}