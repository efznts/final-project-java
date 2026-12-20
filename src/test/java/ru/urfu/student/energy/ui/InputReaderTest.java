package ru.urfu.student.energy.ui;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InputReaderTest {

    private InputReader readerOf(String text) {
        return new InputReader(new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)));
    }

    @Test
    public void testReadDoubleRepeatsOnWrongInput() {
        InputReader input = readerOf("abc\n-5\n2,5\n");
        assertEquals(2.5, input.readDouble("m: ", 0, false), 0.0001);
    }

    @Test
    public void testReadDoubleZeroAllowedOnlyIfIncluded() {
        assertEquals(0, readerOf("0\n").readDouble("v: ", 0, true), 0.0001);
        assertEquals(1, readerOf("0\n1\n").readDouble("m: ", 0, false), 0.0001);
    }

    @Test
    public void testReadInt() {
        assertEquals(2, readerOf("9\nх\n2\n").readInt("тип: ", 1, 3));
    }

    @Test
    public void testReadNonEmpty() {
        assertEquals("Лада", readerOf("\n   \nЛада\n").readNonEmpty("name: "));
    }

    @Test
    public void testMenuCommand() {
        assertTrue(MenuCommand.fromCode("2").isPresent());
        assertEquals(MenuCommand.EXIT, MenuCommand.fromCode("0").get());
        assertTrue(MenuCommand.fromCode("9").isEmpty());
    }
}
