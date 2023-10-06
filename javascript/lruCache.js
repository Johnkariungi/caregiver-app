class Node {
    constructor(key, value, next=null, prev=null) {
        this.key = key;
        this.value = value;
        this.next = next;
        this.prev = prev;
    }
}

class LRU {
    constructor(limit=10) {
        this.size = 0;
        this.limit = limit;
        this.head = null;
        this.tail = null;
        this.cache = {};
    }
    write(key, value) {
        this.ensureLimit();

        if(!this.head) {
            this.head = this.tail = new Node(key, value);
        } else {
            const node = new Node(key, value, this.head);
            this.head.prev = node;
            this.head = node;
        }
        // update the cache map
        this.cache[key] = this.head;
        this.size++;
    }
    // read cache map, initialize node as new Head of LinkedList
    read(key) {
        if (this.cache[key]) {
            const value = this.cache[key].value;
            // node removed
            this.remove(key);
            // Most Recently Used - write node again to the head of the LL
            this.write(key, value);
            return value;
        }
        console.log('item not available in cache for ${key}');
    }

    remove(key) {
        const node = this.cache[key];
        if (node.prev !== null) {
            node.prev.next = node.next;
        } else {
            this.head = node.next;
        }
        if (node.next !== null) {
            node.next.prev = node.prev;
        } else {
            this.tail = node.prev;
        }
        delete  this.cache[key];
        this.size--;
    }

    ensureLimit() {
        if (this.size == this.limit) {
            this.remove(this.tail.key);
        }
    }

    clear() {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.cache = {};
    }

    // invokes callback function with every chain and index of the node.
    forEach(fn) {
        let node = this.head;
        let counter = 0;

        while (node) {
            fn(node, counter);
            node = node.next;
            counter++;
        }
    };

    // iterate over LRU for..of loop
    [Symbol.iterator]() {
        let node = this.head;
        while (node) {
            yield node; // used to pause and resume a generator
            node = node.next;
        }
    }
}

let lruCache = new LRU(3);
lruCache.write('a', 123);
lruCache.write('b', 456);
lruCache.write('c', 789);
lruCache.read('d');

// max limit 3 reached. Try add new element
lruCache.write('d', 0);