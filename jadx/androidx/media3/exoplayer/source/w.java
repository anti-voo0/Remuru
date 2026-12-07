package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.v;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
final class w implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f53801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f53802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f2 f53803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f53804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f53805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference<Throwable> f53806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayList<b> f53807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.common.util.concurrent.t1<?> f53808h;

    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    class a implements com.google.common.util.concurrent.e1<Object> {
        a() {
        }

        @Override // com.google.common.util.concurrent.e1
        public void onFailure(Throwable th) {
            w.this.f53806f.set(th);
        }

        @Override // com.google.common.util.concurrent.e1
        public void onSuccess(@androidx.annotation.q0 Object obj) {
            w.this.f53805e.set(true);
        }
    }

    /* JADX INFO: compiled from: ExternallyLoadedMediaPeriod.java */
    private final class b implements q1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f53810c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f53811d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f53812e = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f53813a = 0;

        public b() {
        }

        public void a() {
            if (this.f53813a == 2) {
                this.f53813a = 1;
            }
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() throws IOException {
            Throwable th = (Throwable) w.this.f53806f.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return w.this.f53805e.get();
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            int i11 = this.f53813a;
            if (i11 == 2) {
                decoderInputBuffer.e(4);
                return -4;
            }
            if ((i10 & 2) != 0 || i11 == 0) {
                s3Var.f52820b = w.this.f53803c.c(0).c(0);
                this.f53813a = 1;
                return -5;
            }
            if (!w.this.f53805e.get()) {
                return -3;
            }
            int length = w.this.f53804d.length;
            decoderInputBuffer.e(1);
            decoderInputBuffer.f50214f = 0L;
            if ((i10 & 4) == 0) {
                decoderInputBuffer.q(length);
                decoderInputBuffer.f50212d.put(w.this.f53804d, 0, length);
            }
            if ((i10 & 1) == 0) {
                this.f53813a = 2;
            }
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) {
            return 0;
        }
    }

    public w(Uri uri, String str, v vVar) {
        this.f53801a = uri;
        m0.b bVar = new m0.b();
        bVar.A0(str);
        androidx.media3.common.m0 m0VarQ = bVar.Q();
        this.f53802b = vVar;
        this.f53803c = new f2(new q4("", m0VarQ));
        this.f53804d = uri.toString().getBytes(StandardCharsets.UTF_8);
        this.f53805e = new AtomicBoolean();
        this.f53806f = new AtomicReference<>();
        this.f53807g = new ArrayList<>();
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return !this.f53805e.get();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        return this.f53805e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        return !this.f53805e.get();
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        return this.f53805e.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        for (int i10 = 0; i10 < this.f53807g.size(); i10++) {
            this.f53807g.get(i10).a();
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        return -9223372036854775807L;
    }

    public void o() {
        com.google.common.util.concurrent.t1<?> t1Var = this.f53808h;
        if (t1Var != null) {
            t1Var.cancel(false);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        return this.f53803c;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < vVarArr.length; i10++) {
            q1 q1Var = q1VarArr[i10];
            if (q1Var != null && (vVarArr[i10] == null || !zArr[i10])) {
                this.f53807g.remove(q1Var);
                q1VarArr[i10] = null;
            }
            if (q1VarArr[i10] == null && vVarArr[i10] != null) {
                b bVar = new b();
                this.f53807g.add(bVar);
                q1VarArr[i10] = bVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() {
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        aVar.h(this);
        com.google.common.util.concurrent.t1<?> t1VarA = this.f53802b.a(new v.a(this.f53801a));
        this.f53808h = t1VarA;
        com.google.common.util.concurrent.h1.c(t1VarA, new a(), com.google.common.util.concurrent.a2.c());
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
    }
}