class reverseArrayInGroup {
    public void reverse(int[] arr,int low,int high){
            while(low<high){
                int temp=arr[low];
                arr[low]=arr[high];
                arr[high]=temp;
                low++;
                high--;
            }
        }
    public void reverseInGroups(int[] arr, int k) {
        
        int l=0;
        int n=arr.length;
        int r=Math.min(n-1,l+k-1);
        while(l<n){
            reverse(arr, l, r);
            l+=k;
            r=Math.min(n-1,l+k-1);
        }
    }
}