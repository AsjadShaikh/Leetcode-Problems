class Solution {
    public List<String> generateParenthesis(int n) {
        return helper("", 0 , 0, n);
    }

    public List<String> helper(String answer, int open, int close, int n){
        if(answer.length() == 2*n){
            List<String> answers = new ArrayList<>();
            answers.add(answer);
            return answers;
        }
        List<String> answers = new ArrayList<>();
        if(open<n){
            answers.addAll(helper(answer + "(", open + 1, close, n));
        }

        if(close<open){
            answers.addAll(helper(answer + ")", open, close + 1, n));
        }
        
        return answers;
    }
}