class Student{

	final int id;
	final String name;
	final String mailId;
	final long contactNumber;

	Student(int id, String name, String mailId, long contactNumber)
	{
		this.id=id;
		this.name=name;
		this.mailId=mailId;
		this.contactNumber=contactNumber;
	}

	static final String city;
	static final String state;
	static final String country;
	static{

		city="jalandhar";
		state="punjab";
		country="India";

	}

	public void displayInfo()
	{
		// final int id=1;
		// id=2;                        //CTE
		// String mailId="aryan08162@gmail.com";
		// mailId="raj12@gmail.com";
		// System.out.println("Id: "+id);
		// System.out.println("Mail Id: "+mailId);

		System.out.println("Student Details: ");
		System.out.println("-----------------");
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("MailId: "+mailId);
		System.out.println("Contact No: "+contactNumber);
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
	}
}