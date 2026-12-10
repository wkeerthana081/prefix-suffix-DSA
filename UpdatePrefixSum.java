import java.util.Scanner;
public class UpdatePrefixSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] prefix = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Original Prefix Sum Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }

        System.out.println();

        System.out.println("Enter index to update:");
        int index = sc.nextInt();

        System.out.println("Enter new value:");
        int value = sc.nextInt();

        arr[index] = value;

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Updated Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();

        System.out.println("Updated Prefix Sum Array:");
        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }

        System.out.println();

        System.out.println("Enter L:");
        int l = sc.nextInt();

        System.out.println("Enter R:");
        int r = sc.nextInt();

        int sum;

        if (l == 0) {
            sum = prefix[r];
        } else {
            sum = prefix[r] - prefix[l - 1];
        }

        System.out.println("Updated Range Sum = " + sum);

        sc.close();
    }
}
