/*
*********
 *******
  *****
   ***
    *
*/
import java.util.Scanner;
public class Example06  {

	public static void main(String[] args) {
			int N;
			System.out.println("Enter N Value");
			// create Scanner
			Scanner scanner=new Scanner(System.in);
			N=scanner.nextInt();

			for(int i=N;i>=1;i--){
				for(int sp=i;sp<N;sp++)
					System.out.print(" ");
				for(int j=1;j<=i;j++){
					if(j%2==0)
					System.out.print(" ");
					else
					System.out.print("*");
				}
				for(int k=i-1;k>=1;k--){
					if(k%2==0)
						System.out.print(" ");
					else
					System.out.print("*");
				}
				
				System.out.println();

			}

	}
	
}