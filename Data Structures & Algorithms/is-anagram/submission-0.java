class Solution {
    public boolean isAnagram(String s, String t) {
         Boolean n= Arrays.equals(
            s.chars().sorted().toArray(),
            t.chars().sorted().toArray()
         );

         return n;
    }
}
