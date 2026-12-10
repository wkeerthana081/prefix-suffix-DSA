public class equi {
    public static void main(String[] args) {
        int[] arr = {1, 1, 1, 1, 5, 2, 2 };
        int totalSum = 0;
        int leftSum = 0;
        for (int i = 0; i < arr.length; i++) {
            totalSum += arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];
            if (leftSum == rightSum) {
                System.out.println("Equilibrium Index: " + i);
                return;
            }
            leftSum += arr[i];
        }
        System.out.println("No Equilibrium Index");
    }
}


/*
int[] arr = {1, 3 ,5, 2, 2};
int totalsum = 0;
for(int num : arr){
totalsum = num;
}
int leftsum = 0;

for(int i = 0; i < arr.length; i++){
int rightsum = totalsum - leftsum -arr[i];

if(leftsum == rightsum){
sop(i);
return;
}
leftsum += arr[i];

}
sop(no equi index);

*/