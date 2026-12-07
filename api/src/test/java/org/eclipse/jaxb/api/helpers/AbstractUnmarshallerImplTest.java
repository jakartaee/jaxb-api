/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v. 1.0, which is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

package org.eclipse.jaxb.api.helpers;

import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.UnmarshallerHandler;
import jakarta.xml.bind.helpers.AbstractUnmarshallerImpl;

import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.xml.XMLConstants;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLStreamReader;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.w3c.dom.Node;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/**
 * Tests the default {@link XMLReader} configuration of {@link AbstractUnmarshallerImpl}.
 */
public class AbstractUnmarshallerImplTest {

    private static final String CONTENT = "external-content";

    @TempDir
    Path tmp;

    @Test
    public void testReaderUsesSecureProcessing() throws Exception {
        XMLReader reader = new TextUnmarshaller().reader();
        Assertions.assertTrue(reader.getFeature(XMLConstants.FEATURE_SECURE_PROCESSING));
    }

    @Test
    public void testInternalEntityIsExpanded() throws Exception {
        String xml = "<?xml version='1.0'?><!DOCTYPE foo [<!ENTITY e 'internal'>]><foo>&e;</foo>";
        Assertions.assertEquals("internal", new TextUnmarshaller().unmarshal(new StringReader(xml)));
    }

    @Test
    public void testExternalGeneralEntityIsNotResolved() throws Exception {
        Path ext = Files.write(tmp.resolve("ext.txt"), CONTENT.getBytes(StandardCharsets.UTF_8));
        String xml = "<?xml version='1.0'?><!DOCTYPE foo [<!ENTITY e SYSTEM '"
                + ext.toUri() + "'>]><foo>&e;</foo>";
        assertNotResolved(xml);
    }

    @Test
    public void testExternalParameterEntityIsNotResolved() throws Exception {
        Path ext = Files.write(tmp.resolve("ext.txt"), CONTENT.getBytes(StandardCharsets.UTF_8));
        Path dtd = Files.write(tmp.resolve("ext.dtd"),
                ("<!ENTITY e SYSTEM '" + ext.toUri() + "'>").getBytes(StandardCharsets.UTF_8));
        String xml = "<?xml version='1.0'?><!DOCTYPE foo [<!ENTITY % p SYSTEM '"
                + dtd.toUri() + "'> %p;]><foo>&e;</foo>";
        assertNotResolved(xml);
    }

    @Test
    public void testExternalDtdIsNotLoaded() throws Exception {
        Path dtd = Files.write(tmp.resolve("ext.dtd"),
                ("<!ENTITY e '" + CONTENT + "'>").getBytes(StandardCharsets.UTF_8));
        String xml = "<?xml version='1.0'?><!DOCTYPE foo SYSTEM '" + dtd.toUri() + "'><foo>&e;</foo>";
        assertNotResolved(xml);
    }

    private static void assertNotResolved(String xml) {
        try {
            Object result = new TextUnmarshaller().unmarshal(new StringReader(xml));
            Assertions.assertFalse(String.valueOf(result).contains(CONTENT), "external content was resolved");
        } catch (JAXBException e) {
            // expected with parsers which reject external access
        }
    }

    private static final class TextUnmarshaller extends AbstractUnmarshallerImpl {

        XMLReader reader() throws JAXBException {
            return getXMLReader();
        }

        @Override
        protected Object unmarshal(XMLReader reader, InputSource source) throws JAXBException {
            StringBuilder sb = new StringBuilder();
            reader.setContentHandler(new DefaultHandler() {
                @Override
                public void characters(char[] ch, int start, int length) {
                    sb.append(ch, start, length);
                }
            });
            reader.setErrorHandler(new DefaultHandler());
            try {
                reader.parse(source);
            } catch (IOException | SAXException e) {
                throw new JAXBException(e);
            }
            return sb.toString();
        }

        @Override
        public Object unmarshal(Node node) {
            throw new UnsupportedOperationException();
        }

        @Override
        public UnmarshallerHandler getUnmarshallerHandler() {
            throw new UnsupportedOperationException();
        }

        @Override
        public Object unmarshal(XMLStreamReader reader) {
            throw new UnsupportedOperationException();
        }

        @Override
        public Object unmarshal(XMLEventReader reader) {
            throw new UnsupportedOperationException();
        }
    }
}
