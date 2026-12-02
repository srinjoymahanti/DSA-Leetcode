class Solution {
    public void helper(int idx,List<List<Integer>> ans,List<Integer> list,int[] arr,int target){
        if(idx==arr.length || target<0) return;
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(arr[idx]);
        helper(idx,ans,list,arr,target-arr[idx]);

        list.remove(list.size()-1);
        helper(idx+1,ans,list,arr,target);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        helper(0,ans,new ArrayList<>(),candidates,target);
        return ans;
    }
}