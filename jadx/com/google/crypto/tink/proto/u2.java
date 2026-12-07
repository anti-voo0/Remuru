package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: EllipticCurveType.java */
/* JADX INFO: loaded from: classes5.dex */
public enum u2 implements r1.c {
    UNKNOWN_CURVE(0),
    NIST_P256(2),
    NIST_P384(3),
    NIST_P521(4),
    CURVE25519(5),
    UNRECOGNIZED(-1);

    public static final int CURVE25519_VALUE = 5;
    public static final int NIST_P256_VALUE = 2;
    public static final int NIST_P384_VALUE = 3;
    public static final int NIST_P521_VALUE = 4;
    public static final int UNKNOWN_CURVE_VALUE = 0;
    private static final r1.d<u2> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: EllipticCurveType.java */
    class a implements r1.d<u2> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u2 a(int number) {
            return u2.a(number);
        }
    }

    /* JADX INFO: compiled from: EllipticCurveType.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86663a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return u2.a(number) != null;
        }
    }

    u2(int value) {
        this.value = value;
    }

    public static u2 a(int value) {
        if (value == 0) {
            return UNKNOWN_CURVE;
        }
        if (value == 2) {
            return NIST_P256;
        }
        if (value == 3) {
            return NIST_P384;
        }
        if (value == 4) {
            return NIST_P521;
        }
        if (value != 5) {
            return null;
        }
        return CURVE25519;
    }

    public static r1.d<u2> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86663a;
    }

    @Deprecated
    public static u2 d(int value) {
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