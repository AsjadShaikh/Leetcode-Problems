class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        helper(nums,0,answer, new ArrayList<>());
        return answer;
    }

    public void helper(int[] nums, int index, List<List<Integer>> answers, List<Integer> current){

        if(index==nums.length){
            answers.add(current);
            return;
        }
        int size = current.size();
        for(int i = 0;i<=size;i++){
            int num = nums[index];

            List<Integer> answer = new ArrayList<>();
            List<Integer> left = current.subList(0,i);
            List<Integer> right = current.subList(i,size);

            answer.addAll(left);
            answer.add(num);
            answer.addAll(right);
            helper(nums, index+1, answers, answer);
        }




    }
}