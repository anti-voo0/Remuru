package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: EcPointFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public enum p1 implements r1.c {
    UNKNOWN_FORMAT(0),
    UNCOMPRESSED(1),
    COMPRESSED(2),
    DO_NOT_USE_CRUNCHY_UNCOMPRESSED(3),
    UNRECOGNIZED(-1);

    public static final int COMPRESSED_VALUE = 2;
    public static final int DO_NOT_USE_CRUNCHY_UNCOMPRESSED_VALUE = 3;
    public static final int UNCOMPRESSED_VALUE = 1;
    public static final int UNKNOWN_FORMAT_VALUE = 0;
    private static final r1.d<p1> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: EcPointFormat.java */
    class a implements r1.d<p1> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public p1 a(int number) {
            return p1.a(number);
        }
    }

    /* JADX INFO: compiled from: EcPointFormat.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86645a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return p1.a(number) != null;
        }
    }

    p1(int value) {
        this.value = value;
    }

    public static p1 a(int value) {
        if (value == 0) {
            return UNKNOWN_FORMAT;
        }
        if (value == 1) {
            return UNCOMPRESSED;
        }
        if (value == 2) {
            return COMPRESSED;
        }
        if (value != 3) {
            return null;
        }
        return DO_NOT_USE_CRUNCHY_UNCOMPRESSED;
    }

    public static r1.d<p1> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86645a;
    }

    @Deprecated
    public static p1 d(int value) {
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