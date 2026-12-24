/*
    *
   ***
  *****
 *******
*********
*/
import java.util.Scanner;
public class Example01  {

	public static void main(String[] args) {
			int N;
			System.out.println("Enter N Value");
			// create Scanner
			Scanner scanner=new Scanner(System.in);
			N=scanner.nextInt();

			for(int i=1;i<=N;i++){
				for(int sp=i;sp<N;sp++)
					System.out.print(" ");
				for(int j=1;j<=i;j++)
					System.out.print("*");
				for(int k=1;k<i;k++)
					System.out.print("*");
				System.out.println();

			}

	}
	
}