package org.inheritance;

public class ChildClass extends ParentClass {

	@Override
	public void run() {
		System.out.println("Bike Running");
	}

public static void main(String[] args) {
	ChildClass c = new ChildClass();
	c.run();
}
}
