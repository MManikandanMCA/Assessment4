package assessment4;
//exception
class CheckedException extends Exception{
	public CheckedException(String msg) {
		super(msg);
	}
}
//voter class
class Voter{
	//constructor
	Voter(int voterId,String name,int age) throws CheckedException{ //with throws exception
		if(age<18) {
			throw new CheckedException("invalid age for voter"); //throw the exception
		}else {
			System.out.println("valid age for voter"); //print
		}
	}
}

public class question2 {

	public static void main(String[] args) {
		try {
			Voter obj1= new Voter(5335,"Manikandan", 25);  //create object with correct age
			Voter obj2= new Voter(5336,"Vasuki",15);  //create object with incorrect age
		}catch(CheckedException e) {
			System.out.println(e.getMessage());
		}

	}

}
