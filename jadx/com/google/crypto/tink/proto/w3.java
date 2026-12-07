package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: HpkeKem.java */
/* JADX INFO: loaded from: classes5.dex */
public enum w3 implements r1.c {
    KEM_UNKNOWN(0),
    DHKEM_X25519_HKDF_SHA256(1),
    DHKEM_P256_HKDF_SHA256(2),
    DHKEM_P384_HKDF_SHA384(3),
    DHKEM_P521_HKDF_SHA512(4),
    UNRECOGNIZED(-1);

    public static final int DHKEM_P256_HKDF_SHA256_VALUE = 2;
    public static final int DHKEM_P384_HKDF_SHA384_VALUE = 3;
    public static final int DHKEM_P521_HKDF_SHA512_VALUE = 4;
    public static final int DHKEM_X25519_HKDF_SHA256_VALUE = 1;
    public static final int KEM_UNKNOWN_VALUE = 0;
    private static final r1.d<w3> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: HpkeKem.java */
    class a implements r1.d<w3> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public w3 a(int number) {
            return w3.a(number);
        }
    }

    /* JADX INFO: compiled from: HpkeKem.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86673a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return w3.a(number) != null;
        }
    }

    w3(int value) {
        this.value = value;
    }

    public static w3 a(int value) {
        if (value == 0) {
            return KEM_UNKNOWN;
        }
        if (value == 1) {
            return DHKEM_X25519_HKDF_SHA256;
        }
        if (value == 2) {
            return DHKEM_P256_HKDF_SHA256;
        }
        if (value == 3) {
            return DHKEM_P384_HKDF_SHA384;
        }
        if (value != 4) {
            return null;
        }
        return DHKEM_P521_HKDF_SHA512;
    }

    public static r1.d<w3> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86673a;
    }

    @Deprecated
    public static w3 d(int value) {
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