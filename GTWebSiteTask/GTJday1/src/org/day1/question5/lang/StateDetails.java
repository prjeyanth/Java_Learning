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

public class StateDetails {
	
	public void southIndia() {
		System.out.println("South part of India");
	}
	public void northIndia() {
		System.out.println("North part of India");
	}
	
	public static void main(String[] args) {
		
		StateDetails sd=new StateDetails();
		sd.southIndia();
		sd.northIndia();
		LanguageInfo li = new LanguageInfo();
		li.tamilLanguage();
		li.englishLanguage();
		li.hindiLanguage();
	}

}
