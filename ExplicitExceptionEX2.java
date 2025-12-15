//prgm for Explicit Type Exception.
class ExplicitExceptionEX2{
	public static void main(String[] args) {
		System.out.println("start");
		Object obj=new String("String object");
		System.out.println("Object : "+obj);
		StringBuffer str=null;
		try{
		 str=checkCastedObject(obj);
		System.out.println("STR : "+str);
		throw new ClassCastException("obj is not of StringBuffer type.");
	}
	catch(ClassCastException cce){
			System.out.println("ClassCastException handled");
			System.out.println(cce.getMessage());
		}
		System.out.println("End");
		
	}
	public static StringBuffer checkCastedObject(Object obj){
		if (obj instanceof StringBuffer) {
			return(StringBuffer) obj;
		}
		
	}
}