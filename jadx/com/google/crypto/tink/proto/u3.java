package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: HpkeAead.java */
/* JADX INFO: loaded from: classes5.dex */
public enum u3 implements r1.c {
    AEAD_UNKNOWN(0),
    AES_128_GCM(1),
    AES_256_GCM(2),
    CHACHA20_POLY1305(3),
    UNRECOGNIZED(-1);

    public static final int AEAD_UNKNOWN_VALUE = 0;
    public static final int AES_128_GCM_VALUE = 1;
    public static final int AES_256_GCM_VALUE = 2;
    public static final int CHACHA20_POLY1305_VALUE = 3;
    private static final r1.d<u3> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: HpkeAead.java */
    class a implements r1.d<u3> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public u3 a(int number) {
            return u3.a(number);
        }
    }

    /* JADX INFO: compiled from: HpkeAead.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86664a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return u3.a(number) != null;
        }
    }

    u3(int value) {
        this.value = value;
    }

    public static u3 a(int value) {
        if (value == 0) {
            return AEAD_UNKNOWN;
        }
        if (value == 1) {
            return AES_128_GCM;
        }
        if (value == 2) {
            return AES_256_GCM;
        }
        if (value != 3) {
            return null;
        }
        return CHACHA20_POLY1305;
    }

    public static r1.d<u3> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86664a;
    }

    @Deprecated
    public static u3 d(int value) {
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