package javarevision;

public class MethodOverloading {
   int add (int a , int b){
	    return a+b;
	    }
	   int add(int a, int b, int c){
	    return a+b+c;
	   }
	   double add (double a, double b){
	     return a+b;
	   }
	public static void main(String args[]){
	MethodOverloading mo = new MethodOverloading();
	System.out.println(mo.add(2,3));
	System.out.println(mo.add(34,15,25));
	System.out.println(mo.add(23.1,54.23));
	}
	}


