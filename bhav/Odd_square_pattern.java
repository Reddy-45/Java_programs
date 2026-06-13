package bhav;

import java.util.*;
public class Odd_square_pattern {

	public static void main(String[] args) {
		Scanner s =new Scanner(System.in);
		int n=s.nextInt();
		int num=1;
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
