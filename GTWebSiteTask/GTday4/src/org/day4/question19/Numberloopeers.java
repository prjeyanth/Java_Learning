package org.day4.question19;

/*
Description : Print the below patterns using for loop.


Output:
-------
1
1 2
1 2 3
1 2 3 4
1 2 3 4 5
1 2 3 4 5 6
1 2 3 4 5 6 7
-----------------------
          *
        *  *
       *  *  *
     *  *  *  *
   *   *  *  *  * 
--------------------------
*
* *
* * *
* * * *
* * * * *
-----------------------------

 */

public class Numberloopeers {

	public static void main(String[] args) {

		// Numbers
		for (int i = 1; i <= 7; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print(j + " ");
			}
			System.out.println();
		}
		
		//Star from middle
		System.out.println("-----------------------------");
		for(int i1=1;i1<=5;i1++) {
			//Print Spaces
			for(int j1=1;j1<=5- i1;j1++) {
				System.out.print(" ");
			}
			for(int k=1;k<=i1;k++) {
				System.out.print("* ");	
			}
			System.out.println();
		}
		
		// Star from the start
		System.out.println("-----------------------------");
		for (int i2= 1; i2 <= 5; i2++) {
			for (int j2 = 1; j2<= i2; j2++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
