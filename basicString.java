import java.util.*;
public class basicString{
    public static void main(String args[]){
        
        // print the string
        String str1 ="Hello World";
        // Print the String using Scanner class
        Scanner sc = new Scanner(System.in);
        String str2 =sc.nextLine();
        //Shafi is a good Boy
        System.out.println("The entered String is : "+str1);
        System.out.println("The entered String is : "+str2);

        //Length of the string 1 and string 2
        System.out.println("The Length of the Stering 1 is :" +str1.length());
        System.out.println("The length of the String 2 is : " +str2.length());

        //charAt() is used to print the character at particular index
        System.out.println(str1.charAt(1));
        
        char[] ch1={'x','y','z'};

        //Input a string as character array and print it
        int n =sc.nextInt();
        char[] ch =new char[n];
        for(int i=0;i<n;i++){
            ch[i]=sc.next().charAt(0);
        }
        for(char c:ch){
        System.out.print(c);
        }       
    }
}