class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int n = ch - '0';
                char ch2 = s.charAt(i-1);
                while(n!=0){
                    ch2++;
                    n--;
                }
                sb.append(ch2);
            }
            else{
                sb.append(s.charAt(i));
            }
        }
    return sb.toString();
    }
}