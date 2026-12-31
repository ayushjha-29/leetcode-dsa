class Solution {
    public String reverseWords(String s) {
        int space = s.indexOf(' ');

        if(space == -1){
            return new StringBuilder(s).reverse().toString();
        }

        String word = s.substring(0,space);
        String remaining = s.substring(space + 1);
        String reverseWord = new StringBuilder(word).reverse().toString();

        return reverseWord+" "+reverseWords(remaining);
    }
}