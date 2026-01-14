package javarevision;
abstract class Bank{
	abstract void credit();
	abstract void debit();
}
class HDFC extends Bank{
	public void credit() {
		System.out.println("The HDDFC credit");
		}
	public void debit() {
		System.out.println("HDFFC debit");
	}
}
public class Abstract {
 public static void main(String args[]) {
	 HDFC obj = new HDFC();
	 obj.credit();
	 obj.debit();
 }
}
