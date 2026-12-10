import java.util.Scanner;
public class equi{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        int totalsum = 0;
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            totalsum += arr[i];
        }
        int leftsum = 0;
        for (int i = 0; i < n; i++) {
            int rightSum = totalsum - leftsum - arr[i];
            if (leftsum == rightSum) {
                System.out.println("Equilibrium Index: " + i);
                return;
            }
            leftsum += arr[i];
        }
        System.out.println("No Equilibrium Index");
    }
}