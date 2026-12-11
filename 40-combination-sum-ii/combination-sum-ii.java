class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(candidates);
        helper(candidates, target, 0, new ArrayList<>(), answer);
        return answer;
    }

    public void helper(int[] candidates, int target, int index, List<Integer> current, List<List<Integer>> answer){
        if(target < 0){
            return;
        }
        if(target == 0){
            answer.add(new ArrayList<>(current));
            return;
        }

        

        for(int i = index;i<candidates.length;i++){
            if(candidates[i] > target)
                break;
            if(i > index && candidates[i] == candidates[i-1])
                continue;

            current.add(candidates[i]);
            helper(candidates, target - candidates[i], i+1, current, answer);

            current.remove(current.size() - 1);
        }
    }
}