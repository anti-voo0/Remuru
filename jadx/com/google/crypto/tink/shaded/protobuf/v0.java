package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.e1;
import com.google.crypto.tink.shaded.protobuf.e1.c;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes5.dex */
@y
abstract class v0<T extends e1.c<T>> {
    v0() {
    }

    abstract int a(Map.Entry<?, ?> extension);

    abstract Object b(u0 extensionRegistry, o2 defaultInstance, int number);

    abstract e1<T> c(Object message);

    abstract e1<T> d(Object message);

    abstract boolean e(o2 prototype);

    abstract void f(Object message);

    abstract <UT, UB> UB g(Object containerMessage, m3 reader, Object extension, u0 extensionRegistry, e1<T> extensions, UB unknownFields, n4<UT, UB> unknownFieldSchema) throws IOException;

    abstract void h(m3 reader, Object extension, u0 extensionRegistry, e1<T> extensions) throws IOException;

    abstract void i(u data, Object extension, u0 extensionRegistry, e1<T> extensions) throws IOException;

    abstract void j(y4 writer, Map.Entry<?, ?> extension) throws IOException;

    abstract void k(Object message, e1<T> extensions);
}