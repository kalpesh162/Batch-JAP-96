/*
*       *
**     **
***   ***
**** ****
*********
*/

import java.util.Scanner;
public class Example05  {

	public static void main(String[] args) {
			Scanner scanner=new Scanner(System.in);
			int N;
			System.out.println("Enter N");
			N=scanner.nextInt();

			for(int i=1;i<=N;i++){
                    if(i==N){
                    	for(int j=1;j<2*N;j++)
                    		System.out.print("*");
                    }
                    else{

                    	for(int j=1;j<=i;j++){
                    		 System.out.print("*");
                    	}

                    	// pyramid of spaces  //sp<=(2*(N-i+1)-3)
                    	for(int sp=1;sp<=(2*(N-i)-1);sp++)
                    		System.out.print(" ");


                    	for(int j=1;j<=i;j++){
                    		 System.out.print("*");
                    	}

                    }
                    System.out.println();
			}

   }
}