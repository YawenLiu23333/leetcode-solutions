import java.util.AbstractMap.SimpleEntry;

class Solution {
    public String decodeString(String s) {
        int num = 0;
        String cur = "";
        Stack<SimpleEntry<Integer, String>> stack = new Stack<>();

        for(int i = 0; i < s.length(); i ++){
            char c = s.charAt(i);
            if (Character.isDigit(c)){
                num = num * 10 + (c - '0');
            } else if (c == ']'){
                SimpleEntry <Integer, String> pair = stack.pop();
                cur = pair.getValue() + cur.repeat(pair.getKey());
            } else if(c == '['){
                stack.push(new SimpleEntry<>(num, cur));
                num = 0;
                cur = "";
            } else {
                cur += c;
            }
        }
        return cur;
    }
}