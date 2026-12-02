package org.day4.sep21;

public class SingleInheritance_Client extends SingleInheritance_Company{

	public void clientname() {
		System.out.println("Client Name is Rooban Jeyanth P");
	}
	
	public static void main(String[] args) {
		SingleInheritance_Client cli = new SingleInheritance_Client();
		cli.clientname();
		cli.companyname();
	}
}
