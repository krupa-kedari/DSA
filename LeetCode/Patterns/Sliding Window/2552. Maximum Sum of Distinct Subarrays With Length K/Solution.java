class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
long sum=0;
long max=0;
        for(int i=0;i<k;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            sum+=nums[i];
                    }
                    if(map.size()==k){
                            max=Math.max(max,sum);
                    }
                    for(int j=k;j<n;j++){
                    int val=map.get(nums[j-k]);
                    if(val==1){
                        map.remove(nums[j-k]);
                    }
                    else{
                        map.put(nums[j-k],val-1);
                    }
                    sum-=nums[j-k];
                    map.put(nums[j],map.getOrDefault(nums[j],0)+1);
                    sum+=nums[j];
                    if(map.size()==k){
                        max=Math.max(max,sum);
                    }
                    }
                    return max;
    }
}