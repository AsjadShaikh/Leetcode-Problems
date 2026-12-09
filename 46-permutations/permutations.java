class Solution {
    public List<List<Integer>> permute(int[] nums) {
        boolean[] visited = new boolean[nums.length];
        List<List<Integer>> result = new ArrayList<>();
        helper(nums, result, new ArrayList<>(), visited);
        return result;
    }

    public void helper(int[] nums, List<List<Integer>> result, List<Integer> answer, boolean[] visited){
        
        if(nums.length == answer.size()){
            result.add(new ArrayList<>(answer));
        }

        for(int i = 0;i<nums.length;i++){
            if(visited[i]) 
                continue;
            answer.add(nums[i]);
            visited[i] = true;

            helper(nums, result, answer, visited);

            answer.remove(answer.size() - 1);
            visited[i] = false;

        }
    } 
}