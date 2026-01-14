package javarevision;

public class Encapsulation {
	private String name;
	private int age;
	
	public  String getName() {
		return name;
		}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public static void main(String args[]) {
		Encapsulation obj = new Encapsulation();
		obj.setName("Ganes");
		obj.setAge(25);
		System.out.println(obj.getName());
		System.out.println(obj.getAge());
		
	}

}
