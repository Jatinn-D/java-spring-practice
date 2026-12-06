package firstProj;

public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

class SuperClass extends Gamer{
	String name;
	String phoneNumber;
}

class Guest{
	String name;
	int flatNo;
	String goingToVisit;
}

class Tenants extends SuperClass{
	int flatNo;
	String email;
	char block;
}

class Security extends SuperClass{
	int age;
	char blockAssigned;
	int salary;
}

class Receptionist extends SuperClass{
	int age;
	int salary;
	String email;
}

class Admin extends SuperClass{
	String email;
	String password;
	Boolean isSuperAdmin;
}