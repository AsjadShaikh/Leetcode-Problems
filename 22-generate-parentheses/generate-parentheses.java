class Solution {
    public List<String> generateParenthesis(int n) {
        String openBrackets = "";
        String closeBrackets = "";
        for(int i = 0;i<n;i++){
            openBrackets += "(";
            closeBrackets += ")";
        }
        return helper("", openBrackets, closeBrackets);
    }

    public List<String> helper(String answer, String openBrackets, String closeBrackets){

        if(!isValid(answer)){
            return new ArrayList<>();
        }

        //case when both open and close brackets are empty, we have found a answer.
        if(openBrackets.isEmpty() && closeBrackets.isEmpty()){
            List<String> answers = new ArrayList<>();
            answers.add(answer);
            return answers;
        }
        
        List<String> answerFromConsideringOpeningBracket = new ArrayList<>();
        List<String> answerFromConsideringClosingBracket = new ArrayList<>();

        if(!openBrackets.isEmpty())
            answerFromConsideringOpeningBracket = helper(answer + "(", openBrackets.substring(1), closeBrackets);

        if(!closeBrackets.isEmpty())
            answerFromConsideringClosingBracket = helper(answer + ")", openBrackets, closeBrackets.substring(1));



        //if the branch wont lead to a possible answer it would return empty list.

        List<String> finalAnswer = new ArrayList<>();
        if(!answerFromConsideringOpeningBracket.isEmpty()){
            finalAnswer.addAll(answerFromConsideringOpeningBracket);
        } 
        if(!answerFromConsideringClosingBracket.isEmpty()){
            finalAnswer.addAll(answerFromConsideringClosingBracket);
        } 

        return finalAnswer;


    }

    public boolean isValid(String answer){
         Stack<Character> stack = new Stack<>();

         for(int i = 0;i<answer.length();i++){
            char ch = answer.charAt(i);
            if(ch == '('){
                stack.push(ch);
            }else{
                if(stack.isEmpty()){
                    return false;
                }else{
                    char top = stack.peek();
                    if((ch==')'&&top=='(')){
                        stack.pop();   
                    }else{
                        return false;
                    }
                }
            }
         }
         return true;
    }
}