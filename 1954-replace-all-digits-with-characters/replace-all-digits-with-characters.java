class Solution {
    public String replaceDigits(String text) {
        char[] arr = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isDigit(c)) {
                arr[i]=(char) (arr[i - 1] + (c - '0'));
            }else{
                arr[i]=c;
            }
        }
        return new String(arr);
        
    }
}