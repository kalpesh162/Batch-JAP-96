/*
*********
 *******
  *****
   ***
    *
*/
import java.util.Scanner;
public class Example03  {

	public static void main(String[] args) {
			int N;
			System.out.println("Enter N Value");
			// create Scanner
			Scanner scanner=new Scanner(System.in);
			N=scanner.nextInt();

			for(int i=1;i<=N;i++){
				for(int sp=1;sp<i;sp++)
					System.out.print(" ");
				for(int j=1;j<(2*(N-i+1));j++)
					System.out.print("*");
				System.out.println();

			}

	}
	
}