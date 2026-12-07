package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;

/* JADX INFO: compiled from: NullValue.java */
/* JADX INFO: loaded from: classes2.dex */
public enum z2 implements p1.c {
    NULL_VALUE(0),
    UNRECOGNIZED(-1);

    public static final int NULL_VALUE_VALUE = 0;
    private static final p1.d<z2> internalValueMap = new a();
    private final int value;

    /* JADX INFO: compiled from: NullValue.java */
    static class a implements p1.d<z2> {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.p1.d
        public p1.c a(int i10) {
            return z2.a(i10);
        }

        public z2 b(int i10) {
            return z2.a(i10);
        }
    }

    /* JADX INFO: compiled from: NullValue.java */
    private static final class b implements p1.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p1.e f45294a = new b();

        private b() {
        }

        @Override // androidx.datastore.preferences.protobuf.p1.e
        public boolean a(int i10) {
            return z2.a(i10) != null;
        }
    }

    z2(int i10) {
        this.value = i10;
    }

    public static z2 a(int i10) {
        if (i10 != 0) {
            return null;
        }
        return NULL_VALUE;
    }

    public static p1.d<z2> b() {
        return internalValueMap;
    }

    public static p1.e c() {
        return b.f45294a;
    }

    @Deprecated
    public static z2 d(int i10) {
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