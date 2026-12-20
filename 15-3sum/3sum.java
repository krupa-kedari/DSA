class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        int n=nums.length;
        Arrays.sort(nums);
      
        int i=0;
        while(i<n-2){
            int j=i+1;
            int k=n-1;
            while(j<k){
                
                long sum=(long)nums[i]+nums[j]+nums[k];
                if(sum>0){
                    
                    k--;
                }
                else if(sum<0){
                    
                    j++;
                }
                else{
                   // return true;
                   ArrayList<Integer> ilist=new ArrayList<>();
                   ilist.add(nums[i]);
                   ilist.add(nums[j]);
                   ilist.add(nums[k]);
                   list.add(ilist);
                   j++;
                   k--;
                   while(j<k && nums[j]==nums[j-1]){
                    j++;
                   }
                   while(k>j && nums[k]==nums[k+1]){
                    k--;
                   }
                
                }
                
            }
            while(i<n-2 &&nums[i]==nums[i+1]){
                i++;
            }
            i++;
            
        }
        return list;
    }
}