package assessment4;
import java.util.*;
class Students{
	private HashMap<String, Integer> studentMap;  //hashmap
	String StudentName;
	int StudentGrade;
	//constructor
	Students(){
		studentMap = new HashMap<>();
	}
	//add method using put
	void AddStudent(String name, int grade) {
		studentMap.put(name, grade);
		System.out.println(name+" Added Successfully...");
	}
	//remove method using remove keyword
	void RemoveStudent(String name) {
		String removename = findname(name); //find the name
		if(removename != null) {
			studentMap.remove(removename);
			System.out.println(name+ " Removed successfully..");
		}else {
			System.out.println(name+ " not found.");
		}
	}
	//display method
	void Displaygade(String name) {
		String displayname= findname(name);
		if(displayname != null) {
			System.out.println("Grade for "+displayname+ " : "+studentMap.get(displayname));
		}else {
			System.out.println(name+" student not found");
		}
		
	}
	//find the name in hashmap
	 String findname(String name) {
		for(String key: studentMap.keySet()) {
			if(key.equalsIgnoreCase(name)) {
				return key;
			}
		}
		return null;
	}
}
public class Question4 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		Students obj = new Students(); //creating obj
		//loop using for getting input continously
		while(true) {
			System.out.println("\nPress 1 for Add student \nPress 2 for Remove students \nPress 3 for display grade \nPress 4 for Exit\n");
			int input = sc.nextInt();
			sc.nextLine();
			switch(input) {
			case 1:
				System.out.print("Enter name: ");
		        String name = sc.nextLine();
		        System.out.print("Enter grade: ");
		        int grade = sc.nextInt();
				obj.AddStudent(name,grade); //call add method
				break;
			case 2:
				System.out.println("Enter student name for remove");
				String remove = sc.nextLine();
				obj.RemoveStudent(remove); //call remove method
				break;
			case 3:
				System.out.println("Enter student name for display grade");
				String displayname= sc.nextLine();
				obj.Displaygade(displayname); //call display method
				break;
			case 4:
				return; //exit the loop
			default:
				System.out.println("Invalid number kindly press 1 - 4 ");
			}
		}
	}

}
