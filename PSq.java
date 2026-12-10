public class PSq {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int l = 1; int r = 3;
        int len = arr.length;
        int[] prefixSum = new int[len];
        prefixSum[0] = arr[0];
        for (int i = 1; i < len; i++) {
            prefixSum[i] = prefixSum[i - 1] + arr[i];
        }
        int sum = prefixSum[r];
        if (l >= 0) {
            sum = sum - prefixSum[l - 1];
        }
        System.out.println("sum: " + sum);
    }
}
/*if(l == 0){
sum = prefix[r];
} else {
    sum = prefix[r] - prefix[l-1]}
Sop(sum)
} */