
class Queue { /* Queues always dequeue elements from the begining */
    /* size & pointers */
    private static int capacity, head, tail;
    /* Queue - FIFO */
    private static int queue[];

    /* two methods enqueue and dequeue */
    void enqueue(int data) {     /* 0(1) operation */   
        /* check is the queue is full */
        if (capacity == tail)
        int tail = 0;
        if (t == arr.length)
            growArray();
            arr[t++] == data;  
    }

    void enqueue2(int data, int[] arr) {
        int t = 0; /* for initial values in the array when empty */
        int count = 0; /* number of occupants == max capacity in the room */
        if (count == arr.length) {
            growArray(arr); /* double in size, then copy elements when there's no more room in array */
            arr[t] = data; /* after adding elements in the arr, increment the count */
            t = (t + 1) % arr.length; /* operation to use the count to find free space in array and utilze the space
                circle back elements to come back to the begining of array when there's room 
                % is what takes us back to 0, the begining when it reaches the end of the array 
                (4 % 4 = 0) t will b back to 0 when 4 is outside the bounds */
            count++; /* keeps track of the elements in the arr */
        }
    }

    void growArray(int arr1) {
        int[] arr2 = new int[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            arr2[i] = arr1[i];
        }
    }

    void dequeue(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr.length != null || arr.length != 0) {
                queue.remove(i);
            }
        }
    }

    T dequeue2FromHead() { /* using generics that's reusable */
        /* remove elements at the tail to avoid shifting by incrementing the head pointer */
        int[] arr;
        int count = 0; /* track the elements in the array after enqueue and dequeue */
        T deque;
        if (arr == null || arr.length == 0) {
            if (head == tail) { /* empty */
                System.out.print("Queue is empty.")
            } else {
                deque = arr[head];
                arr[head] == null; /* remove element, increment the head pointer
                    handle generics default(T) in c# for value and reference types */
                    head = (head + 1) % arr.length; /* circle back to the begining when removing elements */
                count--;
            }
        }
        return deque;
    }
}
class ImplementQueueUsingArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };

    }
}