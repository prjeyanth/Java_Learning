package org.day3.question10.computer;

public class Desktop implements Software{
	
	public void desktopModel() {
		System.out.println("Lenovo Model");
	}

	public static void main(String[] args) {
		
		Desktop desk = new Desktop();
		desk.hardwareResources();
		desk.softwareResources();
		desk.desktopModel();

	}

	@Override
	public void hardwareResources() {
		System.out.println("AMD");
		
	}

	@Override
	public void softwareResources() {
		System.out.println("Linux");		
	}

}
