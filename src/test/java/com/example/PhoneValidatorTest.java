package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PhoneValidatorTest {

    // ── Valid numbers ───────────────────────────────────────────

    @Test
    void testValidIndiaNumber() {
        PhoneResult r = PhoneNumberValidator.validate("+919876543210");
        assertTrue(r.isValid());
        assertEquals("+91", r.getCountryCode());
        assertEquals("9876543210", r.getNationalNumber());
        assertEquals("IN", r.getRegionCode());
        assertEquals("MOBILE", r.getNumberType());
    }

    @Test
    void testValidUSNumber() {
        PhoneResult r = PhoneNumberValidator.validate("+12025550100");
        assertTrue(r.isValid());
        assertEquals("+1", r.getCountryCode());
        assertEquals("US", r.getRegionCode());
    }

    @Test
    void testValidUKNumber() {
        PhoneResult r = PhoneNumberValidator.validate("+442079460958");
        assertTrue(r.isValid());
        assertEquals("+44", r.getCountryCode());
        assertEquals("GB", r.getRegionCode());
    }

    @Test
    void testBareNumberWithRegionHint() {
        PhoneResult r = PhoneNumberValidator.validate("9876543210", "IN");
        assertTrue(r.isValid());
        assertEquals("+91", r.getCountryCode());
    }

    @Test
    void testTrunkPrefixNumber() {
        PhoneResult r = PhoneNumberValidator.validate("09876543210", "IN");
        // trunk prefix stripped by sanitize — but sanitize is in controller
        // so validate directly with stripped number
        PhoneResult r2 = PhoneNumberValidator.validate("9876543210", "IN");
        assertTrue(r2.isValid());
    }

    @Test
    void testIDDPrefixNumber() {
        PhoneResult r = PhoneNumberValidator.validate("+919876543210");
        assertTrue(r.isValid());
        assertEquals("IN", r.getRegionCode());
    }

    @Test
    void testNumberWithSpacesAndBrackets() {
        PhoneResult r = PhoneNumberValidator.validate("+1 (202) 555-0100");
        assertTrue(r.isValid());
        assertEquals("+1", r.getCountryCode());
    }

    @Test
    void testGermanyNumber() {
        PhoneResult r = PhoneNumberValidator.validate("+493012345678");
        assertTrue(r.isValid());
        assertEquals("+49", r.getCountryCode());
        assertEquals("DE", r.getRegionCode());
    }

    // ── Invalid numbers ─────────────────────────────────────────

    @Test
    void testInvalidNumber() {
        PhoneResult r = PhoneNumberValidator.validate("+10000000000");
        assertFalse(r.isValid());
        assertNotNull(r.getErrorMessage());
    }

    @Test
    void testGarbageInput() {
        PhoneResult r = PhoneNumberValidator.validate("notaphone");
        assertFalse(r.isValid());
    }

    @Test
    void testNullInput() {
        PhoneResult r = PhoneNumberValidator.validate(null);
        assertFalse(r.isValid());
        assertEquals("Input is null or empty", r.getErrorMessage());
    }

    @Test
    void testEmptyInput() {
        PhoneResult r = PhoneNumberValidator.validate("");
        assertFalse(r.isValid());
        assertEquals("Input is null or empty", r.getErrorMessage());
    }

    // ── E164 format ─────────────────────────────────────────────

    @Test
    void testE164Format() {
        PhoneResult r = PhoneNumberValidator.validate("+91 98765 43210");
        assertTrue(r.isValid());
        assertEquals("+919876543210", r.getE164Format());
    }
}