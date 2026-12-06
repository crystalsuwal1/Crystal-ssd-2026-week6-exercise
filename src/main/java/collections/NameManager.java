package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Manages a List of names.
 *
 * Your task in Issue #1:
 * 1. Complete addName(String name) to add non-null names to the list.
 * 2. Complete printNames() to iterate over the list and print each name.
 * 3. Complete removeLongNames() to safely remove any name longer than 15 characters
 *    using an Iterator (avoiding ConcurrentModificationException).
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class NameManager {

    /**
     * List of stored names.
     */
    private List<String> names = new ArrayList<>();

    /**
     * Adds a name to the list.
     *
     * @param name the name to be added
     */
    public void addName(String name) {
        // TODO (Issue #1): Add the name to the 'names' list (ignore null values)
    }

    /**
     * Returns an unmodifiable view of the stored names.
     *
     * @return list of currently stored names
     */
    public List<String> getNames() {
        return Collections.unmodifiableList(names);
    }

    /**
     * Prints all the names in the list.
     */
    public void printNames() {
        System.out.println("\nNames List is as follows : \n--------------------------\n");
        // TODO (Issue #1): Iterate over 'names' and print each name to System.out
    }

    /**
     * Removes any names from the list that are more than 15 characters in length.
     * Uses an Iterator to safely remove elements during traversal.
     */
    public void removeLongNames() {
        // TODO (Issue #1): Obtain an Iterator<String> from 'names' and safely remove
        // any name with name.length() > 15 using iter.remove()
    }
}
