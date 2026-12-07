package com.google.crypto.tink.proto;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: KeyStatusType.java */
/* JADX INFO: loaded from: classes5.dex */
public enum l5 implements r1.c {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    private static final r1.d<l5> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: KeyStatusType.java */
    class a implements r1.d<l5> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l5 a(int number) {
            return l5.a(number);
        }
    }

    /* JADX INFO: compiled from: KeyStatusType.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86631a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return l5.a(number) != null;
        }
    }

    l5(int value) {
        this.value = value;
    }

    public static l5 a(int value) {
        if (value == 0) {
            return UNKNOWN_STATUS;
        }
        if (value == 1) {
            return ENABLED;
        }
        if (value == 2) {
            return DISABLED;
        }
        if (value != 3) {
            return null;
        }
        return DESTROYED;
    }

    public static r1.d<l5> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86631a;
    }

    @Deprecated
    public static l5 d(int value) {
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