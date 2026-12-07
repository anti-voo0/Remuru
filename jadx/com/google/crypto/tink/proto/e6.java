package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: OutputPrefixType.java */
/* JADX INFO: loaded from: classes5.dex */
public enum e6 implements r1.c {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    WITH_ID_REQUIREMENT(5),
    UNRECOGNIZED(-1);

    public static final int CRUNCHY_VALUE = 4;
    public static final int LEGACY_VALUE = 2;
    public static final int RAW_VALUE = 3;
    public static final int TINK_VALUE = 1;
    public static final int UNKNOWN_PREFIX_VALUE = 0;
    public static final int WITH_ID_REQUIREMENT_VALUE = 5;
    private static final r1.d<e6> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: OutputPrefixType.java */
    class a implements r1.d<e6> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e6 a(int number) {
            return e6.a(number);
        }
    }

    /* JADX INFO: compiled from: OutputPrefixType.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86600a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return e6.a(number) != null;
        }
    }

    e6(int value) {
        this.value = value;
    }

    public static e6 a(int value) {
        if (value == 0) {
            return UNKNOWN_PREFIX;
        }
        if (value == 1) {
            return TINK;
        }
        if (value == 2) {
            return LEGACY;
        }
        if (value == 3) {
            return RAW;
        }
        if (value == 4) {
            return CRUNCHY;
        }
        if (value != 5) {
            return null;
        }
        return WITH_ID_REQUIREMENT;
    }

    public static r1.d<e6> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86600a;
    }

    @Deprecated
    public static e6 d(int value) {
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