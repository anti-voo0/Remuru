package androidx.media3.exoplayer.source.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.q0;
import androidx.media3.common.b;
import androidx.media3.common.o4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.z0;
import androidx.media3.datasource.m1;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.media3.exoplayer.source.ads.a;
import androidx.media3.exoplayer.source.c0;
import androidx.media3.exoplayer.source.e0;
import androidx.media3.exoplayer.source.f0;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import com.google.common.base.j0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class AdsMediaSource extends androidx.media3.exoplayer.source.f<s0.b> {
    private static final s0.b B = new s0.b(new Object());

    @q0
    private Handler A;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f0 f52923k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    final z0.f f52924l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s0.a f52925m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.ads.a f52926n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.media3.common.c f52927o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final v f52928p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f52929q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Handler f52930r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final o4.b f52931s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f52932t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f52933u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List<b> f52934v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @q0
    private d f52935w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @q0
    private o4 f52936x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private androidx.media3.common.b f52937y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private b[][] f52938z;

    public static final class AdLoadException extends IOException {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f52939b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f52940c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f52941d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f52942e = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f52943a;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private AdLoadException(int i10, Exception exc) {
            super(exc);
            this.f52943a = i10;
        }

        public static AdLoadException a(Exception exc) {
            return new AdLoadException(0, exc);
        }

        public static AdLoadException b(Exception exc, int i10) {
            return new AdLoadException(1, new IOException(android.support.v4.media.a.a("Failed to load ad group ", i10), exc));
        }

        public static AdLoadException c(Exception exc) {
            return new AdLoadException(2, exc);
        }

        public static AdLoadException d(RuntimeException runtimeException) {
            return new AdLoadException(3, runtimeException);
        }

        public RuntimeException e() {
            j0.g0(this.f52943a == 3);
            Throwable cause = getCause();
            cause.getClass();
            return (RuntimeException) cause;
        }
    }

    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0.b f52944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<r0> f52945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private z0 f52946c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private s0 f52947d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private o4 f52948e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f52949f;

        static boolean d(b bVar) {
            return bVar.f52945b.isEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public r0 k(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10, boolean z10) {
            e0 e0Var = new e0(bVar, bVar2, j10);
            r0 dVar = z10 ? new androidx.media3.exoplayer.source.d(e0Var, false, j10, this.f52949f, false) : e0Var;
            this.f52945b.add(dVar);
            s0 s0Var = this.f52947d;
            if (s0Var != null) {
                e0Var.y(s0Var);
                AdsMediaSource adsMediaSource = AdsMediaSource.this;
                z0 z0Var = this.f52946c;
                z0Var.getClass();
                e0Var.z(adsMediaSource.new c(z0Var));
            }
            o4 o4Var = this.f52948e;
            if (o4Var != null) {
                e0Var.b(new s0.b(o4Var.v(0), bVar.f53725d));
            }
            return dVar;
        }

        private e0 l(int i10) {
            r0 r0Var = this.f52945b.get(i10);
            if (r0Var instanceof androidx.media3.exoplayer.source.d) {
                r0Var = ((androidx.media3.exoplayer.source.d) r0Var).f53131a;
            }
            return (e0) r0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long m() {
            o4 o4Var = this.f52948e;
            if (o4Var == null) {
                return -9223372036854775807L;
            }
            return o4Var.n(0, AdsMediaSource.this.f52931s, false).f48502d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void n(o4 o4Var) {
            j0.d(o4Var.p() == 1);
            if (this.f52948e == null) {
                Object objV = o4Var.v(0);
                for (int i10 = 0; i10 < this.f52945b.size(); i10++) {
                    e0 e0VarL = l(i10);
                    e0VarL.b(new s0.b(objV, e0VarL.f53164a.f53725d));
                }
                t(this.f52949f);
            }
            this.f52948e = o4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o() {
            return this.f52947d != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(s0 s0Var, z0 z0Var) {
            this.f52947d = s0Var;
            this.f52946c = z0Var;
            for (int i10 = 0; i10 < this.f52945b.size(); i10++) {
                e0 e0VarL = l(i10);
                e0VarL.y(s0Var);
                e0VarL.z(AdsMediaSource.this.new c(z0Var));
            }
            AdsMediaSource.this.C0(this.f52944a, s0Var);
        }

        private boolean q() {
            return this.f52945b.isEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void r() {
            if (o()) {
                AdsMediaSource.this.D0(this.f52944a);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(r0 r0Var) {
            this.f52945b.remove(r0Var);
            if (r0Var instanceof androidx.media3.exoplayer.source.d) {
                r0Var = ((androidx.media3.exoplayer.source.d) r0Var).f53131a;
            }
            ((e0) r0Var).w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(long j10) {
            if (AdsMediaSource.this.f52933u && this.f52949f == Long.MIN_VALUE && j10 != Long.MIN_VALUE) {
                this.f52949f = j10;
                for (int i10 = 0; i10 < this.f52945b.size(); i10++) {
                    if (this.f52945b.get(i10) instanceof androidx.media3.exoplayer.source.d) {
                        ((androidx.media3.exoplayer.source.d) this.f52945b.get(i10)).B(0L, j10);
                    }
                }
            }
        }

        private b(s0.b bVar, long j10) {
            this.f52944a = bVar;
            this.f52949f = j10;
            this.f52945b = new ArrayList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements e0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z0 f52951a;

        public c(z0 z0Var) {
            this.f52951a = z0Var;
        }

        @Override // androidx.media3.exoplayer.source.e0.a
        public void a(final s0.b bVar) {
            AdsMediaSource.this.f52930r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.g
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.c cVar = this.f52966a;
                    s0.b bVar2 = bVar;
                    AdsMediaSource.this.f52926n.d(AdsMediaSource.this, bVar2.f53723b, bVar2.f53724c);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.e0.a
        public void b(final s0.b bVar, final IOException iOException) {
            a1.a aVarA0 = AdsMediaSource.this.a0(bVar);
            long jB = c0.b();
            z0.h hVar = this.f52951a.f49337b;
            hVar.getClass();
            aVarA0.s(new c0(jB, new v(hVar.f49438a), SystemClock.elapsedRealtime()), 6, AdLoadException.a(iOException), true);
            AdsMediaSource.this.f52930r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.f
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.c cVar = this.f52963a;
                    s0.b bVar2 = bVar;
                    AdsMediaSource.this.f52926n.g(AdsMediaSource.this, bVar2.f53723b, bVar2.f53724c, iOException);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d implements a.InterfaceC0447a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f52953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f52954b;

        public d(Handler handler) {
            this.f52953a = handler;
        }

        public static /* synthetic */ void e(d dVar, androidx.media3.common.b bVar) {
            if (dVar.f52954b) {
                return;
            }
            AdsMediaSource.this.Z0(bVar);
        }

        @Override // androidx.media3.exoplayer.source.ads.a.InterfaceC0447a
        public void c(final androidx.media3.common.b bVar) {
            if (this.f52954b) {
                return;
            }
            this.f52953a.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.h
                @Override // java.lang.Runnable
                public final void run() {
                    AdsMediaSource.d.e(this.f52968a, bVar);
                }
            });
        }

        @Override // androidx.media3.exoplayer.source.ads.a.InterfaceC0447a
        public void d(AdLoadException adLoadException, v vVar) {
            if (this.f52954b) {
                return;
            }
            AdsMediaSource.this.a0(null).s(new c0(c0.b(), vVar, SystemClock.elapsedRealtime()), 6, adLoadException, true);
        }

        public void f() {
            this.f52954b = true;
            this.f52953a.removeCallbacksAndMessages(null);
        }
    }

    public AdsMediaSource(s0 s0Var, v vVar, Object obj, s0.a aVar, androidx.media3.exoplayer.source.ads.a aVar2, androidx.media3.common.c cVar) {
        this(s0Var, vVar, obj, aVar, aVar2, cVar, true, false);
    }

    public static void F0(final AdsMediaSource adsMediaSource, o4 o4Var) {
        adsMediaSource.f52926n.getClass();
        if (adsMediaSource.f52932t) {
            return;
        }
        Handler handler = adsMediaSource.A;
        handler.getClass();
        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f52958a.Y0();
            }
        });
    }

    private static int R0(androidx.media3.common.b bVar, androidx.media3.common.b bVar2) {
        j0.g0(bVar.c() == bVar2.c());
        int i10 = bVar2.f47792b - bVar.f47792b;
        j0.g0(i10 >= 0);
        int i11 = bVar2.f47795e;
        while (i11 < bVar.f47792b) {
            b.C0428b c0428bH = bVar.h(i11);
            if (c0428bH.p()) {
                j0.g0(i11 == bVar.f47792b - 1);
                return i10;
            }
            b.C0428b c0428bH2 = bVar2.h(i11);
            j0.g0(c0428bH.f47810b <= c0428bH2.f47810b);
            j0.g0(c0428bH.f47809a == c0428bH2.f47809a);
            for (int i12 = 0; i12 < c0428bH.f47810b; i12++) {
                z0 z0Var = c0428bH.f47813e[i12];
                if (z0Var != null) {
                    j0.g0(z0Var.equals(c0428bH2.f47813e[i12]));
                }
            }
            i11++;
        }
        return i10;
    }

    @xc.m({"adPlaybackState"})
    private long[][] S0() {
        b bVar;
        androidx.media3.common.b bVar2 = this.f52937y;
        bVar2.getClass();
        boolean zC = bVar2.c();
        int length = this.f52938z.length + (zC ? 1 : 0);
        long[][] jArr = new long[length][];
        int i10 = 0;
        while (true) {
            b[][] bVarArr = this.f52938z;
            if (i10 >= bVarArr.length) {
                break;
            }
            int iMax = this.f52933u ? Math.max(bVar2.h(i10).f47810b, 0) : bVarArr[i10].length;
            jArr[i10] = new long[iMax];
            int i11 = 0;
            while (i11 < iMax) {
                long j10 = bVar2.h(i10).f47815g.length > i11 ? bVar2.h(i10).f47815g[i11] : -9223372036854775807L;
                if (j10 == -9223372036854775807L || !this.f52933u) {
                    b[] bVarArr2 = this.f52938z[i10];
                    if (bVarArr2.length <= i11 || (bVar = bVarArr2[i11]) == null) {
                        jArr[i10][i11] = -9223372036854775807L;
                    } else {
                        jArr[i10][i11] = bVar.m();
                    }
                } else {
                    jArr[i10][i11] = j10;
                }
                i11++;
            }
            i10++;
        }
        if (zC) {
            jArr[length - 1] = new long[0];
        }
        return jArr;
    }

    @q0
    private static z0.b T0(z0 z0Var) {
        z0.h hVar = z0Var.f49337b;
        if (hVar == null) {
            return null;
        }
        return hVar.f49441d;
    }

    private static b[][] W0(b[][] bVarArr, int i10) {
        int length = bVarArr.length + i10;
        b[][] bVarArr2 = new b[length][];
        System.arraycopy(bVarArr, 0, bVarArr2, 0, bVarArr.length);
        for (int length2 = bVarArr.length; length2 < length; length2++) {
            bVarArr2[length2] = new b[0];
        }
        return bVarArr2;
    }

    private void X0() {
        z0 z0VarA;
        androidx.media3.common.b bVar = this.f52937y;
        if (bVar == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f52938z.length; i10++) {
            int i11 = 0;
            while (true) {
                b[] bVarArr = this.f52938z[i10];
                if (i11 < bVarArr.length) {
                    b bVar2 = bVarArr[i11];
                    b.C0428b c0428bH = bVar.h(i10);
                    if (bVar2 != null && !bVar2.o()) {
                        z0[] z0VarArr = c0428bH.f47813e;
                        if (i11 < z0VarArr.length && (z0VarA = z0VarArr[i11]) != null) {
                            if (this.f52924l != null) {
                                z0.c cVarA = z0VarA.a();
                                cVarA.m(this.f52924l);
                                z0VarA = cVarA.a();
                            }
                            bVar2.p(this.f52925m.h(z0VarA), z0VarA);
                        }
                    }
                    i11++;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y0() {
        o4 o4Var = this.f52936x;
        androidx.media3.common.b bVar = this.f52937y;
        if (bVar == null || o4Var == null) {
            return;
        }
        if (bVar.f47792b == 0) {
            p0(o4Var);
        } else {
            this.f52937y = bVar.t(S0());
            p0(new l(o4Var, this.f52937y));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z0(androidx.media3.common.b bVar) {
        androidx.media3.common.b bVar2 = this.f52937y;
        if (bVar2 == null) {
            b[][] bVarArr = new b[bVar.f47792b - (bVar.c() ? 1 : 0)][];
            this.f52938z = bVarArr;
            Arrays.fill(bVarArr, new b[0]);
        } else {
            int iR0 = R0(bVar2, bVar);
            if (iR0 > 0) {
                this.f52938z = W0(this.f52938z, iR0);
            }
            if (this.f52933u) {
                for (int i10 = 0; i10 < this.f52934v.size(); i10++) {
                    b bVar3 = this.f52934v.get(i10);
                    s0.b bVar4 = bVar3.f52944a;
                    long j10 = bVar.h(bVar4.f53723b).f47815g[bVar4.f53724c];
                    if (j10 != -9223372036854775807L) {
                        bVar3.t(j10);
                    }
                }
            }
        }
        this.f52937y = bVar;
        X0();
        Y0();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    @Override // androidx.media3.exoplayer.source.s0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        b bVar3;
        androidx.media3.common.b bVar4 = this.f52937y;
        bVar4.getClass();
        if (bVar4.f47792b <= 0 || !bVar.c()) {
            e0 e0Var = new e0(bVar, bVar2, j10);
            e0Var.y(this.f52923k);
            e0Var.b(bVar);
            return e0Var;
        }
        int i10 = bVar.f53723b;
        int i11 = bVar.f53724c;
        b[][] bVarArr = this.f52938z;
        b[] bVarArr2 = bVarArr[i10];
        if (bVarArr2.length <= i11) {
            bVarArr[i10] = (b[]) Arrays.copyOf(bVarArr2, i11 + 1);
        }
        b bVar5 = this.f52938z[i10][i11];
        if (bVar5 != null) {
            bVar3 = bVar5;
        } else if (this.f52933u) {
            b.C0428b c0428bH = bVar4.h(bVar.f53723b);
            c0428bH.getClass();
            long[] jArr = c0428bH.f47815g;
            if (jArr.length > i11) {
                long j11 = jArr[i11];
                if (j11 == -9223372036854775807L) {
                    j11 = Long.MIN_VALUE;
                }
                bVar3 = new b(bVar, j11);
                this.f52938z[i10][i11] = bVar3;
                this.f52934v.add(bVar3);
                X0();
            }
        }
        return bVar3.k(bVar, bVar2, j10, this.f52933u);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void M(z0 z0Var) {
        this.f52923k.M(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(z0 z0Var) {
        return Objects.equals(T0(this.f52923k.b()), T0(z0Var)) && this.f52923k.R(z0Var);
    }

    public Object U0() {
        return this.f52929q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public s0.b y0(s0.b bVar, s0.b bVar2) {
        return bVar.c() ? bVar : bVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public void B0(s0.b bVar, s0 s0Var, final o4 o4Var) {
        if (bVar.c()) {
            b bVar2 = this.f52938z[bVar.f53723b][bVar.f53724c];
            bVar2.getClass();
            bVar2.n(o4Var);
            Y0();
            return;
        }
        j0.d(o4Var.p() == 1);
        this.f52936x = o4Var;
        this.f52930r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.d
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource.F0(this.f52959a, o4Var);
            }
        });
        if (this.f52932t) {
            Y0();
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    public z0 b() {
        return this.f52923k.b();
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void o0(@q0 m1 m1Var) {
        super.o0(m1Var);
        Handler handlerK = r1.K(null);
        this.A = handlerK;
        final d dVar = new d(handlerK);
        this.f52935w = dVar;
        this.f52936x = this.f52923k.U0();
        C0(B, this.f52923k);
        this.f52930r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.b
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource adsMediaSource = this.f52956a;
                adsMediaSource.f52926n.a(adsMediaSource, adsMediaSource.f52928p, adsMediaSource.f52929q, adsMediaSource.f52927o, dVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void q0() {
        super.q0();
        final d dVar = this.f52935w;
        dVar.getClass();
        this.f52935w = null;
        this.A = null;
        dVar.f();
        this.f52936x = null;
        this.f52937y = null;
        this.f52938z = new b[0][];
        this.f52930r.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.e
            @Override // java.lang.Runnable
            public final void run() {
                AdsMediaSource adsMediaSource = this.f52961a;
                adsMediaSource.f52926n.b(adsMediaSource, dVar);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        e0 e0Var = (e0) (r0Var instanceof androidx.media3.exoplayer.source.d ? ((androidx.media3.exoplayer.source.d) r0Var).f53131a : r0Var);
        s0.b bVar = e0Var.f53164a;
        if (!bVar.c()) {
            e0Var.w();
            return;
        }
        b bVar2 = this.f52938z[bVar.f53723b][bVar.f53724c];
        bVar2.getClass();
        bVar2.s(r0Var);
        if (b.d(bVar2)) {
            bVar2.r();
            this.f52938z[bVar.f53723b][bVar.f53724c] = null;
            this.f52934v.remove(bVar2);
        }
    }

    public AdsMediaSource(s0 s0Var, v vVar, Object obj, s0.a aVar, androidx.media3.exoplayer.source.ads.a aVar2, androidx.media3.common.c cVar, boolean z10, boolean z11) {
        this.f52923k = new f0(s0Var, z10);
        z0.h hVar = s0Var.b().f49337b;
        hVar.getClass();
        this.f52924l = hVar.f49440c;
        this.f52925m = aVar;
        this.f52926n = aVar2;
        this.f52927o = cVar;
        this.f52928p = vVar;
        this.f52929q = obj;
        this.f52932t = z10;
        this.f52933u = z11;
        this.f52930r = new Handler(Looper.getMainLooper());
        this.f52931s = new o4.b();
        this.f52938z = new b[0][];
        this.f52934v = new ArrayList();
        aVar2.c(aVar.e());
    }
}