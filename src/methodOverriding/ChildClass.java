package methodOverriding;

public class ChildClass extends ParentClass{

	public void display() {
		System.out.println("This is Parent Class display method");
	}
	public void show() {
		System.out.println("This is Parent Class show method");
	}
	public static void main(String[] args) {
		ChildClass obj1 = new ChildClass();
		obj1.display();
		obj1.show();
		obj1.disp();
		
		ParentClass obj2 = new ParentClass();
		obj2.display();
		obj2.disp();
		
		ParentClass obj3 = new ChildClass();
		obj3.display();
		obj3.show();
	}
}
