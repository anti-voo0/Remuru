package androidx.media3.exoplayer.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.s0;
import com.google.common.base.j0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import md.e;

/* JADX INFO: compiled from: MetadataRenderer.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c extends androidx.media3.exoplayer.b implements Handler.Callback {
    private static final String D = "MetadataRenderer";
    private static final int E = 1;
    private long A;

    @q0
    private g1 B;
    private long C;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final a f52355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final b f52356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private final Handler f52357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final androidx.media3.extractor.metadata.b f52358v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f52359w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @q0
    private androidx.media3.extractor.metadata.a f52360x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f52361y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f52362z;

    public c(b bVar, @q0 Looper looper) {
        this(bVar, looper, a.f52354a, false);
    }

    private void u0(g1 g1Var, List<g1.a> list) {
        for (int i10 = 0; i10 < g1Var.j(); i10++) {
            m0 m0VarB = g1Var.e(i10).b();
            if (m0VarB == null || !this.f52355s.a(m0VarB)) {
                list.add(g1Var.e(i10));
            } else {
                androidx.media3.extractor.metadata.a aVarB = this.f52355s.b(m0VarB);
                byte[] bArrA = g1Var.e(i10).a();
                bArrA.getClass();
                this.f52358v.f();
                this.f52358v.q(bArrA.length);
                ByteBuffer byteBuffer = this.f52358v.f50212d;
                r1.o(byteBuffer);
                byteBuffer.put(bArrA);
                this.f52358v.r();
                g1 g1VarA = aVarB.a(this.f52358v);
                if (g1VarA != null) {
                    u0(g1VarA, list);
                }
            }
        }
    }

    @e
    private long v0(long j10) {
        j0.g0(j10 != -9223372036854775807L);
        j0.g0(this.C != -9223372036854775807L);
        return j10 - this.C;
    }

    private void w0(g1 g1Var) {
        Handler handler = this.f52357u;
        if (handler != null) {
            handler.obtainMessage(1, g1Var).sendToTarget();
        } else {
            x0(g1Var);
        }
    }

    private void x0(g1 g1Var) {
        this.f52356t.z(g1Var);
    }

    private boolean y0(long j10) {
        boolean z10;
        g1 g1Var = this.B;
        if (g1Var == null || (!this.f52359w && g1Var.f47988b > v0(j10))) {
            z10 = false;
        } else {
            w0(this.B);
            this.B = null;
            z10 = true;
        }
        if (this.f52361y && this.B == null) {
            this.f52362z = true;
        }
        return z10;
    }

    private void z0() {
        if (this.f52361y || this.B != null) {
            return;
        }
        this.f52358v.f();
        s3 s3VarX = X();
        int iR0 = r0(s3VarX, this.f52358v, 0);
        if (iR0 != -4) {
            if (iR0 == -5) {
                m0 m0Var = s3VarX.f52820b;
                m0Var.getClass();
                this.A = m0Var.f48333u;
                return;
            }
            return;
        }
        if (this.f52358v.j()) {
            this.f52361y = true;
            return;
        }
        if (this.f52358v.f50214f >= Z()) {
            androidx.media3.extractor.metadata.b bVar = this.f52358v;
            bVar.f55573m = this.A;
            bVar.r();
            androidx.media3.extractor.metadata.a aVar = this.f52360x;
            r1.o(aVar);
            g1 g1VarA = aVar.a(this.f52358v);
            if (g1VarA != null) {
                ArrayList arrayList = new ArrayList(g1VarA.j());
                u0(g1VarA, arrayList);
                if (arrayList.isEmpty()) {
                    return;
                }
                this.B = new g1(v0(this.f52358v.f50214f), arrayList);
            }
        }
    }

    @Override // androidx.media3.exoplayer.i5
    public int a(m0 m0Var) {
        if (this.f52355s.a(m0Var)) {
            return i5.l(m0Var.Q == 0 ? 4 : 2, 0, 0, 0);
        }
        return i5.l(0, 0, 0, 0);
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean b() {
        return this.f52362z;
    }

    @Override // androidx.media3.exoplayer.h5
    public void f(long j10, long j11) {
        boolean zY0 = true;
        while (zY0) {
            z0();
            zY0 = y0(j10);
        }
    }

    @Override // androidx.media3.exoplayer.b
    protected void g0() {
        this.B = null;
        this.f52360x = null;
        this.C = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.h5, androidx.media3.exoplayer.i5
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        x0((g1) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.h5
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.b
    protected void j0(long j10, boolean z10, boolean z11) {
        this.B = null;
        this.f52361y = false;
        this.f52362z = false;
    }

    @Override // androidx.media3.exoplayer.b
    protected void p0(m0[] m0VarArr, long j10, long j11, s0.b bVar) {
        this.f52360x = this.f52355s.b(m0VarArr[0]);
        g1 g1Var = this.B;
        if (g1Var != null) {
            this.B = g1Var.c((g1Var.f47988b + this.C) - j11);
        }
        this.C = j11;
    }

    public c(b bVar, @q0 Looper looper, a aVar) {
        this(bVar, looper, aVar, false);
    }

    public c(b bVar, @q0 Looper looper, a aVar, boolean z10) {
        super(5);
        bVar.getClass();
        this.f52356t = bVar;
        this.f52357u = looper == null ? null : new Handler(looper, this);
        aVar.getClass();
        this.f52355s = aVar;
        this.f52359w = z10;
        this.f52358v = new androidx.media3.extractor.metadata.b();
        this.C = -9223372036854775807L;
    }
}