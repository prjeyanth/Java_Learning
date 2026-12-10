package org.day12.question7;

import java.io.File;
import java.io.IOException;

public class Directorycheck {
	
	public static void main(String[] args) throws IOException {
		File f1 = new File("D:\\File");
		boolean file = f1.isDirectory();
		System.out.println(file);
	}

}
