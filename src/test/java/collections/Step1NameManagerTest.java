package collections;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Issue #1: NameManager List & Iterator Tests")
public class Step1NameManagerTest {

    @Test
    @DisplayName("addName() stores names in insertion order and ignores null")
    void testAddName() {
        NameManager manager = new NameManager();
        manager.addName("M.Mickleson");
        manager.addName("P.Smith");
        manager.addName(null);

        List<String> stored = manager.getNames();
        assertEquals(2, stored.size(), "Two non-null names should be stored");
        assertEquals("M.Mickleson", stored.get(0));
        assertEquals("P.Smith", stored.get(1));
    }

    @Test
    @DisplayName("printNames() prints all stored names to System.out")
    void testPrintNames() {
        NameManager manager = new NameManager();
        manager.addName("Alice");
        manager.addName("Bob");

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        try {
            System.setOut(new PrintStream(out));
            manager.printNames();
        } finally {
            System.setOut(originalOut);
        }

        String printed = out.toString();
        assertTrue(printed.contains("Alice"), "Output must include 'Alice'");
        assertTrue(printed.contains("Bob"), "Output must include 'Bob'");
    }

    @Test
    @DisplayName("removeLongNames() removes names > 15 chars without ConcurrentModificationException")
    void testRemoveLongNames() {
        NameManager manager = new NameManager();
        manager.addName("M.Mickleson");             // 11 chars -> keep
        manager.addName("Johnua Taylor Biggs");     // 19 chars -> remove
        manager.addName("P.Smith");                 // 7 chars  -> keep
        manager.addName("Peter Jonathan Smythton"); // 23 chars -> remove
        manager.addName("Exactly15Chars!");         // 15 chars -> keep (boundary!)
        manager.addName("P.Thompson");              // 10 chars -> keep

        assertDoesNotThrow(manager::removeLongNames);

        List<String> remaining = manager.getNames();
        assertEquals(4, remaining.size(), "Only names <= 15 characters should remain");
        assertTrue(remaining.contains("M.Mickleson"));
        assertTrue(remaining.contains("P.Smith"));
        assertTrue(remaining.contains("Exactly15Chars!"));
        assertTrue(remaining.contains("P.Thompson"));
        assertFalse(remaining.contains("Johnua Taylor Biggs"));
        assertFalse(remaining.contains("Peter Jonathan Smythton"));
    }

    @Test
    @DisplayName("NameManager uses Iterator or Collection.removeIf safely")
    void testUsesSafeRemovalMechanism() throws IOException {
        File sourceFile = new File("src/main/java/collections/NameManager.java");
        assertTrue(sourceFile.exists());
        String content = Files.readString(sourceFile.toPath());
        assertTrue(content.contains("Iterator") || content.contains("removeIf"),
                "NameManager must use Iterator<String> (or removeIf) to safely remove elements while traversing");
    }
}
