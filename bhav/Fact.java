package bhav;

import java.util.*;

public class Fact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=s.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
		}
		System.out.print("Factorial is "+fact);
s.close();
	}

}
