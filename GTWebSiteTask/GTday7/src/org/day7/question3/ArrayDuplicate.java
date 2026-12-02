package org.day7.question3;

/*QUESTION 3:
------------
Description : Write a Java program to remove duplicates from array
        Input  a[]= {10,10,20,50,60,80,60,50}
        Output a[]= {10,20,50,60,80}
*/

public class ArrayDuplicate {

	public static void main(String[] args) {

		int a[] = { 10, 10, 20, 50, 60, 80, 60, 50 };

		System.out.print("Output: ");

		for (int i = 0; i < a.length; i++) {

			int count = 0;

			for (int j = 0; j < i; j++) {

				if (a[i] == a[j]) {
					count++;
					break;
				}
			}

			if (count == 0) {
				System.out.print(a[i] + " ");
			}

		}

	}
}
