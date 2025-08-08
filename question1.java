package assessment4;
//Age exception class
class AgeNotWithinRangeException extends Exception{
	public AgeNotWithinRangeException(String msg) {
		super(msg);
	}
}
//Name exception class
class NameNotValidException extends Exception{
	public NameNotValidException(String msg) {
		super(msg);
	}
}
//student class
class Student {
    int roll_no;
    String name;
    int age;
    String course;

    // Constructor with atribute
    Student(int rollno, String name, int age, String course) throws AgeNotWithinRangeException,NameNotValidException {
        this.roll_no = rollno;
        this.name = name;
        this.age = age;
        this.course = course;
        if(age<15 || age>21) {
        	throw new AgeNotWithinRangeException("Invalid age"); //throw the exception 
        }
        else if((name.matches(".*\\d.*")) || (name.matches(".*[^A-Za-z0-9].*"))) {
        	throw new NameNotValidException("Invalid name");  //throw the exception
        }else {
        	System.out.println("Roll No: " + roll_no);
            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
            System.out.println("Course: " + course);
        }
    }
}


public class question1 {

	public static void main(String[] args) {
		try {
			Student obj1= new Student(5, "Manikandan", 25, "java");  //age more than 21
			Student obj2= new Student(5, "Mani3kandan", 21, "python");  //name inside number
			Student obj3= new Student(5, "Mani@kandan", 19, "javascript");  //name inside special character
			Student obj4= new Student(5, "Manikandan", 18, "Fullstack");   //all input are currect
		}catch(AgeNotWithinRangeException | NameNotValidException  e) {  
			System.out.println(e); //print the exception
		}

	}

}
