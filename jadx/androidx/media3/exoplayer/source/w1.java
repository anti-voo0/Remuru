package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.m0;
import androidx.media3.common.o4;
import androidx.media3.common.z0;
import androidx.media3.datasource.o;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.k6;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SingleSampleMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public final class w1 extends androidx.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.media3.datasource.v f53820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o.a f53821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.common.m0 f53822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f53823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f53824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f53825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o4 f53826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.media3.common.z0 f53827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private final com.google.common.base.s0<androidx.media3.exoplayer.util.c> f53828p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.datasource.m1 f53829q;

    /* JADX INFO: compiled from: SingleSampleMediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o.a f53830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.m f53831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f53832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f53833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        private String f53834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        private com.google.common.base.s0<androidx.media3.exoplayer.util.c> f53835f;

        public b(o.a aVar) {
            aVar.getClass();
            this.f53830a = aVar;
            this.f53831b = new androidx.media3.exoplayer.upstream.l(-1);
            this.f53832c = true;
        }

        public w1 b(z0.k kVar, long j10) {
            return new w1(this.f53834e, kVar, this.f53830a, j10, this.f53831b, this.f53832c, this.f53833d, this.f53835f);
        }

        @y5.a
        public <T extends Executor> b c(final com.google.common.base.s0<T> s0Var, final androidx.media3.common.util.r<T> rVar) {
            this.f53835f = new com.google.common.base.s0() { // from class: androidx.media3.exoplayer.source.x1
                @Override // com.google.common.base.s0
                public final Object get() {
                    return androidx.media3.exoplayer.util.c.Q3((Executor) s0Var.get(), rVar);
                }
            };
            return this;
        }

        @y5.a
        public b d(@androidx.annotation.q0 androidx.media3.exoplayer.upstream.m mVar) {
            if (mVar == null) {
                mVar = new androidx.media3.exoplayer.upstream.l(-1);
            }
            this.f53831b = mVar;
            return this;
        }

        @y5.a
        public b e(@androidx.annotation.q0 Object obj) {
            this.f53833d = obj;
            return this;
        }

        @Deprecated
        @y5.a
        public b f(@androidx.annotation.q0 String str) {
            this.f53834e = str;
            return this;
        }

        @y5.a
        public b g(boolean z10) {
            this.f53832c = z10;
            return this;
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        androidx.media3.datasource.v vVar = this.f53820h;
        o.a aVar = this.f53821i;
        androidx.media3.datasource.m1 m1Var = this.f53829q;
        androidx.media3.common.m0 m0Var = this.f53822j;
        long j11 = this.f53823k;
        androidx.media3.exoplayer.upstream.m mVar = this.f53824l;
        a1.a aVarA0 = a0(bVar);
        boolean z10 = this.f53825m;
        com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var = this.f53828p;
        return new v1(vVar, aVar, m1Var, m0Var, j11, mVar, aVarA0, z10, s0Var != null ? s0Var.get() : null);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public androidx.media3.common.z0 b() {
        return this.f53827o;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        this.f53829q = m1Var;
        p0(this.f53826n);
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void q0() {
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        ((v1) r0Var).y();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void v() {
    }

    private w1(@androidx.annotation.q0 String str, z0.k kVar, o.a aVar, long j10, androidx.media3.exoplayer.upstream.m mVar, boolean z10, @androidx.annotation.q0 Object obj, @androidx.annotation.q0 com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
        this.f53821i = aVar;
        this.f53823k = j10;
        this.f53824l = mVar;
        this.f53825m = z10;
        z0.c cVar = new z0.c();
        cVar.M(Uri.EMPTY);
        cVar.E(kVar.f49465a.toString());
        cVar.J(k6.J(kVar));
        cVar.L(obj);
        androidx.media3.common.z0 z0VarA = cVar.a();
        this.f53827o = z0VarA;
        m0.b bVar = new m0.b();
        bVar.A0((String) com.google.common.base.b0.a(kVar.f49466b, "text/x-unknown"));
        bVar.o0(kVar.f49467c);
        bVar.C0(kVar.f49468d);
        bVar.y0(kVar.f49469e);
        bVar.m0(kVar.f49470f);
        String str2 = kVar.f49471g;
        bVar.k0(str2 != null ? str2 : str);
        this.f53822j = bVar.Q();
        v.b bVar2 = new v.b();
        bVar2.j(kVar.f49465a);
        bVar2.c(1);
        this.f53820h = bVar2.a();
        this.f53826n = new u1(j10, true, false, false, (Object) null, z0VarA);
        this.f53828p = s0Var;
    }
}