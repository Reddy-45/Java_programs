package bhav;

import java.util.*;
public class Even_digit_pattern {

	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		int n=s.nextInt();
		int num=2;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print(num+" ");
				num=num+2;
			} 
			System.out.println();
			
		}
s.close();
	}

}
