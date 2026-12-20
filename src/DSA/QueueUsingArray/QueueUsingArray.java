package DSA.QueueUsingArray;

public class QueueUsingArray {

    private int[] data = new int[4];
    private int front = 0; // index of the first element
    private int size = 0;

    public void enqueue(int x) {
        if (size == data.length)
            grow();
        data[(front + size) % data.length] = x; // rear slot, wraps around
        size++;
    }

    public int dequeue() {
        if (isEmpty())
            throw new IllegalStateException("Queue is empty");
        int val = data[front];
        front = (front + 1) % data.length;
        size--;
        return val;
    }

    public int peek() {
        if (isEmpty())
            throw new IllegalStateException("Queue is empty");
        return data[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void grow() {
        int[] bigger = new int[data.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[(front + i) % data.length]; // unwrap in order
        }
        data = bigger;
        front = 0;
    }

    public static void main(String[] args) {
        QueueUsingArray queue = new QueueUsingArray();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Size: " + queue.size());       // 3
        System.out.println("Peek: " + queue.peek());       // 10
        System.out.println("Dequeue: " + queue.dequeue()); // 10

        queue.enqueue(40);
        queue.enqueue(50); // wraps around to index 0, the free slot
        queue.enqueue(60); // array is full, so it grows from 4 to 8

        System.out.println("Size after growing: " + queue.size()); // 5
        while (!queue.isEmpty()) {
            System.out.println("Dequeue: " + queue.dequeue()); // 20, 30, 40, 50, 60
        }

        try {
            queue.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
