# Notes 15 - Sorting Algorithms - Part 1
## Sorting Algorithms:
### Quadratic Sorting O(N^2):
- Insertion Sort
- Selection Sort
- Bubble Sort

### More Efficient Sorting:
- Merge Sort
    - O(nlogn)
- Quick Sort
    - Its worst case performance is O(N^2), but on average it is O(nlogn)

### Linear Sorting O(N):
- Bucket Sort
- Radix Sort

## Insertion Sort:
- It is an iterative algorithm.
- After each iteration the elements from arr[ 0:i-1 ] are considered to be sorted.
- Our goal is to insert element arr[ i ] into the sorted list
- WHEN TO USE: It is best to use insertion sort when the array is ALMOST sorted.

- The algorithm assumes that the first element is sorted, then after each iteration we compare the last element of the sorted sub-array.
    - If the given element is larger then we simply add it to the end of the sorted array.
    - Else we compare it with the rest of the elements in the sorted list and shift the elements in-place until we find a spot for the new entry to the sorted sub-array.

## Selection Sort:
- We assume two parts of the array, a sorted part and an unsorted part.
- For selection sort we have to find the SMALLEST element in the array and swap it with the first element in the "unsorted part" of the array.
- After that we decrease the size of the unsorted array, and increase the size of the sorted array. We keep finding the min and swapping until we have a sorted array (unsorted size = 0)
- It has the similar nature of heapsort, with the only difference is that we are NOT using a heap.

## Bubble Sort:
- Bubble sort is one of the first sorting algorithms that you learn, it is very straight forward.
1) For every element in the list, compare it every other element.
    - If we want our array in ascending order, we look at the current element and then look at the i + i element, if the i + 1 element is smaller then we can simply swap the two.
- The overall time complexity of bubble sort is O(n^2)

## Divide and Conquer:
- These types of problems take a large problem, and then divide it into smaller sub-problems.
- This can be done recursively.
- Merge, and quick sort is an example of a divide and conquer algorithm.

## Merging Two Sorted Lists:
- Two merge two sorted sequences only a single pass is required.
1) Keep a pointer to the start of each list
2) Compare the two elements
3) Add required element to new list
4) Move pointer of the (smaller or larger depends on implementation) to pointer++;

## Merge Sort:
- First we have to split the sequence into two sub-sequences.
    - Find the size of the list
    - Divide the list into two sequences
- Then we continue making smaller lists by dividing them into two.
    - Put the two divided sequences into a binary tree.
    - Repeat until the size of the sequence is 1.

- When we reach a node with 1 element only, we TREAT it to be a sorted list.
- We then merge the two sorted sibling lists which takes O(N) and store it in the parent node.
- We do this recursively until we reach the root, and then we would have a sorted list at the root of the tree.

- This algorithm takes O(nlogn) since the height of the tree is O(logn) and at each level sorting two sorted sequences is O(n)

## Quick Sort:
- It is a divide and conquer based algorithm where we have to pick a pivot X, the sequence of elements to the left of the pivot have to be smaller than X, and the sequence of elements to the right of the pivot have to be larger than X.
- How to choose the pivot:
    - It can be chosen randomly.
    - It can either be the first or the last element of the sequence.

- We always have three groups:
    - Elements that are less than the value of the pivot
    - The single pivot
    - Elements that are greater than the value of the pivot

1) We basically partition the list into three groups.
2) Continue to partition the left and right side.
3) Repeat until the size of the partition is 1.
    - We know that in the case that we have only 3 or less elements, if we pick the following:
        - One is less than the pivot
        - One IS the pivot
        - One is greater than the pivot.
    - That means in the order of Less, Pivot, Greater will be in a sorted order.

- Unlike merge sort where we to merge the sorted sequence, here it automatically solves its self by making the problem smaller and smaller.

- Another thing to keep in mind, is that the WORST time complexity of Quicksort is O(n^2). HOWEVER, in traditional practice and on AVERAGE, this algorithm takes O(nlogn).

## In-Place Quick Sort Algorithm (Array Based)
- If the index of left is greater or equal to right index that means one of two things:
    - We only have one element in the sub-array
    - We have NO elements in the sub-array
- This method utilizes a two way partition implementation
- We can also do this method using a tree based implementation
    - Start by partitioning the groups
    - Once you reach a leaf size of 1 concatenate the lists until u reach the root

- IMPORTANT: When a right pointer points to an element that is equal to the pivot that is OKAY you can naturally move the right pointer down by one HOWEVER if the left pointer points to an element that is equal to the pivot, then that one will eventually need to be swapped with the right pointer element when both the pointers point to invalid values!

### Procedure:
1) First we put the pivot at the end of the array
2) Then in the sub-array not including the pivot we have two pointers left and right
    - Left is at the start of the sub-array
    - Right is at the end of the sub-array
    - Sub-array is the one not including the partition
3) if the current index of left/ right is pointing at an element that is in the correct side then:
    - Left goes up by one
    - Right goes down by one
4) if the current index is incorrect keep the pointer to it in its place and check out the other pointer
5) if the OTHER pointer is also incorrect, SWAP the elements pointed to by both pointers and continue the same process.

## Bucket Sort
- If we have a list of student with names and we want to sort them, we would sort them by checking the first letter of their name and then we would put them in the appropriate pile of names.
- Once we are done we collect the student in the alphabetical pile order.

- It takes O(n) to place each element in the correct bucket
- and O(n + N) to retrieve
    - Where big N is the number of piles/buckets

## Sorting Stability:
- This means that when you sort a sequence of elements, if there are two or more element of the same key, are their values preserved in the same order.

- Example: (1, a), (2, b), (1, c), the stable sorted sequence must be (1, a), (1, c), (2, b)

### Sorting Algorithms that are Stable:
- Insertion Sort
- Bucket Sort

### Sorting Algorithms that are NOT Stable:
- Quick Sort
- Selection Sort
- Heap Sort

## Lexicographic Order:
- (1, 2, 3) > (1, 1, 10)
    1) Look at the first dimension, both have 1
    2) Look at the second dimension, the first term has 2, and the second term has 1
    3) Therefore first term is larger than the second term

## Lexicographic Sort (Radix Sort):
- To sort tuples, you need to sort the keys starting from the smallest dimension to the largest dimension.
    - This means for the above example, if you were to sort it, you would look at 3 & 10, then 2 & 1, then 1 & 1.
- KEY IDEA: Start from the least significant key.
- The sorting algorithm that you use to sort the tuples starting from the least significant dimension to the most significant dimention MUST be a stable sorting algorithm.

### Radix Sort:
- Similar enough to lexicographic tuple sorting assume a secquence 1, 3, 55, 4
    - First make sure that all the elements have the same number of digits:
        - 01, 03, 55, 04
    - Then sort the least significant numbers:
        - 01, 03, 04, 55
    - Work your way up and sort the more significant digits:
        - 01, 03, 04, 55
- NOTE: Using bucket sort makes radix sort O(dim*(n + N))
    - Where dim is the dimension of the tuple
    - Where n is the total number of elements
    - Where N is the total number of buckets