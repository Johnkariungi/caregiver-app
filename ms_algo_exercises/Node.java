class Node<T> {
    T data;
    Node<T> next; // pointer 32 bit
    Node<T> prev; // for doubly LL can always walk back, cost is higher 2 pointers so 16 bit for each node
}
class LL<T> {
    Node<T> head;
}