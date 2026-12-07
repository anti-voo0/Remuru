package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;

/* JADX INFO: compiled from: Syntax.java */
/* JADX INFO: loaded from: classes2.dex */
public enum a4 implements p1.c {
    SYNTAX_PROTO2(0),
    SYNTAX_PROTO3(1),
    UNRECOGNIZED(-1);

    public static final int SYNTAX_PROTO2_VALUE = 0;
    public static final int SYNTAX_PROTO3_VALUE = 1;
    private static final p1.d<a4> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: Syntax.java */
    static class a implements p1.d<a4> {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.p1.d
        public p1.c a(int i10) {
            return a4.a(i10);
        }

        public a4 b(int i10) {
            return a4.a(i10);
        }
    }

    /* JADX INFO: compiled from: Syntax.java */
    private static final class b implements p1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p1.e f44805a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.p1.e
        public boolean a(int i10) {
            return a4.a(i10) != null;
        }
    }

    a4(int i10) {
        this.value = i10;
    }

    public static a4 a(int i10) {
        if (i10 == 0) {
            return SYNTAX_PROTO2;
        }
        if (i10 != 1) {
            return null;
        }
        return SYNTAX_PROTO3;
    }

    public static p1.d<a4> b() {
        return internalValueMap;
    }

    public static p1.e c() {
        return b.f44805a;
    }

    @Deprecated
    public static a4 d(int i10) {
        return a(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.p1.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}