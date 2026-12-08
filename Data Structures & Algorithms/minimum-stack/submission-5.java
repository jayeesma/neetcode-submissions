class MinStack {
    Stack<Integer> stack;
    Stack<Integer> stack2;

    public MinStack() {
        this.stack = new Stack();
        this.stack2 = new Stack();
    }

    public void push(int val) {
        stack.push(val);

        if (!stack2.isEmpty()) {
            stack2.push(Math.min(val, stack2.peek()));
        } else {
            stack2.push(val);
        }
    }

    public void pop() {
        if (!stack.isEmpty()) {
            stack2.pop();
            stack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return stack2.peek();
    }
}
