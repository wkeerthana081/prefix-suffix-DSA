import java.util.Scanner;

public class lrSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++){
            arr[i] =sc.nextInt();
        }
        for(int i = 0; i < n; i++){
            int leftsum = 0;
            int rightsum = 0;
            for(int j = 0; j < i; j++){
                leftsum = leftsum + arr[j];
            }
            for(int j = i + 1; j < arr.length; j++){
                rightsum = rightsum + arr[j];
            }
            System.out.println("Index" + i + " : Leftsum = " + leftsum + " , Rightsum : " + rightsum);
        }
    }
}
