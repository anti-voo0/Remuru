package androidx.camera.core.impl;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.f3;

/* JADX INFO: compiled from: AutoValue_StreamSpec.java */
/* JADX INFO: loaded from: classes.dex */
final class o extends f3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f4593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.core.m0 f4594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f4595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w0 f4596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4597f;

    /* JADX INFO: compiled from: AutoValue_StreamSpec.java */
    static final class b extends f3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Size f4598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.camera.core.m0 f4599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Range<Integer> f4600c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private w0 f4601d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f4602e;

        b() {
        }

        @Override // androidx.camera.core.impl.f3.a
        public f3 a() {
            String strA = this.f4598a == null ? " resolution" : "";
            if (this.f4599b == null) {
                strA = androidx.camera.core.k.a(strA, " dynamicRange");
            }
            if (this.f4600c == null) {
                strA = androidx.camera.core.k.a(strA, " expectedFrameRateRange");
            }
            if (this.f4602e == null) {
                strA = androidx.camera.core.k.a(strA, " zslDisabled");
            }
            if (strA.isEmpty()) {
                return new o(this.f4598a, this.f4599b, this.f4600c, this.f4601d, this.f4602e.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:".concat(strA));
        }

        @Override // androidx.camera.core.impl.f3.a
        public f3.a b(androidx.camera.core.m0 m0Var) {
            if (m0Var == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f4599b = m0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.f3.a
        public f3.a c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f4600c = range;
            return this;
        }

        @Override // androidx.camera.core.impl.f3.a
        public f3.a d(w0 w0Var) {
            this.f4601d = w0Var;
            return this;
        }

        @Override // androidx.camera.core.impl.f3.a
        public f3.a e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f4598a = size;
            return this;
        }

        @Override // androidx.camera.core.impl.f3.a
        public f3.a f(boolean z10) {
            this.f4602e = Boolean.valueOf(z10);
            return this;
        }

        private b(f3 f3Var) {
            this.f4598a = f3Var.e();
            this.f4599b = f3Var.b();
            this.f4600c = f3Var.c();
            this.f4601d = f3Var.d();
            this.f4602e = Boolean.valueOf(f3Var.f());
        }
    }

    @Override // androidx.camera.core.impl.f3
    @androidx.annotation.o0
    public androidx.camera.core.m0 b() {
        return this.f4594c;
    }

    @Override // androidx.camera.core.impl.f3
    @androidx.annotation.o0
    public Range<Integer> c() {
        return this.f4595d;
    }

    @Override // androidx.camera.core.impl.f3
    @androidx.annotation.q0
    public w0 d() {
        return this.f4596e;
    }

    @Override // androidx.camera.core.impl.f3
    @androidx.annotation.o0
    public Size e() {
        return this.f4593b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f3)) {
            return false;
        }
        f3 f3Var = (f3) obj;
        if (!this.f4593b.equals(f3Var.e()) || !this.f4594c.equals(f3Var.b()) || !this.f4595d.equals(f3Var.c())) {
            return false;
        }
        w0 w0Var = this.f4596e;
        if (w0Var == null) {
            if (f3Var.d() != null) {
                return false;
            }
        } else if (!w0Var.equals(f3Var.d())) {
            return false;
        }
        return this.f4597f == f3Var.f();
    }

    @Override // androidx.camera.core.impl.f3
    public boolean f() {
        return this.f4597f;
    }

    @Override // androidx.camera.core.impl.f3
    public f3.a g() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (((((this.f4593b.hashCode() ^ 1000003) * 1000003) ^ this.f4594c.hashCode()) * 1000003) ^ this.f4595d.hashCode()) * 1000003;
        w0 w0Var = this.f4596e;
        return ((iHashCode ^ (w0Var == null ? 0 : w0Var.hashCode())) * 1000003) ^ (this.f4597f ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("StreamSpec{resolution=");
        sb2.append(this.f4593b);
        sb2.append(", dynamicRange=");
        sb2.append(this.f4594c);
        sb2.append(", expectedFrameRateRange=");
        sb2.append(this.f4595d);
        sb2.append(", implementationOptions=");
        sb2.append(this.f4596e);
        sb2.append(", zslDisabled=");
        return androidx.appcompat.app.h.a(sb2, this.f4597f, "}");
    }

    private o(Size size, androidx.camera.core.m0 m0Var, Range<Integer> range, @androidx.annotation.q0 w0 w0Var, boolean z10) {
        this.f4593b = size;
        this.f4594c = m0Var;
        this.f4595d = range;
        this.f4596e = w0Var;
        this.f4597f = z10;
    }
}