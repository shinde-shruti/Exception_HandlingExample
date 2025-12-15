//
class ExceptionToStringMethod{
	public static void main(String[] args) {
		try{
			System.out.println("Try block");
			System.out.println(args[0]);
		}catch(ArrayIndexOutOfBoundsException are){
			System.out.println("Catch blockssss");
			System.out.println(are);
			System.out.println(are.toString());
		}
	}
}