package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: EcdsaSignatureEncoding.java */
/* JADX INFO: loaded from: classes5.dex */
public enum z1 implements r1.c {
    UNKNOWN_ENCODING(0),
    IEEE_P1363(1),
    DER(2),
    UNRECOGNIZED(-1);

    public static final int DER_VALUE = 2;
    public static final int IEEE_P1363_VALUE = 1;
    public static final int UNKNOWN_ENCODING_VALUE = 0;
    private static final r1.d<z1> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: EcdsaSignatureEncoding.java */
    class a implements r1.d<z1> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public z1 a(int number) {
            return z1.a(number);
        }
    }

    /* JADX INFO: compiled from: EcdsaSignatureEncoding.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86683a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return z1.a(number) != null;
        }
    }

    z1(int value) {
        this.value = value;
    }

    public static z1 a(int value) {
        if (value == 0) {
            return UNKNOWN_ENCODING;
        }
        if (value == 1) {
            return IEEE_P1363;
        }
        if (value != 2) {
            return null;
        }
        return DER;
    }

    public static r1.d<z1> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86683a;
    }

    @Deprecated
    public static z1 d(int value) {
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