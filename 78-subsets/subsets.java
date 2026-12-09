class Solution {
    
    //ITERATION
    // public List<List<Integer>> subsets(int[] nums) {
        
    //     List<List<Integer>> outer = new ArrayList<List<Integer>>();

    //     //the first empty element by rejecting everything 
    //     outer.add(new ArrayList<Integer>());

    //     //considering each number at once from the nums array
    //     for(int num : nums){

    //         //iterating over the already present subarrays as they will remain same when not including the number
    //         int n = outer.size();
    //         for(int i = 0;i<n;i++){
    //             //creating a copy of the exisiting subarray and addind the current number to it
    //             List<Integer> inner = new ArrayList(outer.get(i));
    //             inner.add(num);
    //             outer.add(inner);
    //         }
    //     }

    //     return outer;

    // }

    //RECURSION
    public List<List<Integer>> subsets(int[] nums) {
        return subsetsHelper(nums, 0, new ArrayList<>());
    }

    public List<List<Integer>> subsetsHelper(int[] nums, int index, List<Integer> set) {
        if(index == nums.length){
            List<List<Integer>> answer = new ArrayList<>();
            answer.add(set);
            return answer;    
        }

        List<List<Integer>> answerFromAvoiding = subsetsHelper(nums, index+1, new ArrayList<>(set));
        set.add(nums[index]);
        List<List<Integer>> answerFromAdding = subsetsHelper(nums, index+1, new ArrayList<>(set));
        answerFromAvoiding.addAll(answerFromAdding);
        return answerFromAvoiding;
    }
}