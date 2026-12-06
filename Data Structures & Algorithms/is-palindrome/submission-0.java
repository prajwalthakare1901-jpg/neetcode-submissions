class Solution {
    public boolean isPalindrome(String s) {

        String pro= s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        boolean ans=IntStream.range(0,pro.length()/2)
                             .allMatch(i -> 
                             pro.charAt(i)==pro.charAt(pro.length()-i-1));

        return ans;


    }
}
