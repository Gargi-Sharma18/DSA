class Solution {
    public int aggressiveCows(int[] arr, int k) {
        Arrays.sort(arr);
        int n = arr.length;
        int ans = -1;
        
        int start = 0;
        int end = arr[n-1]-arr[0];
        
        while(start <= end){
            int mid = start + (end - start)/2;
            
            int cow = maxCowDis(arr , mid);
            
            if(cow >= k){
                ans = mid;
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return ans;
    }
    public static int maxCowDis(int[] arr , int mid){
        int cow = 1;
        int first = arr[0];
        
        for(int i = 1;i < arr.length;i++){
            
            if(arr[i] - first >= mid){
                cow++;
                first = arr[i];
            }
        }
        return cow;
    }
}