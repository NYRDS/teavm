/*
 *  Copyright 2025 Alexey Andreev.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package org.teavm.classlib.java.lang.reflect;

import java.lang.reflect.InvocationHandler;

public class TProxy {
    protected InvocationHandler h;

    protected TProxy(InvocationHandler h) {
        this.h = h;
    }

    public static Class<?> getProxyClass(ClassLoader loader, Class<?>... interfaces) {
        throw new UnsupportedOperationException("Proxy.getProxyClass not supported in TeaVM");
    }

    public static Object newProxyInstance(ClassLoader loader, Class<?>[] interfaces, InvocationHandler h) {
        throw new UnsupportedOperationException("Proxy.newProxyInstance not supported in TeaVM");
    }

    public static InvocationHandler getInvocationHandler(Object proxy) {
        throw new UnsupportedOperationException("Proxy.getInvocationHandler not supported in TeaVM");
    }

    public static boolean isProxyClass(Class<?> cl) {
        return false;
    }
}
