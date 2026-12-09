class Solution {
    public boolean isSubsequence(String s, String t) {
        int current = 0;
        int finder = 0;

        while(current < s.length() && finder < t.length()){
            char a = s.charAt(current);
            char b = t.charAt(finder);
            if(a==b){
                current++;
                finder++;
            }else{
                finder++;
            }
        }

        return current == s.length();
    }
}