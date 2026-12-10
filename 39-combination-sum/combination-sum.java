class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();
        helper(candidates, target, new ArrayList<>(), answer, 0);
        return answer;
    }

    public void helper(int[] candidates, int target, List<Integer> current, List<List<Integer>> answer, int start){

        if(target < 0){
            return;
        }
        if(target==0){
            answer.add(new ArrayList<>(current));
            return;
        }

        for(int i = start;i<candidates.length;i++){
                int num = candidates[i];
                current.add(num);
                helper(candidates, target-num, current, answer, i);
                current.remove(current.size()-1);
        }

    }
}