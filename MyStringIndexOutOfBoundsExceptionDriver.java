//prgm for own StringIndexOutOfBoundsException & Own NullPointerException.
class MyStringIndexOutOfBoundsException extends IndexOutOfBoundsException{
	MyStringIndexOutOfBoundsException(String msg){
         super(msg);
	}
}
class MyNullPointerException extends RuntimeException{
       MyNullPointerException(String msg){
            super(msg);
       }
}

class MyString{
	char [] arr;
	MyString(String str){
       arr=new char[str.length()];
       for (int i=0;i<str.length() ;i++ ) {
       	    arr[i]=str.charAt(i);
       } 
	}
	public String toString(){
		return new String(arr);
	}
	public char charAt(int index){
		if (arr==null) 
			throw new MyNullPointerException("ref is null");
        if (index<0 || index>=arr.length)
        	throw new MyStringIndexOutOfBoundsException("Index "+index+" out of bounds for length "+arr.length);
           return arr[index];
		
	}
}
class MyStringIndexOutOfBoundsExceptionDriver{
	public static void main(String[] args) {
		String obj=new String("SHRUTI");

		MyString str=new MyString(obj);
		System.out.println(str);
		System.out.println(str.charAt(8));
		str=null;
		if (str==null) {
			throw new MyNullPointerException("ref is null");
		}
		System.out.println(str.charAt(1));

	}
}