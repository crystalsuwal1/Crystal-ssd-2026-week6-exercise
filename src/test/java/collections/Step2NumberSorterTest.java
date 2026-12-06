package collections;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #2: NumberSorter Two-Stack Algorithm Tests")
public class Step2NumberSorterTest {

    private String captureSortOutput(int[] numbers, boolean ascending) {
        NumberSorter sorter = new NumberSorter();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(out));
            sorter.sort(numbers, ascending);
        } finally {
            System.setOut(originalOut);
        }
        return out.toString().trim();
    }

    @Test
    @DisplayName("sort() sorts unsorted array in ascending order")
    void testSortAscendingUnsorted() {
        String output = captureSortOutput(new int[]{1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, true);
        assertEquals("Sorted: 0 1 1 2 2 3 8 9 10 12 43 68 99 109", output);
    }

    @Test
    @DisplayName("sort() sorts already-sorted and reverse-sorted arrays ascending")
    void testSortAscendingEdgeCases() {
        assertEquals("Sorted: 1 2 3 4", captureSortOutput(new int[]{1, 2, 3, 4}, true));
        assertEquals("Sorted: 1 2 3 4", captureSortOutput(new int[]{4, 3, 2, 1}, true));
        assertEquals("Sorted: 42", captureSortOutput(new int[]{42}, true));
        assertEquals("Sorted:", captureSortOutput(new int[]{}, true));
    }

    @Test
    @DisplayName("sort() sorts arrays in descending order")
    void testSortDescending() {
        String output = captureSortOutput(new int[]{1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, false);
        assertEquals("Sorted: 109 99 68 43 12 10 9 8 3 2 2 1 1 0", output);
        assertEquals("Sorted: 4 3 2 1", captureSortOutput(new int[]{1, 2, 3, 4}, false));
        assertEquals("Sorted: 4 3 2 1", captureSortOutput(new int[]{4, 3, 2, 1}, false));
    }

    @Test
    @DisplayName("NumberSorter uses java.util.Stack for two-stack sorting")
    void testUsesStackImplementation() throws IOException {
        File sourceFile = new File("src/main/java/collections/NumberSorter.java");
        assertTrue(sourceFile.exists());
        String content = Files.readString(sourceFile.toPath());
        assertTrue(content.contains("Stack<Integer>") || content.contains("new Stack"),
                "NumberSorter must implement the two-stack algorithm using java.util.Stack");
    }
}
