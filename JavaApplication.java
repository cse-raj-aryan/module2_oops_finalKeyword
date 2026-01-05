class JavaApplication{
	public static void execution()
	{
		// Student s=new Student();
		// s.displayInfo();


		Student s=new Student(1,"RAJA","raja123@gmail.com",7938297289l);
		s.displayInfo();
		s.id=2;          //can't re-initialize to the final variables
		s.displayInfo();
	}
}