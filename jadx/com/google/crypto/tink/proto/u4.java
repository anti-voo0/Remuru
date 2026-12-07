package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: JwtRsaSsaPkcs1Algorithm.java */
/* JADX INFO: loaded from: classes5.dex */
public enum u4 implements r1.c {
    RS_UNKNOWN(0),
    RS256(1),
    RS384(2),
    RS512(3),
    UNRECOGNIZED(-1);

    public static final int RS256_VALUE = 1;
    public static final int RS384_VALUE = 2;
    public static final int RS512_VALUE = 3;
    public static final int RS_UNKNOWN_VALUE = 0;
    private static final r1.d<u4> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1Algorithm.java */
    class a implements r1.d<u4> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u4 a(int number) {
            return u4.a(number);
        }
    }

    /* JADX INFO: compiled from: JwtRsaSsaPkcs1Algorithm.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86665a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return u4.a(number) != null;
        }
    }

    u4(int value) {
        this.value = value;
    }

    public static u4 a(int value) {
        if (value == 0) {
            return RS_UNKNOWN;
        }
        if (value == 1) {
            return RS256;
        }
        if (value == 2) {
            return RS384;
        }
        if (value != 3) {
            return null;
        }
        return RS512;
    }

    public static r1.d<u4> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86665a;
    }

    @Deprecated
    public static u4 d(int value) {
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