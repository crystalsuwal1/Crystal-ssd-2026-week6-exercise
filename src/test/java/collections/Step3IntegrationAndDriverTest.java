package collections;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #3: Driver Integration & End-to-End Verification")
public class Step3IntegrationAndDriverTest {

    @Test
    @DisplayName("Driver.main executes NameManager and NumberSorter end-to-end")
    void testDriverExecution() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(out));
            assertDoesNotThrow(() -> Driver.main(new String[]{}));
        } finally {
            System.setOut(originalOut);
        }

        String output = out.toString();
        assertTrue(output.contains("M.Mickleson"), "Driver output should contain short names");
        assertTrue(output.contains("Peter Jonathan Smythton"), "Initial print should include long names");
        assertTrue(output.contains("Sorted: 0 1 1 2 2 3 8 9 10 12 43 68 99 109"),
                "Driver output should include ascending sorted array");
        assertTrue(output.contains("Sorted: 109 99 68 43 12 10 9 8 3 2 2 1 1 0"),
                "Driver output should include descending sorted array");
    }
}
