package Task;
import java.util.Scanner;
public class ifelseChallenges2 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		
		int number=sc.nextInt();
		
		if(number>0) {
			System.out.println("POSITIVE");
		}
		else if(number<0){
		System.out.println("NEGATIVE");
	}
	else {
		System.out.println("ZERO");
	}
		sc.close();
}

}
