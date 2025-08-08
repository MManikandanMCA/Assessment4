package assessment4;
import java.util.*;
class StacksExample{
	private Stack<Integer> s; //stack
	//constructor
	StacksExample(){  
		s = new Stack<>();
	}
	//pushmethod
	void pushelement(int num) {
		s.push(num);
		System.out.println(num +" Pused in stack");
	}
	//pop method
	void popelement(int num){
		if(!s.empty()) {
			int poped = s.pop();
			System.out.println(poped +" poped");
		}else {
			System.out.println("stack is empty");
		}
	}
	//display method
	void display() {
		System.out.println(s);
	}
	}
public class Question5 {
	
	public static void main(String args[]) {
		StacksExample obj= new StacksExample(); //create object
		//push 
		obj.pushelement(10);
		obj.pushelement(20);
		obj.pushelement(30);
		obj.pushelement(40);
		//pop
		obj.popelement(40);
		//display
		obj.display();
	}
	

}
