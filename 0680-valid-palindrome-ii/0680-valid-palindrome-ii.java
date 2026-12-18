class Solution {
    public boolean validPalindrome(String s) {
        int i=0;
        int j=s.length()-1;
        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                boolean p=palindrome(s, i);
                boolean q=palindrome(s, j);
                if(p==true || q==true){
                    return true;
                }
                else{
                    return false;
                }
            }
            i++;
            j--;
        }
        return true;
    }
    public boolean palindrome(String s, int i){
       String str = s.substring(0, i) + s.substring(i + 1);
        int k=0;
        int l=str.length()-1;
        while(k<=l){
            if(str.charAt(k)!=str.charAt(l)){
                return false;
            }
            k++;
            l--;
        }
        return true;
    }

}