package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: JwtHmacAlgorithm.java */
/* JADX INFO: loaded from: classes5.dex */
public enum o4 implements r1.c {
    HS_UNKNOWN(0),
    HS256(1),
    HS384(2),
    HS512(3),
    UNRECOGNIZED(-1);

    public static final int HS256_VALUE = 1;
    public static final int HS384_VALUE = 2;
    public static final int HS512_VALUE = 3;
    public static final int HS_UNKNOWN_VALUE = 0;
    private static final r1.d<o4> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: JwtHmacAlgorithm.java */
    class a implements r1.d<o4> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o4 a(int number) {
            return o4.a(number);
        }
    }

    /* JADX INFO: compiled from: JwtHmacAlgorithm.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86640a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return o4.a(number) != null;
        }
    }

    o4(int value) {
        this.value = value;
    }

    public static o4 a(int value) {
        if (value == 0) {
            return HS_UNKNOWN;
        }
        if (value == 1) {
            return HS256;
        }
        if (value == 2) {
            return HS384;
        }
        if (value != 3) {
            return null;
        }
        return HS512;
    }

    public static r1.d<o4> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86640a;
    }

    @Deprecated
    public static o4 d(int value) {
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