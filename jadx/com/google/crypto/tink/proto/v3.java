package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: HpkeKdf.java */
/* JADX INFO: loaded from: classes5.dex */
public enum v3 implements r1.c {
    KDF_UNKNOWN(0),
    HKDF_SHA256(1),
    HKDF_SHA384(2),
    HKDF_SHA512(3),
    UNRECOGNIZED(-1);

    public static final int HKDF_SHA256_VALUE = 1;
    public static final int HKDF_SHA384_VALUE = 2;
    public static final int HKDF_SHA512_VALUE = 3;
    public static final int KDF_UNKNOWN_VALUE = 0;
    private static final r1.d<v3> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: HpkeKdf.java */
    class a implements r1.d<v3> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public v3 a(int number) {
            return v3.a(number);
        }
    }

    /* JADX INFO: compiled from: HpkeKdf.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86669a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return v3.a(number) != null;
        }
    }

    v3(int value) {
        this.value = value;
    }

    public static v3 a(int value) {
        if (value == 0) {
            return KDF_UNKNOWN;
        }
        if (value == 1) {
            return HKDF_SHA256;
        }
        if (value == 2) {
            return HKDF_SHA384;
        }
        if (value != 3) {
            return null;
        }
        return HKDF_SHA512;
    }

    public static r1.d<v3> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86669a;
    }

    @Deprecated
    public static v3 d(int value) {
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