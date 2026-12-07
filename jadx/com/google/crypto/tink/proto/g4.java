package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: JwtEcdsaAlgorithm.java */
/* JADX INFO: loaded from: classes5.dex */
public enum g4 implements r1.c {
    ES_UNKNOWN(0),
    ES256(1),
    ES384(2),
    ES512(3),
    UNRECOGNIZED(-1);

    public static final int ES256_VALUE = 1;
    public static final int ES384_VALUE = 2;
    public static final int ES512_VALUE = 3;
    public static final int ES_UNKNOWN_VALUE = 0;
    private static final r1.d<g4> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: JwtEcdsaAlgorithm.java */
    class a implements r1.d<g4> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g4 a(int number) {
            return g4.a(number);
        }
    }

    /* JADX INFO: compiled from: JwtEcdsaAlgorithm.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86608a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return g4.a(number) != null;
        }
    }

    g4(int value) {
        this.value = value;
    }

    public static g4 a(int value) {
        if (value == 0) {
            return ES_UNKNOWN;
        }
        if (value == 1) {
            return ES256;
        }
        if (value == 2) {
            return ES384;
        }
        if (value != 3) {
            return null;
        }
        return ES512;
    }

    public static r1.d<g4> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86608a;
    }

    @Deprecated
    public static g4 d(int value) {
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