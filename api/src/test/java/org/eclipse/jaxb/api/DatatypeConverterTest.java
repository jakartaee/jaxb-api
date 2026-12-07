/*
 * Copyright (c) 2023, 2024 Oracle and/or its affiliates. All rights reserved.
 * Copyright (c) 2025, 2026 Contributors to the Eclipse Foundation. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v. 1.0, which is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

package org.eclipse.jaxb.api;

import jakarta.xml.bind.DatatypeConverter;
import org.junit.Assert;
import org.junit.Test;

public class DatatypeConverterTest {

    @Test
    public void testParseBoolean() {
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean(null));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean(""));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("11"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("1A"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("non"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("fals"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("falses"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("false s"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("falst"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("tru"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("trux"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("truu"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("truxx"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("truth"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("truelle"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("truec"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("true c"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("oui"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("t"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("f"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean(" t"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("f "));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("\tt\n"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("tr"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("fa"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("x"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean(" "));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("   "));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("\t\n"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("TRUE"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("False"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBoolean("2"));


        Assert.assertEquals(false, DatatypeConverter.parseBoolean("0"));
        Assert.assertEquals(false, DatatypeConverter.parseBoolean(" 0"));
        Assert.assertEquals(false, DatatypeConverter.parseBoolean(" 0 "));
        Assert.assertEquals(false, DatatypeConverter.parseBoolean("0 "));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean("1"));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean(" 1"));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean(" 1 "));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean("1 "));
        Assert.assertEquals(false, DatatypeConverter.parseBoolean("false"));
        Assert.assertEquals(false, DatatypeConverter.parseBoolean(" false"));
        Assert.assertEquals(false, DatatypeConverter.parseBoolean("false "));
        Assert.assertEquals(false, DatatypeConverter.parseBoolean(" false "));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean("true"));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean(" true"));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean("true "));
        Assert.assertEquals(true, DatatypeConverter.parseBoolean(" true "));
    }

    @Test 
    public void testPrint() { 
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printInteger(null));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printDateTime(null));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printHexBinary(null));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printTime(null));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printDate(null));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printDecimal(null));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printBase64Binary(null));
        
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printShort(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printFloat(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printBoolean(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printByte(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printUnsignedInt(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printString(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printInt(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printLong(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printDouble(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printQName(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printUnsignedShort(null));
        //Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.printAnySimpleType(null));
        
    } 

    @Test
    public void testBase64() {
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBase64Binary("Qxx=="));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBase64Binary("SGVsbG8sIJdvcmxkIQQxx=="));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseBase64Binary("dGhpcyBpcyB\nhbiBleGFtcGxl=="));

        Assert.assertEquals("", new String(DatatypeConverter.parseBase64Binary("")));
        Assert.assertEquals("f", new String(DatatypeConverter.parseBase64Binary("Zg==")));
        Assert.assertEquals("fo", new String(DatatypeConverter.parseBase64Binary("Zm8=")));
        Assert.assertEquals("foo", new String(DatatypeConverter.parseBase64Binary("Zm9v")));
        Assert.assertEquals("foob", new String(DatatypeConverter.parseBase64Binary("Zm9vYg==")));
        Assert.assertEquals("fooba", new String(DatatypeConverter.parseBase64Binary("Zm9vYmE=")));
        Assert.assertEquals("foobar", new String(DatatypeConverter.parseBase64Binary("Zm9vYmFy")));
        Assert.assertEquals("this is an example", new String(DatatypeConverter.parseBase64Binary("dGhpcyBpcyB hbiBleGFtcGxl")));
        Assert.assertEquals("this is an example", new String(DatatypeConverter.parseBase64Binary("dGhpcyBpcyB\nhbiBleGFtcGxl")));
        Assert.assertEquals("this is an example", new String(DatatypeConverter.parseBase64Binary("dGhpcyBpcyB\thbiBleGFtcGxl")));

        Assert.assertNotEquals("Hello, world!", new String(DatatypeConverter.parseBase64Binary("SGVsbG8sIJdvcmxkIQ==")));

        Assert.assertEquals("Hello, world!", new String(DatatypeConverter.parseBase64Binary("SGVsbG8sIHdvcmxkIQ==")));

        // characters outside the ASCII range are not part of the base64 alphabet and are skipped
        Assert.assertEquals("foo", new String(DatatypeConverter.parseBase64Binary("Zm9v\u00e9")));
        Assert.assertEquals("foo", new String(DatatypeConverter.parseBase64Binary("\u00e9Zm9v")));
        Assert.assertEquals("foo", new String(DatatypeConverter.parseBase64Binary("Zm\u20ac9v")));
        Assert.assertEquals("foo", new String(DatatypeConverter.parseBase64Binary("Zm9v\u0080")));
        Assert.assertEquals("foo", new String(DatatypeConverter.parseBase64Binary("Zm9v\uffff")));
        Assert.assertEquals("f", new String(DatatypeConverter.parseBase64Binary("Zg==\u00e9")));
        Assert.assertEquals("", new String(DatatypeConverter.parseBase64Binary("\u00e9")));
    }

    @Test
    public void testLexicalLengthLimit() {
        String ok = "9".repeat(1_000);
        Assert.assertEquals(new java.math.BigInteger(ok), DatatypeConverter.parseInteger(" +" + ok + " "));
        Assert.assertEquals(new java.math.BigDecimal(ok + ".5"), DatatypeConverter.parseDecimal(ok + ".5"));

        String tooLong = "9".repeat(1_000_000);
        Assert.assertThrows(NumberFormatException.class, () -> DatatypeConverter.parseInteger(tooLong));
        Assert.assertThrows(NumberFormatException.class, () -> DatatypeConverter.parseDecimal(tooLong));
        Assert.assertThrows(NumberFormatException.class, () -> DatatypeConverter.parseDecimal("0." + tooLong));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseDateTime(tooLong + "-01-01T00:00:00"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseDateTime("2026-01-01T00:00:00." + tooLong));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseDate(tooLong + "-01-01"));
        Assert.assertThrows(IllegalArgumentException.class, () -> DatatypeConverter.parseTime("00:00:00." + tooLong));

        Assert.assertEquals(2026, DatatypeConverter.parseDateTime("2026-12-07T10:00:00.123Z").get(java.util.Calendar.YEAR));
        Assert.assertEquals(2026, DatatypeConverter.parseDate("2026-12-07").get(java.util.Calendar.YEAR));
        Assert.assertEquals(10, DatatypeConverter.parseTime("10:00:00").get(java.util.Calendar.HOUR_OF_DAY));
    }
}
