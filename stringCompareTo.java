public class stringCompareTo {
    public static void main(String args[]){
        String str1="Mahammad shafi";
        String str2="Shafi";
        int res =str1.compareTo(str2);
        if(res ==0){
            System.out.println("same");

        }else if(res>0){
            System.out.println("the"+str1+"is Greater");
        }else{
            System.out.println(str2+" is Greater");
        }

    }
}
