package collections;

import java.util.Stack;

/**
 * A simple number sorter based on the use of two stacks.
 *
 * Your task in Issue #2:
 * Implement sort(int[] numbers, boolean ascending) using two Stack<Integer> instances
 * (srcStack and destStack) and print the sorted numbers prefixed with "Sorted: ".
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class NumberSorter {

    /**
     * Sorts the given array of integers into order, then outputs to the console.
     *
     * @param numbers   the numbers to be sorted and output.
     * @param ascending a flag that indicates whether to sort into ascending (true)
     *                  or descending (false) order.
     */
    public void sort(int[] numbers, boolean ascending) {
        // TODO (Issue #2):
        // 1. Push all elements of 'numbers' onto srcStack.
        // 2. While srcStack is not empty:
        //    - Pop 'next' from srcStack.
        //    - While destStack is not empty and its top element is out of order
        //      (destStack.peek() > next for ascending, or destStack.peek() < next for descending),
        //      pop from destStack and push back onto srcStack.
        //    - Push 'next' onto destStack.
        // 3. Print "Sorted: " followed by each number in destStack separated by spaces, then newline.
        System.out.println("Sorted: ");
    }
}
