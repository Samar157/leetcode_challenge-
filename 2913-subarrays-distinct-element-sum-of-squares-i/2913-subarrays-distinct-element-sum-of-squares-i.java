class Solution {
    public int sumCounts(List<Integer> nums) {
        int sum =0;
        for(int i=0;i<nums.size();i++){
            Set<Integer> seen = new HashSet<>();
            for(int j=i;j<nums.size();j++){
                seen.add(nums.get(j));
                int dist = seen.size();
                sum += dist * dist;
            }
            
        }
        return sum;
    }
}