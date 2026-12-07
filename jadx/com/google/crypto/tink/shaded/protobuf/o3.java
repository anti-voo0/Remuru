package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.l;
import java.io.IOException;

/* JADX INFO: compiled from: Schema.java */
/* JADX INFO: loaded from: classes5.dex */
@y
interface o3<T> {
    void a(T message, T other);

    boolean b(T message);

    void c(T message);

    int d(T message);

    T e();

    boolean equals(T message, T other);

    void f(T message, byte[] data, int position, int limit, l.b registers) throws IOException;

    void g(T message, m3 reader, u0 extensionRegistry) throws IOException;

    void h(T message, y4 writer) throws IOException;

    int hashCode(T message);
}