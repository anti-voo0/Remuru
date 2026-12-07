package androidx.media3.common;

import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: FlagSet.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f48237a;

    /* JADX INFO: compiled from: FlagSet.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f48238a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f48239b;

        @y5.a
        public b a(int i10) {
            com.google.common.base.j0.g0(!this.f48239b);
            this.f48238a.append(i10, true);
            return this;
        }

        @y5.a
        public b b(i0 i0Var) {
            for (int i10 = 0; i10 < i0Var.e(); i10++) {
                a(i0Var.d(i10));
            }
            return this;
        }

        @y5.a
        public b c(int... iArr) {
            for (int i10 : iArr) {
                a(i10);
            }
            return this;
        }

        @y5.a
        public b d(int i10, boolean z10) {
            if (z10) {
                a(i10);
            }
            return this;
        }

        public i0 e() {
            com.google.common.base.j0.g0(!this.f48239b);
            this.f48239b = true;
            return new i0(this.f48238a);
        }

        @y5.a
        public b f(int i10) {
            com.google.common.base.j0.g0(!this.f48239b);
            this.f48238a.delete(i10);
            return this;
        }

        @y5.a
        public b g(int... iArr) {
            for (int i10 : iArr) {
                f(i10);
            }
            return this;
        }

        @y5.a
        public b h(int i10, boolean z10) {
            if (z10) {
                f(i10);
            }
            return this;
        }
    }

    public boolean a(int i10) {
        return this.f48237a.get(i10);
    }

    public boolean b(i0 i0Var) {
        for (int i10 = 0; i10 < i0Var.f48237a.size(); i10++) {
            if (this.f48237a.get(i0Var.d(i10))) {
                return true;
            }
        }
        return false;
    }

    public boolean c(int... iArr) {
        for (int i10 : iArr) {
            if (this.f48237a.get(i10)) {
                return true;
            }
        }
        return false;
    }

    public int d(int i10) {
        com.google.common.base.j0.C(i10, this.f48237a.size());
        return this.f48237a.keyAt(i10);
    }

    public int e() {
        return this.f48237a.size();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0) {
            return this.f48237a.equals(((i0) obj).f48237a);
        }
        return false;
    }

    public int hashCode() {
        return this.f48237a.hashCode();
    }

    private i0(SparseBooleanArray sparseBooleanArray) {
        this.f48237a = sparseBooleanArray;
    }
}