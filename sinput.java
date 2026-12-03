import java.util.Scanner;

public class sinput {
    public static void main(String[] args) {
        //*****Input helps to take value from users*****//
        //there are two types of function by which we can take string input.1: next and 2: nextLine//


        //1:next//
        // Scanner sc = new Scanner(System.in);
        // String name = sc.next();
        // System.out.println(name);
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("enter the value of n:");
        
        String [] arr = new String[n];

        for(int i=0;i<n;i++){
            String name = sc.nextLine();
            arr[i] = name;
        }
        
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);
        }

    }
    
}
