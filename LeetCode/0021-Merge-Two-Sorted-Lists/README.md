
# 0021. Merge Two Sorted Lists

**Platform:** LeetCode  
**Problem Link:** [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/)  
**Problem Number:** 21  
**Difficulty:** Easy  
**Topic:** Linked Lists, Two Pointers  
**Language:** Java

---

## Problem Description

Given the heads of two sorted singly linked lists, `list1` and `list2`, merge them into one sorted linked list.

The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return the head of the merged linked list.

### What is a Linked List?

A linked list is a linear data structure consisting of nodes.

Each node contains:

- `val`: The value stored in the node.
- `next`: A reference to the next node in the linked list.

Unlike arrays, linked-list nodes are connected through references rather than stored in consecutive memory locations.

### What Does Non-Decreasing Order Mean?

Non-decreasing order means that each element must be greater than or equal to the previous element.

For example:

```text
1 → 1 → 2 → 3 → 4 → 4
```

Repeated values are allowed.

## Examples

### Example 1

**Input:**

```text
list1 = [1, 2, 4]
list2 = [1, 3, 4]
```

**Output:**

```text
[1, 1, 2, 3, 4, 4]
```

**Explanation:**

Both linked lists are already sorted.

Their nodes are merged by repeatedly selecting the smaller available value.

The final linked list is:

```text
1 → 1 → 2 → 3 → 4 → 4
```

### Example 2

**Input:**

```text
list1 = []
list2 = []
```

**Output:**

```text
[]
```

**Explanation:**

Both linked lists are empty, so the merged list is also empty.

### Example 3

**Input:**

```text
list1 = []
list2 = [0]
```

**Output:**

```text
[0]
```

**Explanation:**

The first list is empty. The second list is attached directly to the result.

## Approach: Iterative Method Using Two Pointers and a Dummy Node

The solution uses an iterative approach with two pointers and a dummy node.

Instead of creating a completely new linked list, we reuse the existing nodes and rearrange their `next` references.

### Step 1: Create a Dummy Node

```java
ListNode dummy = new ListNode(-1);
ListNode current = dummy;
```

A dummy node acts as a temporary starting point for constructing the merged list.

The `current` pointer tracks the last node in the merged list.

The dummy node simplifies the process because we do not need separate logic to handle the first node.

### Step 2: Compare the Current Nodes

```java
while (list1 != null && list2 != null)
```

The loop continues while both linked lists contain nodes.

At each iteration, compare:

```java
list1.val <= list2.val
```

The smaller node is selected and connected to the merged list.

### Step 3: Connect the Selected Node

When the first list contains the smaller value:

```java
current.next = list1;
list1 = list1.next;
```

When the second list contains the smaller value:

```java
current.next = list2;
list2 = list2.next;
```

The selected existing node is connected to the merged list, and its original list pointer advances to the next node.

### Step 4: Move the Current Pointer

```java
current = current.next;
```

After connecting a node, move `current` forward.

This ensures that the next selected node is attached after the current tail.

### Step 5: Attach the Remaining Nodes

```java
if (list1 != null) {
    current.next = list1;
} else {
    current.next = list2;
}
```

The loop stops when one of the linked lists becomes empty.

Since both original lists are already sorted, the remaining nodes in the non-empty list can be attached directly.

### Step 6: Return the Merged List

```java
return dummy.next;
```

The dummy node is only a temporary placeholder.

The actual merged linked list starts from `dummy.next`, so we return that reference.

## Java Solution

```java
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        // Create a dummy node
        ListNode dummy = new ListNode(-1);

        // Pointer to build the merged list
        ListNode current = dummy;

        // Compare nodes while both lists are not empty
        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {

                current.next = list1;
                list1 = list1.next;

            } else {

                current.next = list2;
                list2 = list2.next;
            }

            current = current.next;
        }

        // Attach the remaining nodes
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        // Return the actual head of the merged list
        return dummy.next;
    }
}
```

**Note:** The `ListNode` class is already provided by LeetCode. It does not need to be included in the submission.

## Code Explanation

### 1. Create the Dummy Node

```java
ListNode dummy = new ListNode(-1);
```

Creates a temporary starting node with the value `-1`.

This value is not included in the final result.

### 2. Initialize the Current Pointer

```java
ListNode current = dummy;
```

The `current` reference initially points to the dummy node.

It moves forward as nodes are connected to the merged list.

### 3. Check Whether Both Lists Contain Nodes

```java
while (list1 != null && list2 != null)
```

The loop continues as long as neither list has reached the end.

The `&&` operator represents logical AND, meaning both conditions must be true.

### 4. Compare Node Values

```java
if (list1.val <= list2.val)
```

Compares the values of the current nodes.

The smaller node is selected and connected to the merged list.

The `<=` operator also handles equal values.

### 5. Connect and Advance the First List

```java
current.next = list1;
list1 = list1.next;
```

- `current.next = list1` connects the selected node to the merged list.
- `list1 = list1.next` advances the first list pointer.

### 6. Connect and Advance the Second List

```java
current.next = list2;
list2 = list2.next;
```

This performs the same operations when the second list contains the smaller value.

### 7. Move the Merged-List Pointer

```java
current = current.next;
```

Moves the current pointer to the newly connected node.

### 8. Attach Remaining Nodes

```java
if (list1 != null) {
    current.next = list1;
} else {
    current.next = list2;
}
```

Connects the remaining nodes directly because their original list is already sorted.

### 9. Return the Actual Head

```java
return dummy.next;
```

Returns the first actual node of the merged linked list, excluding the temporary dummy node.

## Dry Run – Example 1

**Input:**

```text
list1 = [1, 2, 4]
list2 = [1, 3, 4]
```

Initial linked lists:

```text
list1: 1 → 2 → 4 → null

list2: 1 → 3 → 4 → null
```

Initially:

```java
dummy = new ListNode(-1);
current = dummy;
```

The merged list is initially:

```text
dummy → null
```

### Iteration 1

Current values:

```text
list1.val = 1
list2.val = 1
```

Comparison:

```text
1 <= 1 → true
```

Select the node from `list1`.

Merged portion:

```text
dummy → 1
```

Now `list1` points to `2`.

### Iteration 2

Current values:

```text
list1.val = 2
list2.val = 1
```

Comparison:

```text
2 <= 1 → false
```

Select the node from `list2`.

Merged portion:

```text
dummy → 1 → 1
```

Now `list2` points to `3`.

### Iteration 3

Current values:

```text
list1.val = 2
list2.val = 3
```

Comparison:

```text
2 <= 3 → true
```

Select the node from `list1`.

Merged portion:

```text
dummy → 1 → 1 → 2
```

Now `list1` points to `4`.

### Iteration 4

Current values:

```text
list1.val = 4
list2.val = 3
```

Comparison:

```text
4 <= 3 → false
```

Select the node from `list2`.

Merged portion:

```text
dummy → 1 → 1 → 2 → 3
```

Now `list2` points to `4`.

### Iteration 5

Current values:

```text
list1.val = 4
list2.val = 4
```

Comparison:

```text
4 <= 4 → true
```

Select the node from `list1`.

Merged portion:

```text
dummy → 1 → 1 → 2 → 3 → 4
```

Now `list1` becomes `null`.

### Attach the Remaining Nodes

The remaining nodes in `list2` are:

```text
4 → null
```

Attach them directly:

```java
current.next = list2;
```

### Final Merged Linked List

```text
1 → 1 → 2 → 3 → 4 → 4 → null
```

**Output:**

```text
[1, 1, 2, 3, 4, 4]
```

### Complete Dry-Run Table

| Iteration | list1 Value | list2 Value | Selected Node | Merged Values |
|---:|---:|---:|---|---|
| 1 | 1 | 1 | list1 | 1 |
| 2 | 2 | 1 | list2 | 1, 1 |
| 3 | 2 | 3 | list1 | 1, 1, 2 |
| 4 | 4 | 3 | list2 | 1, 1, 2, 3 |
| 5 | 4 | 4 | list1 | 1, 1, 2, 3, 4 |

The remaining node `4` from `list2` is attached directly.

## Dry Run – Example 2

**Input:**

```text
list1 = []
list2 = []
```

Both lists are empty.

The while loop does not execute because both pointers are `null`.

The remaining-list check also attaches `null`.

Finally:

```java
return dummy.next;
```

Since `dummy.next` is `null`, the result is an empty linked list.

**Output:**

```text
[]
```

## Dry Run – Example 3

**Input:**

```text
list1 = []
list2 = [0]
```

The first list is empty.

The while loop does not execute.

The remaining-list check attaches `list2`:

```java
current.next = list2;
```

The merged linked list becomes:

```text
0 → null
```

**Output:**

```text
[0]
```

## Complexity Analysis

Let:

- `m` = number of nodes in the first linked list.
- `n` = number of nodes in the second linked list.

**Time Complexity: O(m + n)**

Every node is processed at most once.

The algorithm compares the current nodes and connects them to the merged list until one list becomes empty.

The remaining nodes are attached directly.

Therefore, the time complexity is O(m + n).

**Auxiliary Space Complexity: O(1)**

Only a fixed number of references are used:

- `dummy`
- `current`
- `list1`
- `list2`

No additional array or separate collection of nodes is created.

The dummy node is a single extra node, so the auxiliary space remains O(1).

## Edge Cases

- Both linked lists are empty.
- The first linked list is empty.
- The second linked list is empty.
- Both lists contain the same values.
- One list contains fewer nodes than the other.
- The lists contain negative values.
- The lists contain duplicate values.
- One list contains all smaller values than the other.

## Key Concepts Learned

- Singly Linked Lists
- `ListNode`
- Node values (`val`)
- Node references (`next`)
- Dummy Node Technique
- Two Pointers
- Iterative Linked List Traversal
- Pointer Manipulation
- `null` handling
- `while` loop
- Conditional statements (`if-else`)
- Logical AND operator (`&&`)
- Comparison operator (`<=`)
- Reusing existing nodes
- Merging sorted linked lists

## Key Takeaway

The important idea behind Merge Two Sorted Lists is to compare the current nodes of both sorted linked lists and connect the smaller node to the merged list.

A dummy node provides a convenient starting point, while the `current` pointer keeps track of the last connected node.

Once one list becomes empty, the remaining nodes of the other list can be attached directly because they are already sorted.

This approach achieves O(m + n) time complexity and O(1) auxiliary space by reusing the original nodes and rearranging their links.
