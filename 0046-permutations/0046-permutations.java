class Solution {
    static void permuteseq(int[] nums,List<List<Integer>> ans,ArrayList<Integer> temp,boolean[] visited){
        if(temp.size() == nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }

        for(int i = 0;i<visited.length;i++){
                if(visited[i] == false){
                    visited[i] = true;
                    temp.add(nums[i]);
                    permuteseq(nums,ans,temp,visited);
                    visited[i] = false;
                    temp.remove(temp.size()-1);
                }
        }  
         }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> temp = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        permuteseq(nums,ans,temp,visited);
        return ans;
    }
}