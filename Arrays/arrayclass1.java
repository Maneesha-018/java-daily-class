package Arrays;

import java.util.Scanner;

public class arrayclass1 {
    public static void main(String[] args) {
        // int [] arr = {1,2,3,4};
        // System.out.println(arr[1]);
        //  System.out.println(arr.length);
        //  for (int i=0;i<arr.length;i++){
        //     System.out.println(i);
        //  }
        //  for (int i=arr.length-1;i>=0;i--){
        //     System.out.println(arr[i]);
        // int sum = 0;
        // for (int i=0;i<arr.length;i++){
        //     sum+=arr[i];
            // System.out.println(sum);
    // }
    //       System.out.println(sum);
        // int arr[]= {15,8,19,75,6,95};
        // int small = 500;
        // for (int i=0;i<arr.length;i++){
        //     if(samll<arr[i])
        // }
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
