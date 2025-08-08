package assessment4;

import java.util.Scanner;
//exception class
class OutOfBound extends Exception{
	public OutOfBound(String msg) {
		super(msg);
	}
}
//day class
class Day{
	String days[] = {"Sunday", "Monday","Tuesday", "Wednesday" , "Thursday" ,"Friday", "Saturday"}; //array creation
	//constructor with throws exception
	Day(int num) throws OutOfBound{  
		if(days.length <num) {  //check num
			throw new OutOfBound("Invalid range please enter(0-6)"); //throw the exception
		}else {
			System.out.println(days[num]); //print
		}
	}
}
public class Question3 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a number (0-6) for print days");
		int input= sc.nextInt(); //get input from user
		try {
			Day obj1= new Day(input); //create object
		}catch(OutOfBound e){
			System.out.println(e.getMessage()); //print exception message
		}
	}

}
