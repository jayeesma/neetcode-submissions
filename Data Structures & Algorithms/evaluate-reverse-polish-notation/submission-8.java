class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack();
        int res = 0;
        for (String c : tokens) {
            if ("+-/*".contains(c)) {
                int a = stack.pop();
                int b = stack.pop();
                if (c.equals("+")) {
                    res = a + b;

                } else if (c.equals("-")) {
                    res = b - a;
                } else if (c.equals("/")) {
                    res = b / a;
                } else {
                    res = a * b;
                }
                stack.push(res);
            } else {
                stack.push(Integer.parseInt(c));
            }
        }
        return stack.pop();
    }
}
