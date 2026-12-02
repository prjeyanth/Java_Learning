package org.day1.question4.phone;

/*QUESTION 4:
-----------
   Project     :MyPhone
   Package     :org.phone
   Class       :PhoneInfo
   Methods     :phoneName(),phoneMieiNum(),Camera(),storage(),osName()

Description:
Create an object for PhoneInfo class and call above methods also follow the all coding standards.*/
public class PhoneInfo {
	
	public void phoneName() {
		System.out.println("Phone Name is Nokia");
	}
	public void phoneMieiNum() {
		System.out.println("Phone IMEI Number is 3756423546466");
	}
	public void Camera() {
		System.out.println("Camera has 50 MP");
	}
	public void storage() {
		System.out.println("Storage is 128GB");
	}
	public void osName() {
		System.out.println("OS operates based Android ");
	}
	public static void main(String[] args) {
		
		PhoneInfo pi=new PhoneInfo();
		pi.phoneName();
		pi.phoneMieiNum();
		pi.Camera();
		pi.storage();
		pi.osName();

	}

}
