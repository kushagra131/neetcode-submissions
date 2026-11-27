class MyStack {

    static class Node {
        private int val;
        private Node prev;
        private Node next;

        public Node() {}
        public Node(int val) {
            this.val = val;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public MyStack() {
        size = 0;
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;
    }
    
    // head -> 1 -> 2 -> 3 -> tail
    // follow LIFO order, add at head / top
    public void push(int x) {
        Node node = new Node(x);
        Node next = head.next;
        head.next = node;
        node.prev = head;
        node.next = next;
        next.prev = node;
        size++;
    }
    
    // head -> 1 -> 2 -> 3 -> tail
    // follow LIFO order, pop from head / top;
    public int pop() {
        Node pop = head.next;
        Node next = pop.next;
        head.next = next;
        next.prev = head;
        size--;
        return pop.val;
    }
    
    // head -> 1 -> 2 -> 3 -> tail
    // follow LIFO order, add at head / top
    public int top() {
        return head.next.val;
    }
    
    public boolean empty() {
        return (size > 0) ? false : true;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */