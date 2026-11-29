class Solution {
    static void permutes(int[] arr,List<List<Integer>> ans,int index){
                if (index == arr.length) {

                List<Integer> temp = new ArrayList<>();

                for (int num : arr) {
                    temp.add(num);
                }

                ans.add(temp);
                return;
            }
        for(int i = index;i<arr.length;i++){
            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
            permutes(arr,ans,index+1);
            temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        permutes(nums,ans,0);
        return ans;
    }
}