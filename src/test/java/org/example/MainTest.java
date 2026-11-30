package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void checkingSumOfNumbers() {
        assertEquals(4, Main.sum(1,3));
        assertEquals(23, Main.sum(10,13));
        assertEquals(44, Main.sum(11,33));
        assertEquals(77, Main.sum(23,54));
    }

    @Test
    void shouldReturnTrueForEvenAndFalseForOddNumbers(){
        assertTrue(Main.isEvent(2));
        assertTrue(Main.isEvent(4));
        assertTrue(Main.isEvent(6));
        assertTrue(Main.isEvent(-10));

        assertFalse(Main.isEvent(3));
        assertFalse(Main.isEvent(13));
        assertFalse(Main.isEvent(15));
        assertFalse(Main.isEvent(37));
        assertFalse(Main.isEvent(-67));
    }

    @Test
    void shouldReturnFirstCharacterForValidString() {
        assertEquals('H',Main.getFirstCharacter("Hello"));
        assertEquals('W',Main.getFirstCharacter("World"));
        assertEquals('X',Main.getFirstCharacter("this is"));
        assertEquals('J',Main.getFirstCharacter("Java"));
        assertEquals('D',Main.getFirstCharacter("Developer"));
    }

//--------------------------------------------------------------------------------

    @Test
    void shouldReturnReversedTextForValidString() {
        assertEquals("avaJ",Main.reverseString("Java"));
        assertEquals("olleH",Main.reverseString("Hello"));
        assertEquals("dlroW",Main.reverseString("World"));
        assertEquals("emaN yM",Main.reverseString("My Name"));
        assertEquals("xelA si",Main.reverseString("is Alex"));
    }

    @Test
    void shouldReturnTrueForPalindrome() {
        assertTrue(Main.isPalindrome("Otto"));
        assertTrue(Main.isPalindrome("Anna"));
        assertTrue(Main.isPalindrome("level"));
        assertTrue(Main.isPalindrome("radar"));
    }

    @Test
    void shouldReturnFalseForPalindrome() {
        assertFalse(Main.isPalindrome("Java"));
        assertFalse(Main.isPalindrome("Core"));
        assertFalse(Main.isPalindrome("Hello"));
        assertFalse(Main.isPalindrome("World"));
        assertFalse(Main.isPalindrome(null));
    }

    @Test
    void shouldCountVowelsCorrectly() {
        assertEquals(2, Main.countVowels("Hallo"));
        assertEquals(5, Main.countVowels("Aeiou"));
        assertEquals(5, Main.countVowels("AEIOU"));
        assertEquals(5, Main.countVowels("Programmieren"));
        assertEquals(3, Main.countVowels("Hallo Welt!"));
    }

    @Test
    void shouldReturnZeroWhenNoVowelsPresent() {
        assertEquals(0, Main.countVowels("Rhtr"));
        assertEquals(0, Main.countVowels("12345 !?"));
        assertEquals(0, Main.countVowels(""));
        assertEquals(0, Main.countVowels(null));
    }


}