package org.day2.question6;

/*QUESTION 6:
-----------
     Project   :COmputer
     Class     :Computer
     Methods   :computerModel()

     Class     :Desktop
     Methods   :desktopSize()

Description:
create above 2 class and call all your class methods into the Desktop using single inheritance.*/

public class Desktop extends Computer{
	
	public void desktopSize() {
		System.out.println("Desktop Size is 21'inch");
	}
	
	public static void main(String[] args) {
		Desktop dktp = new Desktop();
		dktp.desktopSize();
		dktp.computerModel();
	}

}
