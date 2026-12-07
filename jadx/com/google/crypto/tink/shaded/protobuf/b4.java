package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.r1;

/* JADX INFO: compiled from: Syntax.java */
/* JADX INFO: loaded from: classes5.dex */
public enum b4 implements r1.c {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    SYNTAX_EDITIONS(2),
    UNRECOGNIZED(-1);

    public static final int SYNTAX_EDITIONS_VALUE = 2;
    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final r1.d<b4> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: Syntax.java */
    class a implements r1.d<b4> {
        a() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b4 a(int number) {
            return b4.a(number);
        }
    }

    /* JADX INFO: compiled from: Syntax.java */
    private static final class b implements r1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r1.e f86770a = new b();

        private b() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.r1.e
        public boolean a(int number) {
            return b4.a(number) != null;
        }
    }

    b4(int value) {
        this.value = value;
    }

    public static b4 a(int value) {
        if (value == 0) {
            return SYNTAX_PROTO2;
        }
        if (value == 1) {
            return SYNTAX_PROTO3;
        }
        if (value != 2) {
            return null;
        }
        return SYNTAX_EDITIONS;
    }

    public static r1.d<b4> b() {
        return internalValueMap;
    }

    public static r1.e c() {
        return b.f86770a;
    }

    @Deprecated
    public static b4 d(int value) {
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