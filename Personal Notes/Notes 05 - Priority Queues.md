# Notes 05 - Priority Queues

## Heap
- Min-heap: Parent's key is less than or equal to both the children keys
    - That means that the root is the smallest element
- Max-heap: Parent's key is greater than or equal to both the children keys
    - That means that the root is the largest element
- We can use a heap to implement a priority queue,

- A heap can be implemented with an array nicely WITH A COMPLETE binary Tree
    - A Complete binary tree is perfect until the n - 1 height, and everything past the n - 1 height is left skewed.

    - The node itself is at index i
        - In an array the child index is Left child: 2i + 1, Right child: 2i + 2
        - Parent index is floor(i-1)/2

    - We use an array so that we can index any element in O(1) time

### Height of a Heap
- Height is floor(log n)

### Heap Removal
- The worst case of the down-heap bubbling it is the height of the tree so O(log n)
- swap the root node with the bottom rightmost element, and then remove it, then we keep swapping from up to down, until the property of the heap tree satisfies

### Heap insertion
- The worst case of the up-heap bubbling it is the height of the tree so O(log n)
- Insert the node at the last external index (left skewed) and then swap up until the property of the heap tree satisfies or until you reach the root node.


### Heap Construction
- We chose the last internal node, in the array based case i = floor((n - 1) - 1)/2, and then we work our way i-- to tackle each internal node. So at each internal node we do a down-heap algorithm. We skip the bottom height.
- This construction takes overall O(n)


### Heap Sort Algorithm
1) Given a max-heap array we know that the root (first element) is the max term.
2) We swap the root node with the last node, and decrement the size of the heap.
3) Then we heapify the heap the swapped node by down-heap bubbling.
4) Repeat.
5) Once we are done, traversing the array would mean that it is sorted.

### Summary
- Heap must be a complete binary tree.
- Removal, insertion, and construction are the key concepts
- Heap sort in place (Array implementation).
- Know how to index children and parent.
