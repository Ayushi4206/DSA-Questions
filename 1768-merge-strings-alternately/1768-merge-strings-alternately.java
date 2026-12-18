class Solution {
    public String mergeAlternately(String word1, String word2) {
        int n=word1.length();
        int m=word2.length();
        StringBuilder str = new StringBuilder(n+m);
        int i=0;
        int k=0;
        int l=0;
        while(i<(n+m)){
            if(i%2==0 && (k < n) || l == m){
                str.append(word1.charAt(k));
                k++;
            }
            else{
                str.append(word2.charAt(l));
                l++;
            }

            i++;
        }
        return str.toString();
    }
}