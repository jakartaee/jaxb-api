/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v. 1.0, which is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

package org.eclipse.jaxb.api;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import org.junit.Assert;
import org.junit.Test;

/**
 * The OSGi resource locator on the test path returns {@code null} from
 * {@code lookupProviderClasses}. Lookup must fall through to the default
 * provider (absent here, so a {@link JAXBException}) instead of failing
 * with a {@link NullPointerException}.
 */
public class OSGiServiceLoaderTest {

    @Test
    public void testNullOSGiProvidersForClasses() {
        JAXBException exception = Assert.assertThrows(JAXBException.class,
                () -> JAXBContext.newInstance(String.class));
        Assert.assertTrue(exception.getLinkedException() instanceof ClassNotFoundException);
    }

    @Test
    public void testNullOSGiProvidersForContextPath() {
        JAXBException exception = Assert.assertThrows(JAXBException.class,
                () -> JAXBContext.newInstance("org.eclipse.jaxb.api", getClass().getClassLoader()));
        Assert.assertTrue(exception.getLinkedException() instanceof ClassNotFoundException);
    }
}
