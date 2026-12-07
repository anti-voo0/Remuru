package androidx.camera.core.streamsharing;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.m2;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.z2;
import java.util.UUID;

/* JADX INFO: compiled from: StreamSharingBuilder.java */
/* JADX INFO: loaded from: classes.dex */
class g implements s3.a<f, h, g> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5589b = "Operation not supported by StreamSharingBuilder.";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2 f5590a;

    g() {
        this(h2.s0());
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    public /* bridge */ /* synthetic */ g a(boolean z10) {
        x(z10);
        throw null;
    }

    @o0
    public f b() {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    @Override // androidx.camera.core.w0
    @o0
    public /* bridge */ /* synthetic */ Object build() {
        b();
        throw null;
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public h u() {
        return new h(m2.r0(this.f5590a));
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    public /* bridge */ /* synthetic */ g d(boolean z10) {
        q(z10);
        throw null;
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    public /* bridge */ /* synthetic */ g e(@o0 z2 z2Var) {
        p(z2Var);
        throw null;
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    public /* bridge */ /* synthetic */ g h(@o0 u0 u0Var) {
        o(u0Var);
        throw null;
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    public /* bridge */ /* synthetic */ g i(int i10) {
        s(i10);
        throw null;
    }

    @Override // androidx.camera.core.w0
    @o0
    public g2 j() {
        return this.f5590a;
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    public /* bridge */ /* synthetic */ g k(@o0 u0.b bVar) {
        l(bVar);
        throw null;
    }

    @o0
    public g l(@o0 u0.b bVar) {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    @Override // androidx.camera.core.impl.s3.a
    @c1({c1.a.LIBRARY_GROUP})
    @o0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public g g(@o0 t3.b bVar) {
        ((h2) j()).U(s3.F, bVar);
        return this;
    }

    @o0
    public g o(@o0 u0 u0Var) {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    @o0
    public g p(@o0 z2 z2Var) {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    @o0
    public g q(boolean z10) {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    @o0
    public g r(@o0 z2.e eVar) {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    @o0
    public g s(int i10) {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    @Override // androidx.camera.core.internal.m.a
    @o0
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public g f(@o0 Class<f> cls) {
        Object objC;
        ((h2) j()).U(androidx.camera.core.internal.m.K, cls);
        w0 w0VarJ = j();
        w0.a aVar = androidx.camera.core.internal.m.J;
        m2 m2Var = (m2) w0VarJ;
        m2Var.getClass();
        try {
            objC = m2Var.c(aVar);
        } catch (IllegalArgumentException unused) {
            objC = null;
        }
        if (objC == null) {
            m(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    @Override // androidx.camera.core.impl.s3.a
    @o0
    public /* bridge */ /* synthetic */ g v(@o0 z2.e eVar) {
        r(eVar);
        throw null;
    }

    @Override // androidx.camera.core.internal.m.a
    @o0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public g m(@o0 String str) {
        ((h2) j()).U(androidx.camera.core.internal.m.J, str);
        return this;
    }

    @o0
    public g x(boolean z10) {
        throw new UnsupportedOperationException("Operation not supported by StreamSharingBuilder.");
    }

    g(@o0 h2 h2Var) {
        Object objC;
        this.f5590a = h2Var;
        w0.a aVar = androidx.camera.core.internal.m.K;
        h2Var.getClass();
        try {
            objC = h2Var.c(aVar);
        } catch (IllegalArgumentException unused) {
            objC = null;
        }
        Class cls = (Class) objC;
        if (cls == null || cls.equals(f.class)) {
            g(t3.b.STREAM_SHARING);
            f(f.class);
        } else {
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }
}