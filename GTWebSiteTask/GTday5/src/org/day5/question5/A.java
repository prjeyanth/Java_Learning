package org.day5.question5;

/*QUESTION 5:
-----------
package org.test;

public class B {

  public B(int id) {
    System.out.println(id);
  }

}

package org.test;

public class A extends B {
  public A() {
    super(12);
    System.out.println("Default const...");
  }

  public static void main(String[] args) {
    A a = new A();
  }

}
*/

public class A extends B {
	  public A() {
	    super(12);
	    System.out.println("Default const...");
	  }

	  public static void main(String[] args) {
	    A a = new A();
	  }

	}