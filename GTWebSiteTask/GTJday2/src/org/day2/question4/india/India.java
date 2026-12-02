package org.day2.question4.india;

import org.day2.question4.tamilnadu.TamilNadu;

/*QUESTION 4:
------------
     package name: org.india
     Project name: SouthIndia
     Class name  : India
     Methods     : india

     package name: org.tamilnadu
     Project name: SouthIndia
     Class name  : TamiladuN
     Methods     : tamillanguage
  
     package name: org.kerala
     Project name: SouthIndia
     Class name  : kerala
     Methods     : malayalam

     package name: org.andrapradesh
     Project name: SouthIndia
     Class name  : AndhraPradesh
     Methods     : telugu

Description:
create above 4 packages and call all your class methods into the India using multilevel inheritance.*/

public class India extends TamilNadu{
	
	public void india() {
		System.out.println("India has many regional langugage");
	}

	public static void main(String[] args) {
		
		India in=new India();
		in.india();
		in.tamillanguage();
		in.malayalam();
		in.telugu();

	}

}
