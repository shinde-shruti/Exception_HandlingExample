//prg using PrintStackTrace(): it is used to know the class name,colon,msg,chain of methodds
class ExceptionPrintStackTraceMethod{
	public static void main(String[] args) {
		try{
			System.out.println("Try block");
			String str=null;
			str.charAt(0);
		}catch(NullPointerException npe){
			System.out.println("Catch block");
			npe.printStackTrace();
		}
	}
}