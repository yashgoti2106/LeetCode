class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int n = arr.length;
        int ans = 0;
        for(int i=0;i<n;i++){
            if (arr[i] > arr[i+1]) {
                ans = i;
                break;
            }
        }
        return ans;
    }
}