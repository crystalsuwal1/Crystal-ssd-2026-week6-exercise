
package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Manages a List of names.
 *
 * Your task in Issue #1:
 * 1. Add non-null names to the list.
 * 2. Iterate over the list and print each name.
 * 3. Safely remove names longer than 15 characters using an Iterator.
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
        if (name != null) {
            names.add(name);
        }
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

        for (String name : names) {
            System.out.println(name);
        }
    }

    /**
     * Removes any names from the list that are more than 15 characters in length.
     * Uses an Iterator to safely remove elements during traversal.
     */
    public void removeLongNames() {
        Iterator<String> iter = names.iterator();

        while (iter.hasNext()) {
            String name = iter.next();

            if (name.length() > 15) {
                iter.remove();
            }
        }
    }
}
