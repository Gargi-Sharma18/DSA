class Solution {
    public int findPages(int[] arr, int k) {
        // code here
        if(k > arr.length) return -1;
        
        long start = maxElement(arr);
        long end = sumAll(arr);
        long ans = -1;
        
        while(start <= end){
            long mid = start + (end - start)/2;
            
            int students = bookAllocation(arr , mid);
            if(students <= k){
                ans = mid;
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return (int)ans;
    }
    public static int bookAllocation(int[] arr ,long mid){
        int sum = 0;
        int student = 1;
        
        for(int i = 0;i < arr.length;i++){
            
            if(sum + arr[i] <= mid){
                sum += arr[i];
            }
            else{
                student++;
                sum = arr[i];
            }
        }
        return student;
    }
    public static int maxElement(int[] arr){
        int max = 0;
        for(int i = 0;i < arr.length;i++){
            max = Math.max(arr[i] , max);
        }
        return max;
    }
    public static long sumAll(int[] arr){
        long sum = 0;
        for(int i = 0;i < arr.length;i++){
            sum += arr[i];
        }
        return sum;
    }
}