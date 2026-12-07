package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes5.dex */
@y
abstract class n4<T, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f86964a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f86965b = 100;

    n4() {
    }

    private final void l(B unknownFields, m3 reader, int currentDepth) throws IOException {
        while (reader.m() != Integer.MAX_VALUE && m(unknownFields, reader, currentDepth)) {
        }
    }

    abstract void a(B fields, int number, int value);

    abstract void b(B fields, int number, long value);

    abstract void c(B fields, int number, T subFieldSet);

    abstract void d(B fields, int number, u value);

    abstract void e(B fields, int number, long value);

    abstract B f(Object message);

    abstract T g(Object message);

    abstract int h(T unknowns);

    abstract int i(T message);

    abstract void j(Object message);

    abstract T k(T destination, T source);

    final boolean m(B unknownFields, m3 reader, int currentDepth) throws IOException {
        int tag = reader.getTag();
        int i10 = tag >>> 3;
        int i11 = tag & 7;
        if (i11 == 0) {
            e(unknownFields, i10, reader.t());
            return true;
        }
        if (i11 == 1) {
            b(unknownFields, i10, reader.u());
            return true;
        }
        if (i11 == 2) {
            d(unknownFields, i10, reader.g());
            return true;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                return false;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            a(unknownFields, i10, reader.E());
            return true;
        }
        B bN = n();
        int i12 = (i10 << 3) | 4;
        int i13 = currentDepth + 1;
        if (i13 >= f86965b) {
            throw InvalidProtocolBufferException.j();
        }
        l(bN, reader, i13);
        if (i12 != reader.getTag()) {
            throw InvalidProtocolBufferException.c();
        }
        c(unknownFields, i10, s(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object message, B builder);

    public void p(int limit) {
        f86965b = limit;
    }

    abstract void q(Object message, T fields);

    abstract boolean r(m3 reader);

    abstract T s(B fields);

    abstract void t(T unknownFields, y4 writer) throws IOException;

    abstract void u(T unknownFields, y4 writer) throws IOException;
}