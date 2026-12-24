/*
*********
 *******
  *****
   ***
    *
*/
import java.util.Scanner;
public class Example07  {

	public static void main(String[] args) {
			int N;
			System.out.println("Enter N Value");
			// create Scanner
			Scanner scanner=new Scanner(System.in);
			N=scanner.nextInt();

			for(int i=N;i>=1;i--){
				for(int sp=i;sp<N;sp++)
					System.out.print(" ");
				for(int j=1;j<=(2*i-1);j++){
					if(j%2==0)
						System.out.print(" ");
					else
					System.out.print("*");
				}
				System.out.println();

			}

	}
	
}