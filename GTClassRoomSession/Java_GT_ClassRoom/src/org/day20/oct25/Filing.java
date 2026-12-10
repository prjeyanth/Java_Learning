package org.day20.oct25;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.apache.commons.io.FileUtils;

public class Filing {
	
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws IOException {
		File f=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Java_GT_ClassRoom\\File");
		// Create a New Folder
		boolean mkdir =f.mkdir();
		System.out.println(mkdir);
		
		//Create a New File
		File f2=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Java_GT_ClassRoom\\File\\file1.txt");
		boolean file=f2.createNewFile();
		System.out.println(file);
		
		//Whether File is there or not
		File f3=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Java_GT_ClassRoom\\File\\file1.txt");
		boolean file1=f3.isFile();
		System.out.println(file1);
		
		//Directory
		boolean dir=f3.isDirectory();
		System.out.println(dir);
		System.out.println("------------------------");
		System.out.println(f3.canExecute());
		System.out.println(f3.canRead());
		System.out.println(f3.canWrite());
		System.out.println(f3.isHidden());
		
		//List of files
		System.out.println("--------");
		File f4=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Java_GT_ClassRoom\\File");
		String[] list=f4.list();
		System.out.println(list[0]);
		for(String x:list) {
			System.out.println(x);
		}
		System.out.println("----------");
		//listfiles
		File[] listfiles=f4.listFiles();
		System.out.println(listfiles[0]);
		for(File x:listfiles) {
			System.out.println(x);
		}
		
		//GetAbsolute path
		String absolutePath=f4.getAbsolutePath();
		System.out.println(absolutePath);
		
		File f5=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Java_GT_ClassRoom\\File\\file1.txt");
		System.out.println("-------------------");
		
		FileUtils.write(f5,"Welcome to Java",true);
		FileUtils.write(f5,"\nWelcome to World",true);
		
		//Read
		List<String>lines=FileUtils.readLines(f5);
		for(String x:lines) {
			System.out.println(x);
		}
		
		//copy
		File src=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Java_GT_ClassRoom\\File\\file1.txt");
		File dec=new File("C:\\Users\\Rooban\\eclipse-workspace\\GTClassRoomSession\\Java_GT_ClassRoom\\File\\file2.txt");
		FileUtils.copyFile(src, dec);
	}

}
