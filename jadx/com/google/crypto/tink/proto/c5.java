package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: JwtRsaSsaPssAlgorithm.java */
/* JADX INFO: loaded from: classes5.dex */
public enum c5 implements r1.c {
    PS_UNKNOWN(0),
    PS256(1),
    PS384(2),
    PS512(3),
    UNRECOGNIZED(-1);

    public static final int PS256_VALUE = 1;
    public static final int PS384_VALUE = 2;
    public static final int PS512_VALUE = 3;
    public static final int PS_UNKNOWN_VALUE = 0;
    private static final r1.d<c5> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: JwtRsaSsaPssAlgorithm.java */
    class a implements r1.d<c5> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c5 a(int number) {
            return c5.a(number);
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPssAlgorithm.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86592a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return c5.a(number) != null;
        }
    }

    c5(int value) {
        this.value = value;
    }

    public static c5 a(int value) {
        if (value == 0) {
            return PS_UNKNOWN;
        }
        if (value == 1) {
            return PS256;
        }
        if (value == 2) {
            return PS384;
        }
        if (value != 3) {
            return null;
        }
        return PS512;
    }

    public static r1.d<c5> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86592a;
    }

    @Deprecated
    public static c5 d(int value) {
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