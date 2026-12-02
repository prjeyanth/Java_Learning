package org.day2.question7;

/*QUESTION 7:
-----------
     Project   :LanguageDetails
     Package   :org.lang
     Class     :LanguageInfo
     Methods   :tamilLanguage(),englishLanguage(),hindiLanguage()

     Class     :StateDetails
     Methods   :southIndia(),northIndia()

Description:
create above 2 class and call all your class methods into the LanguageInfo using single inheritance.*/


public class StateDetails extends LanguageInfo{
	
	public void southIndia() {
		System.out.println("South India has KL, TN, KA, TS, AP");
	}
	
	public void northIndia() {
		System.out.println("North India has MP, BR, UP and etc.");
	}
	public static void main(String[] args) {
		StateDetails sd=new StateDetails();
		sd.southIndia();
		sd.northIndia();
		sd.hindiLanguage();
		sd.tamilLanguage();
		sd.englishLanguage();
	}
}
