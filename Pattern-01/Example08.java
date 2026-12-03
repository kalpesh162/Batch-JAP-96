/*
  ABCDE
  ABCDE
  ABCDE
  ABCDE	
  ABCDE

 ASCII

 255 
 A 65
 a 97
 0 48
 ' '  32 
 
 UTF
 UTF-8
 UTF-16
 UTF-32

JAVA FOLLOWS UNICODE
*/
public class Example08{
	public static void main(String[] args) {

		int num=65;
		System.out.println(num);
		System.out.println((char)(num));

		for(int i=1;i<=5;i++){
			 for(int j=1;j<=5;j++){
			 	System.out.print((char)(64+j));
			 }
			 System.out.println();
		}	
		/*
		boolean is=true;
		System.out.println((int)is);	
		*/
	}
}