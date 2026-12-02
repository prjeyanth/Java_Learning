package org.day2.question3.english;

import org.day2.question3.telgu.Telgu;

/*QUESTION 3:
------------
     package name: org.all
     Project name: LanguageDetails
     Class name  : Languageclass
     Methods     : alllanguage

     package name: org.tamil
     Project name: LanguageDetails
     Class name  : Tamil
     Methods     : tamillanguage
  
     package name: org.english
     Project name: LanguageDetails
     Class name  : English
     Methods     : englishlanguage

     package name: org.telgu
     Project name: LanguageDetails
     Class name  : Telgu
     Methods     : telgulanguage

Description:
create above 4 packages and call all your class methods into the Languageclass using multilevel inheritance.
*/

public class English extends Telgu{
	
	public void englishlanguage() {
		System.out.println("English Language");
	}

	public static void main(String[] args) {


	}

}
