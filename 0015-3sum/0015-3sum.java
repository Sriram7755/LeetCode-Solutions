class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
       List<List<Integer>> list = new ArrayList<>();

       for(int i = 0;i<nums.length-1;i++)
       {
            int left = i+1;
            int right = nums.length-1;

           
if(i>0 && nums[i] == nums[i-1])continue;

            while(left<right)
            {
                int total = nums[i]+nums[left]+nums[right];
                if(total == 0)
                {
                    List<Integer> result = new ArrayList<>();
                    result.add(nums[i]);
                    result.add(nums[left]);
                    result.add(nums[right]);
                    list.add(result);
                
                left++;
                right--;

                while(left<right && nums[left-1] == nums[left])
                {
                    left++;
                }
                while(left <right && nums[right+1] == nums[right])
                {
                    right--;
                }
                }
                 else if (total < 0) {
                    left++;
                }
                else {
                    right--;
                }
            }
       }


       return list;
    }
}