public class stringindexof {
    public static void main(String args[]){
        String str1="Mahammad Shafi";
        String str2="Shafi";
        System.out.println(str1.indexOf(str2));


        //it returns the index of the first occurrence of the substring. If the substring is not found, it returns -1.

        String str3="Mahammad Shafi";
        String str4="shafi";
        System.out.println(str3.indexOf(str4));
        // it returns -1 because "shafi" with lowercase 's' is not found in str3.

        // If we have two same substrings then it returns with 1
        String  str5="GeeksforGeeks";
        String str6="Geeks";
        System.out.println(str5.indexOf(str6,1));


    }
}

// IndexOf is used to find the index of a particular substring in a string.
//it returns the index of the first occurrence of the substring. If the substring is not found, it returns -1.
