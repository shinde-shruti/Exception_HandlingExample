//using finalize() method can not handled exception
class student{
	String name;
	String id;

	student(String name,String id){
		this.name=name;
		this.id=id;
	}
	public String toString(){
		return id+":"+name;
	}
	//we cant override the finalize() method and we can not handled exception in finalize()
	public void finalize() throws Throwable{
		System.out.println("Object removed from heap.");
      try{
      	System.out.println(10/0);
      }
      catch(ArithmeticException ae){
         System.out.println("ArithmeticException handled");
      }
      
	}
}
class ExceptionExample4{
	public static void main(String[] args) {
		System.out.println("Start");
		student obj=new student("Ramesh kumar","STD123");
		System.out.println(obj);
		obj=null;
		System.gc();
		System.out.println("ENDS");
	}
}