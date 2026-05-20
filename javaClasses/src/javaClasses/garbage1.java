package javaClasses;

class Employee {

	int id;
	String name;
	

protected void finalize() throws Throwable{
	System.out.println("finalize method called");
	
}

}
 class garbage1 {

 void main() {
	 System.out.println("Main method started");
	 
	 Employee a1 = new Employee();
		Employee b2 = new Employee();
		Employee c = new Employee();
		
		
		System.out.println(a1);
		System.out.println(b2);
		System.out.println(c);
		
	a1=b2;
	c=a1;
		
		
		System.gc();
		

	}

}
