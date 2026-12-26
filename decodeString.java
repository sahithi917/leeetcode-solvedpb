class Solution {
    public String decodeString(String s) {
        Stack<Integer> num = new Stack<>();
        Stack<String> str = new Stack<>();

        String result = "";
        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                count = count * 10 + (ch - '0');
            }
            else if (ch == '[') {
                num.push(count);
                str.push(result);
                count = 0;
                result = "";
            }
            else if (ch == ']') {
                int n = num.pop();
                String temp = str.pop();

                for (int j = 0; j < n; j++) {
                    temp = temp + result;
                }
                result = temp;
            }
            else {
                result = result + ch;
            }
        }

        return result;
    }
}
