package org.day12.question8;

/*QUESTION 8
----------

NOTE: Check directory D:\Java is available or not.
If not create new directory.
*/

import java.io.File;
import java.io.IOException;

public class DirectoryCreation {

	public static void main(String[] args) throws IOException {
		File f1 = new File("D:\\File");
		boolean file = f1.isDirectory();
		if (file != true) {
			f1.mkdir();
			System.out.println("Directory Created");
		}else {
			System.out.println("Directory is already Exists");
		}
	}

}
