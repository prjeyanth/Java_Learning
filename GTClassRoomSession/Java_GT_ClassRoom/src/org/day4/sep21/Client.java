package org.day4.sep21;

public class Client {
	
	public void cliName() {
		System.out.println("Client Name is Rooban Jeyanth");
	}
	public void cliLocation() {
		System.out.println("Client Location is Tambaram");
	}
	
	public static void main(String[] args) {
		Client cli =new Client();
		cli.cliLocation();
		cli.cliName();
	}

}
