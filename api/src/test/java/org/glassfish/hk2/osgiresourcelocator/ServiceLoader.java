/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v. 1.0, which is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */

package org.glassfish.hk2.osgiresourcelocator;

/**
 * Test stand-in for the HK2 OSGi resource locator. Like the real one when it
 * has not been initialized, {@code lookupProviderClasses} returns {@code null}.
 */
public final class ServiceLoader {

    private ServiceLoader() {
    }

    public static <T> Iterable<Class<?>> lookupProviderClasses(Class<T> serviceClass) {
        return null;
    }
}
