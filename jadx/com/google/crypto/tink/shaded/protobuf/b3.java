package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: NullValue.java */
/* JADX INFO: loaded from: classes5.dex */
public enum b3 implements r1.c {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final r1.d<b3> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: NullValue.java */
    class a implements r1.d<b3> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b3 a(int number) {
            return b3.a(number);
        }
    }

    /* JADX INFO: compiled from: NullValue.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86769a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return b3.a(number) != null;
        }
    }

    b3(int value) {
        this.value = value;
    }

    public static b3 a(int value) {
        if (value != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static r1.d<b3> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86769a;
    }

    @Deprecated
    public static b3 d(int value) {
        return a(value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.r1.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}