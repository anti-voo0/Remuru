package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: HashType.java */
/* JADX INFO: loaded from: classes5.dex */
public enum x2 implements r1.c {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);

    public static final int SHA1_VALUE = 1;
    public static final int SHA224_VALUE = 5;
    public static final int SHA256_VALUE = 3;
    public static final int SHA384_VALUE = 2;
    public static final int SHA512_VALUE = 4;
    public static final int UNKNOWN_HASH_VALUE = 0;
    private static final r1.d<x2> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: HashType.java */
    class a implements r1.d<x2> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public x2 a(int number) {
            return x2.a(number);
        }
    }

    /* JADX INFO: compiled from: HashType.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86677a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return x2.a(number) != null;
        }
    }

    x2(int value) {
        this.value = value;
    }

    public static x2 a(int value) {
        if (value == 0) {
            return UNKNOWN_HASH;
        }
        if (value == 1) {
            return SHA1;
        }
        if (value == 2) {
            return SHA384;
        }
        if (value == 3) {
            return SHA256;
        }
        if (value == 4) {
            return SHA512;
        }
        if (value != 5) {
            return null;
        }
        return SHA224;
    }

    public static r1.d<x2> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86677a;
    }

    @Deprecated
    public static x2 d(int value) {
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