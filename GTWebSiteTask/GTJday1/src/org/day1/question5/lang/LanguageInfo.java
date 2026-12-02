package org.day1.question5.lang;

/*QUESTION 5:
------------
     Project   :LanguageDetails
     Package   :org.lang

     Class     :LanguageInfo
     Methods   :tamilLanguage(),englishLanguage(),hindiLanguage()

     Class     :StateDetails
     Methods   :southIndia(),northIndia()

Description:
Create an object for LanguageInfo and StateDetails  inside the StateDetails class and call both classes methods also follow the all coding standards.*/

public class LanguageInfo {
	
	public void tamilLanguage() {
		System.out.println("Language is Tamil");
	}
	public void englishLanguage() {
		System.out.println("Language is English");
	}
	public void hindiLanguage() {
		System.out.println("Language is Hindi");
	}
	
	public static void main(String[] args) {
		
		LanguageInfo li = new LanguageInfo();
		li.tamilLanguage();
		li.englishLanguage();
		li.hindiLanguage();
		
	}

}
