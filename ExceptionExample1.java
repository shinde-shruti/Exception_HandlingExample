//basic example of try_catch Block
class ExceptionExample1{
	public static void main(String[] args) {
		System.out.println("Starts");
		int [] arr ={10,20,30,40};
		try{
			System.out.println(arr.length);
		}
		catch(ArrayIndexOutOfBoundsException ae){
           System.out.println("ArrayIndexOutOfBoundsException Handled.");
		}
		System.out.println("Ends");
	}
}