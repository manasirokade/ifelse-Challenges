package Task;
import java.util.Scanner;
public class ifelseChallenges10 {
	public static void main(String []args) {
	Scanner sc=new Scanner(System.in) ;
	
	int correctPassword =1234;
	boolean isLoggeIn=false;
	
	for(int i=1; i<=3; i++) {
		int enteredPassword=sc.nextInt();
		
		if(enteredPassword==correctPassword) {
			System.out.println("LOGIN SUCCEFULL");
			isLoggeIn=true;
			break;
		}
	}
	if(!isLoggeIn) {
		System.out.println("ACCOUNT LOCKED");
	}
	sc.close();
	}

}
