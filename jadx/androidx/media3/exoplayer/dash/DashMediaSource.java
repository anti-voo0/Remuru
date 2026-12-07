package androidx.media3.exoplayer.dash;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.b0;
import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.e1;
import androidx.media3.common.o4;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.z0;
import androidx.media3.datasource.m1;
import androidx.media3.datasource.o;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.dash.c;
import androidx.media3.exoplayer.dash.k;
import androidx.media3.exoplayer.dash.m;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.drm.r;
import androidx.media3.exoplayer.drm.t;
import androidx.media3.exoplayer.offline.x;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.b1;
import androidx.media3.exoplayer.source.g0;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.f;
import androidx.media3.exoplayer.upstream.h;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.upstream.o;
import androidx.media3.exoplayer.upstream.p;
import androidx.media3.exoplayer.util.d;
import androidx.media3.extractor.text.q;
import com.google.common.base.j0;
import com.google.common.base.s0;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class DashMediaSource extends androidx.media3.exoplayer.source.a {

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final long f51327p2 = 30000;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final long f51329x2 = 5000000;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final long f51330y2 = 5000000;

    @q0
    private final s0<androidx.media3.exoplayer.util.c> A;
    private androidx.media3.datasource.o B;
    private Loader C;

    @q0
    private m1 D;
    private IOException E;
    private Handler F;
    private Uri G;
    private Uri H;
    private androidx.media3.exoplayer.dash.manifest.c I;
    private boolean L;
    private long M;
    private long Q;

    @b0("this")
    private z0.g Q1;
    private long X;
    private int Y;
    private long Z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f51332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o.a f51333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c.a f51334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.media3.exoplayer.source.h f51335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private final androidx.media3.exoplayer.upstream.f f51336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final r f51337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f51338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.b f51339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f51340p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f51341p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @b0("this")
    private z0 f51342p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f51343q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final a1.a f51344r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p.a<? extends androidx.media3.exoplayer.dash.manifest.c> f51345s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f51346t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f51347u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SparseArray<androidx.media3.exoplayer.dash.e> f51348v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f51349w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Runnable f51350x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final m.b f51351y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.o f51352z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final String f51331z2 = "DashMediaSource";

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final String f51328w2 = "DashMediaSource";

    class a implements d.b {
        a() {
        }

        @Override // androidx.media3.exoplayer.util.d.b
        public void a(IOException iOException) {
            DashMediaSource.this.R0(iOException);
        }

        @Override // androidx.media3.exoplayer.util.d.b
        public void b() {
            DashMediaSource.this.S0(androidx.media3.exoplayer.util.d.i());
        }
    }

    private static final class b extends o4 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f51364e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f51365f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f51366g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f51367h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f51368i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f51369j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f51370k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final androidx.media3.exoplayer.dash.manifest.c f51371l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final z0 f51372m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @q0
        private final z0.g f51373n;

        public b(long j10, long j11, long j12, int i10, long j13, long j14, long j15, androidx.media3.exoplayer.dash.manifest.c cVar, z0 z0Var, @q0 z0.g gVar) {
            j0.g0(cVar.f51495d == (gVar != null));
            this.f51364e = j10;
            this.f51365f = j11;
            this.f51366g = j12;
            this.f51367h = i10;
            this.f51368i = j13;
            this.f51369j = j14;
            this.f51370k = j15;
            this.f51371l = cVar;
            this.f51372m = z0Var;
            this.f51373n = gVar;
        }

        private long D(long j10) {
            androidx.media3.exoplayer.dash.h hVarL;
            long j11 = this.f51370k;
            if (!E(this.f51371l)) {
                return j11;
            }
            if (j10 > 0) {
                j11 += j10;
                if (j11 > this.f51369j) {
                    return -9223372036854775807L;
                }
            }
            long j12 = this.f51368i + j11;
            long jG = this.f51371l.g(0);
            int i10 = 0;
            while (i10 < this.f51371l.e() - 1 && j12 >= jG) {
                j12 -= jG;
                i10++;
                jG = this.f51371l.g(i10);
            }
            androidx.media3.exoplayer.dash.manifest.g gVarD = this.f51371l.d(i10);
            int iA = gVarD.a(2);
            return (iA == -1 || (hVarL = gVarD.f51531c.get(iA).f51481c.get(0).l()) == null || hVarL.f(jG) == 0) ? j11 : (hVarL.a(hVarL.e(j12, jG)) + j11) - j12;
        }

        private static boolean E(androidx.media3.exoplayer.dash.manifest.c cVar) {
            return cVar.f51495d && cVar.f51496e != -9223372036854775807L && cVar.f51493b == -9223372036854775807L;
        }

        @Override // androidx.media3.common.o4
        public int i(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f51367h) >= 0 && iIntValue < this.f51371l.e()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            j0.C(i10, this.f51371l.e());
            bVar.w(z10 ? this.f51371l.d(i10).f51529a : null, z10 ? Integer.valueOf(this.f51367h + i10) : null, 0, this.f51371l.g(i10), r1.N1(this.f51371l.d(i10).f51530b - this.f51371l.d(0).f51530b) - this.f51368i);
            return bVar;
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return this.f51371l.e();
        }

        @Override // androidx.media3.common.o4
        public Object v(int i10) {
            j0.C(i10, this.f51371l.e());
            return Integer.valueOf(this.f51367h + i10);
        }

        @Override // androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            j0.C(i10, 1);
            long jD = D(j10);
            Object obj = o4.d.f48510q;
            z0 z0Var = this.f51372m;
            androidx.media3.exoplayer.dash.manifest.c cVar = this.f51371l;
            dVar.k(obj, z0Var, cVar, this.f51364e, this.f51365f, this.f51366g, true, E(cVar), this.f51373n, jD, this.f51369j, 0, this.f51371l.e() - 1, this.f51368i);
            return dVar;
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return 1;
        }
    }

    private final class c implements m.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.dash.m.b
        public void a(long j10) {
            DashMediaSource.this.J0(j10);
        }

        @Override // androidx.media3.exoplayer.dash.m.b
        public void b() {
            DashMediaSource.this.K0();
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements p.a<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f51375a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // androidx.media3.exoplayer.upstream.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).readLine();
            try {
                Matcher matcher = f51375a.matcher(line);
                if (!matcher.matches()) {
                    throw ParserException.c("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j10 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j11 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= (((j11 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000) * j10;
                }
                return Long.valueOf(time);
            } catch (ParseException e10) {
                throw ParserException.c(null, e10);
            }
        }
    }

    private final class e implements Loader.b<p<androidx.media3.exoplayer.dash.manifest.c>> {
        private e() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void q(p<androidx.media3.exoplayer.dash.manifest.c> pVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.L0(pVar, j10, j11);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void w(p<androidx.media3.exoplayer.dash.manifest.c> pVar, long j10, long j11) {
            DashMediaSource.this.M0(pVar, j10, j11);
        }

        public Loader.c c(p<androidx.media3.exoplayer.dash.manifest.c> pVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.N0(pVar, j10, j11, iOException, i10);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void n(p<androidx.media3.exoplayer.dash.manifest.c> pVar, long j10, long j11, int i10) {
            DashMediaSource.this.O0(pVar, j10, j11, i10);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public Loader.c h(Loader.e eVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.N0((p) eVar, j10, j11, iOException, i10);
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    final class f implements androidx.media3.exoplayer.upstream.o {
        f() {
        }

        private void c() throws IOException {
            if (DashMediaSource.this.E != null) {
                throw DashMediaSource.this.E;
            }
        }

        @Override // androidx.media3.exoplayer.upstream.o
        public void a(int i10) throws IOException {
            DashMediaSource.this.C.a(i10);
            c();
        }

        @Override // androidx.media3.exoplayer.upstream.o
        public void b() throws IOException {
            DashMediaSource.this.C.b();
            c();
        }
    }

    private final class g implements Loader.b<p<Long>> {
        private g() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void q(p<Long> pVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.L0(pVar, j10, j11);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void w(p<Long> pVar, long j10, long j11) {
            DashMediaSource.this.P0(pVar, j10, j11);
        }

        public Loader.c c(p<Long> pVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.Q0(pVar, j10, j11, iOException);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public Loader.c h(Loader.e eVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.Q0((p) eVar, j10, j11, iOException);
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    private static final class h implements p.a<Long> {
        private h() {
        }

        @Override // androidx.media3.exoplayer.upstream.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            return Long.valueOf(r1.W1(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }

        h(a aVar) {
        }
    }

    static {
        e1.a("media3.exoplayer.dash");
    }

    /* synthetic */ DashMediaSource(z0 z0Var, androidx.media3.exoplayer.dash.manifest.c cVar, o.a aVar, p.a aVar2, c.a aVar3, androidx.media3.exoplayer.source.h hVar, androidx.media3.exoplayer.upstream.f fVar, r rVar, androidx.media3.exoplayer.upstream.m mVar, long j10, long j11, s0 s0Var, a aVar4) {
        this(z0Var, cVar, aVar, aVar2, aVar3, hVar, fVar, rVar, mVar, j10, j11, s0Var);
    }

    private static long B0(androidx.media3.exoplayer.dash.manifest.g gVar, long j10, long j11) {
        long jN1 = r1.N1(gVar.f51530b);
        boolean zG0 = G0(gVar);
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < gVar.f51531c.size(); i10++) {
            androidx.media3.exoplayer.dash.manifest.a aVar = gVar.f51531c.get(i10);
            List<androidx.media3.exoplayer.dash.manifest.j> list = aVar.f51481c;
            int i11 = aVar.f51480b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zG0 || !z10) && !list.isEmpty()) {
                androidx.media3.exoplayer.dash.h hVarL = list.get(0).l();
                if (hVarL == null) {
                    return jN1 + j10;
                }
                long j12 = hVarL.j(j10, j11);
                if (j12 == 0) {
                    return jN1;
                }
                long jC = (hVarL.c(j10, j11) + j12) - 1;
                jMin = Math.min(jMin, hVarL.b(jC, j10) + hVarL.a(jC) + jN1);
            }
        }
        return jMin;
    }

    private static long C0(androidx.media3.exoplayer.dash.manifest.g gVar, long j10, long j11) {
        long jN1 = r1.N1(gVar.f51530b);
        boolean zG0 = G0(gVar);
        long jMax = jN1;
        for (int i10 = 0; i10 < gVar.f51531c.size(); i10++) {
            androidx.media3.exoplayer.dash.manifest.a aVar = gVar.f51531c.get(i10);
            List<androidx.media3.exoplayer.dash.manifest.j> list = aVar.f51481c;
            int i11 = aVar.f51480b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zG0 || !z10) && !list.isEmpty()) {
                androidx.media3.exoplayer.dash.h hVarL = list.get(0).l();
                if (hVarL == null || hVarL.j(j10, j11) == 0) {
                    return jN1;
                }
                jMax = Math.max(jMax, hVarL.a(hVarL.c(j10, j11)) + jN1);
            }
        }
        return jMax;
    }

    private static long D0(androidx.media3.exoplayer.dash.manifest.c cVar, long j10) {
        androidx.media3.exoplayer.dash.h hVarL;
        int iE = cVar.e() - 1;
        androidx.media3.exoplayer.dash.manifest.g gVarD = cVar.d(iE);
        long jN1 = r1.N1(gVarD.f51530b);
        long jG = cVar.g(iE);
        long jN12 = r1.N1(j10);
        long jN13 = r1.N1(cVar.f51492a);
        long jN14 = r1.N1(cVar.f51496e);
        if (jN14 == -9223372036854775807L || jN14 >= 5000000) {
            jN14 = 5000000;
        }
        for (int i10 = 0; i10 < gVarD.f51531c.size(); i10++) {
            List<androidx.media3.exoplayer.dash.manifest.j> list = gVarD.f51531c.get(i10).f51481c;
            if (!list.isEmpty() && (hVarL = list.get(0).l()) != null) {
                long jD = (hVarL.d(jG, jN12) + (jN13 + jN1)) - jN12;
                if (jD > 0 && (jD < jN14 - 100000 || (jD > jN14 && jD < 100000 + jN14))) {
                    jN14 = jD;
                }
            }
        }
        return com.google.common.math.h.g(jN14, 1000L, RoundingMode.CEILING);
    }

    private synchronized z0.g E0() {
        return this.Q1;
    }

    private long F0() {
        return Math.min((this.Y - 1) * 1000, 5000);
    }

    private static boolean G0(androidx.media3.exoplayer.dash.manifest.g gVar) {
        for (int i10 = 0; i10 < gVar.f51531c.size(); i10++) {
            int i11 = gVar.f51531c.get(i10).f51480b;
            if (i11 == 1 || i11 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean H0(androidx.media3.exoplayer.dash.manifest.g gVar) {
        for (int i10 = 0; i10 < gVar.f51531c.size(); i10++) {
            androidx.media3.exoplayer.dash.h hVarL = gVar.f51531c.get(i10).f51481c.get(0).l();
            if (hVarL == null || hVarL.i()) {
                return true;
            }
        }
        return false;
    }

    private void I0() {
        androidx.media3.exoplayer.util.d.m(this.C, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R0(IOException iOException) {
        c0.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.X = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        T0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S0(long j10) {
        this.X = j10;
        T0(true);
    }

    private void T0(boolean z10) {
        long j10;
        long j11;
        long j12;
        for (int i10 = 0; i10 < this.f51348v.size(); i10++) {
            int iKeyAt = this.f51348v.keyAt(i10);
            if (iKeyAt >= this.f51341p0) {
                this.f51348v.valueAt(i10).U(this.I, iKeyAt - this.f51341p0);
            }
        }
        androidx.media3.exoplayer.dash.manifest.g gVarD = this.I.d(0);
        int iE = this.I.e() - 1;
        androidx.media3.exoplayer.dash.manifest.g gVarD2 = this.I.d(iE);
        long jG = this.I.g(iE);
        long jN1 = r1.N1(r1.G0(this.X));
        long jC0 = C0(gVarD, this.I.g(0), jN1);
        long jB0 = B0(gVarD2, jG, jN1);
        boolean z11 = this.I.f51495d && !H0(gVarD2);
        if (z11) {
            long j13 = this.I.f51497f;
            if (j13 != -9223372036854775807L) {
                jC0 = Math.max(jC0, jB0 - r1.N1(j13));
            }
        }
        long j14 = jB0 - jC0;
        androidx.media3.exoplayer.dash.manifest.c cVar = this.I;
        if (cVar.f51495d) {
            j0.g0(cVar.f51492a != -9223372036854775807L);
            long jN12 = (jN1 - r1.N1(this.I.f51492a)) - jC0;
            d1(jN12, j14);
            long jQ2 = r1.Q2(jC0) + this.I.f51492a;
            long jN13 = jN12 - r1.N1(E0().f49420a);
            j10 = 0;
            long jMin = Math.min(this.f51343q, j14 / 2);
            j12 = jN13 < jMin ? jMin : jN13;
            j11 = jQ2;
        } else {
            j10 = 0;
            j11 = -9223372036854775807L;
            j12 = 0;
        }
        long jN14 = jC0 - r1.N1(gVarD.f51530b);
        androidx.media3.exoplayer.dash.manifest.c cVar2 = this.I;
        p0(new b(cVar2.f51492a, j11, this.X, this.f51341p0, jN14, j14, j12, cVar2, b(), this.I.f51495d ? E0() : null));
        if (this.f51332h) {
            return;
        }
        this.F.removeCallbacks(this.f51350x);
        if (z11) {
            this.F.postDelayed(this.f51350x, D0(this.I, r1.G0(this.X)));
        }
        if (this.L) {
            c1();
            return;
        }
        if (z10) {
            androidx.media3.exoplayer.dash.manifest.c cVar3 = this.I;
            if (cVar3.f51495d) {
                long j15 = cVar3.f51496e;
                if (j15 != -9223372036854775807L) {
                    if (j15 == j10) {
                        j15 = 5000;
                    }
                    Y0(Math.max(j10, (this.M + j15) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void V0(androidx.media3.exoplayer.dash.manifest.o oVar) {
        String str = oVar.f51594a;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            W0(oVar);
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            X0(oVar, new d());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            X0(oVar, new h());
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            I0();
        } else {
            R0(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void W0(androidx.media3.exoplayer.dash.manifest.o oVar) {
        try {
            S0(r1.W1(oVar.f51595b) - this.Q);
        } catch (ParserException e10) {
            R0(e10);
        }
    }

    private void X0(androidx.media3.exoplayer.dash.manifest.o oVar, p.a<Long> aVar) {
        b1(new p(this.B, Uri.parse(oVar.f51595b), 5, aVar), new g(this, null), 1);
    }

    private void Y0(long j10) {
        this.F.postDelayed(this.f51349w, j10);
    }

    private synchronized void Z0(z0.g gVar) {
        this.Q1 = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a1() {
        try {
            T0(false);
        } catch (Exception e10) {
            this.E = new IOException(e10);
        }
    }

    private <T> void b1(p<T> pVar, Loader.b<p<T>> bVar, int i10) {
        this.C.n(pVar, bVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1() {
        Uri uri;
        this.F.removeCallbacks(this.f51349w);
        if (this.C.j()) {
            return;
        }
        if (this.C.k()) {
            this.L = true;
            return;
        }
        synchronized (this.f51347u) {
            uri = this.G;
        }
        this.L = false;
        v.b bVar = new v.b();
        bVar.j(uri);
        bVar.c(1);
        v vVarA = bVar.a();
        if (this.f51336l != null) {
            h.f fVar = new h.f(this.f51336l, "d");
            fVar.l("m");
            androidx.media3.exoplayer.dash.manifest.c cVar = this.I;
            if (cVar != null) {
                fVar.i(cVar.f51495d);
            }
            vVarA = fVar.a().a(vVarA);
        }
        b1(new p(this.B, vVarA, 4, this.f51345s), this.f51346t, this.f51338n.d(4));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d1(long j10, long j11) {
        long j12;
        long jMin;
        long jQ2;
        long j13;
        long j14;
        long j15;
        long j16;
        long jY;
        float f10;
        float f11;
        androidx.media3.exoplayer.dash.manifest.l lVar;
        z0.g gVar = b().f49339d;
        long jQ22 = r1.Q2(j10);
        long j17 = gVar.f49422c;
        if (j17 == -9223372036854775807L) {
            androidx.media3.exoplayer.dash.manifest.l lVar2 = this.I.f51501j;
            if (lVar2 != null) {
                long j18 = lVar2.f51577c;
                if (j18 != -9223372036854775807L) {
                    jMin = Math.min(jQ22, j18);
                }
            }
            j12 = jQ22;
            jQ2 = r1.Q2(j10 - j11);
            if (jQ2 < 0 && j12 > 0) {
                jQ2 = 0;
            }
            j13 = this.I.f51494c;
            if (j13 != -9223372036854775807L) {
                jQ2 = Math.min(jQ2 + j13, jQ22);
            }
            long jY2 = jQ2;
            j14 = gVar.f49421b;
            if (j14 == -9223372036854775807L) {
                jY2 = r1.y(j14, jY2, jQ22);
            } else {
                androidx.media3.exoplayer.dash.manifest.l lVar3 = this.I.f51501j;
                if (lVar3 != null) {
                    long j19 = lVar3.f51576b;
                    if (j19 != -9223372036854775807L) {
                        jY2 = r1.y(j19, jY2, jQ22);
                    }
                }
            }
            j15 = jY2;
            j16 = j15 <= j12 ? j15 : j12;
            jY = E0().f49420a;
            if (jY == -9223372036854775807L) {
                androidx.media3.exoplayer.dash.manifest.c cVar = this.I;
                androidx.media3.exoplayer.dash.manifest.l lVar4 = cVar.f51501j;
                if (lVar4 != null) {
                    long j20 = lVar4.f51575a;
                    if (j20 != -9223372036854775807L) {
                        jY = j20;
                    } else {
                        jY = cVar.f51498g;
                        if (jY == -9223372036854775807L) {
                            jY = this.f51340p;
                        }
                    }
                }
            }
            if (jY < j15) {
                jY = j15;
            }
            if (jY > j16) {
                jY = r1.y(r1.Q2(j10 - Math.min(this.f51343q, j11 / 2)), j15, j16);
            }
            long j21 = j16;
            f10 = gVar.f49423d;
            if (f10 == -3.4028235E38f) {
                androidx.media3.exoplayer.dash.manifest.l lVar5 = this.I.f51501j;
                f10 = lVar5 != null ? lVar5.f51578d : -3.4028235E38f;
            }
            f11 = gVar.f49424e;
            if (f11 == -3.4028235E38f) {
                androidx.media3.exoplayer.dash.manifest.l lVar6 = this.I.f51501j;
                f11 = lVar6 != null ? lVar6.f51579e : -3.4028235E38f;
            }
            if (f10 == -3.4028235E38f && f11 == -3.4028235E38f && ((lVar = this.I.f51501j) == null || lVar.f51575a == -9223372036854775807L)) {
                f10 = 1.0f;
                f11 = 1.0f;
            }
            z0.g.a aVar = new z0.g.a();
            aVar.k(jY);
            aVar.i(j15);
            aVar.g(j21);
            aVar.j(f10);
            aVar.h(f11);
            Z0(aVar.f());
        }
        jMin = Math.min(jQ22, j17);
        j12 = jMin;
        jQ2 = r1.Q2(j10 - j11);
        if (jQ2 < 0) {
            jQ2 = 0;
        }
        j13 = this.I.f51494c;
        if (j13 != -9223372036854775807L) {
        }
        long jY22 = jQ2;
        j14 = gVar.f49421b;
        if (j14 == -9223372036854775807L) {
        }
        j15 = jY22;
        if (j15 <= j12) {
        }
        jY = E0().f49420a;
        if (jY == -9223372036854775807L) {
        }
        if (jY < j15) {
        }
        if (jY > j16) {
        }
        long j212 = j16;
        f10 = gVar.f49423d;
        if (f10 == -3.4028235E38f) {
        }
        f11 = gVar.f49424e;
        if (f11 == -3.4028235E38f) {
        }
        if (f10 == -3.4028235E38f) {
            f10 = 1.0f;
            f11 = 1.0f;
        }
        z0.g.a aVar2 = new z0.g.a();
        aVar2.k(jY);
        aVar2.i(j15);
        aVar2.g(j212);
        aVar2.j(f10);
        aVar2.h(f11);
        Z0(aVar2.f());
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        int iIntValue = ((Integer) bVar.f53722a).intValue() - this.f51341p0;
        a1.a aVarA0 = a0(bVar);
        q.a aVarU = U(bVar);
        int i10 = this.f51341p0 + iIntValue;
        androidx.media3.exoplayer.dash.e eVar = new androidx.media3.exoplayer.dash.e(i10, this.I, this.f51339o, iIntValue, this.f51334j, this.D, this.f51336l, this.f51337m, aVarU, this.f51338n, aVarA0, this.X, this.f51352z, bVar2, this.f51335k, this.f51351y, f0(), this.A);
        this.f51348v.put(i10, eVar);
        return eVar;
    }

    void J0(long j10) {
        long j11 = this.Z;
        if (j11 == -9223372036854775807L || j11 < j10) {
            this.Z = j10;
        }
    }

    void K0() {
        this.F.removeCallbacks(this.f51350x);
        c1();
    }

    void L0(p<?> pVar, long j10, long j11) {
        androidx.media3.exoplayer.source.c0 c0Var = new androidx.media3.exoplayer.source.c0(pVar.f54427a, pVar.f54428b, pVar.f(), pVar.d(), j10, j11, pVar.b());
        this.f51338n.getClass();
        this.f51344r.l(c0Var, pVar.f54429c);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized void M(z0 z0Var) {
        this.f51342p1 = z0Var;
        this.Q1 = z0Var.f49339d;
    }

    void M0(p<androidx.media3.exoplayer.dash.manifest.c> pVar, long j10, long j11) {
        androidx.media3.exoplayer.source.c0 c0Var = new androidx.media3.exoplayer.source.c0(pVar.f54427a, pVar.f54428b, pVar.f(), pVar.d(), j10, j11, pVar.b());
        this.f51338n.getClass();
        this.f51344r.o(c0Var, pVar.f54429c);
        androidx.media3.exoplayer.dash.manifest.c cVarE = pVar.e();
        androidx.media3.exoplayer.dash.manifest.c cVar = this.I;
        int iE = cVar == null ? 0 : cVar.e();
        long j12 = cVarE.d(0).f51530b;
        int i10 = 0;
        while (i10 < iE && this.I.d(i10).f51530b < j12) {
            i10++;
        }
        if (cVarE.f51495d) {
            if (iE - i10 > cVarE.e()) {
                c0.n("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j13 = this.Z;
                if (j13 == -9223372036854775807L || cVarE.f51499h * 1000 > j13) {
                    this.Y = 0;
                } else {
                    c0.n("DashMediaSource", "Loaded stale dynamic manifest: " + cVarE.f51499h + ", " + this.Z);
                }
            }
            int i11 = this.Y;
            this.Y = i11 + 1;
            if (i11 < this.f51338n.d(pVar.f54429c)) {
                Y0(F0());
                return;
            } else {
                this.E = new DashManifestStaleException();
                return;
            }
        }
        this.I = cVarE;
        this.L = cVarE.f51495d & this.L;
        this.M = j10 - j11;
        this.Q = j10;
        this.f51341p0 += i10;
        synchronized (this.f51347u) {
            try {
                if (pVar.f54428b.f50129a.equals(this.G) || (this.f51336l != null && androidx.media3.exoplayer.upstream.h.c(pVar.f54428b.f50129a).equals(this.G))) {
                    Uri uriC = this.I.f51502k;
                    if (uriC == null) {
                        uriC = androidx.media3.exoplayer.upstream.h.c(pVar.f());
                    }
                    this.G = uriC;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        androidx.media3.exoplayer.dash.manifest.c cVar2 = this.I;
        if (!cVar2.f51495d || this.X != -9223372036854775807L) {
            T0(true);
            return;
        }
        androidx.media3.exoplayer.dash.manifest.o oVar = cVar2.f51500i;
        if (oVar != null) {
            V0(oVar);
        } else {
            I0();
        }
    }

    Loader.c N0(p<androidx.media3.exoplayer.dash.manifest.c> pVar, long j10, long j11, IOException iOException, int i10) {
        androidx.media3.exoplayer.source.c0 c0Var = new androidx.media3.exoplayer.source.c0(pVar.f54427a, pVar.f54428b, pVar.f(), pVar.d(), j10, j11, pVar.b());
        long jC = this.f51338n.c(new m.d(c0Var, new g0(pVar.f54429c), iOException, i10));
        Loader.c cVarI = jC == -9223372036854775807L ? Loader.f54080l : Loader.i(false, jC);
        boolean zC = cVarI.c();
        this.f51344r.s(c0Var, pVar.f54429c, iOException, !zC);
        if (!zC) {
            this.f51338n.getClass();
        }
        return cVarI;
    }

    void O0(p<androidx.media3.exoplayer.dash.manifest.c> pVar, long j10, long j11, int i10) {
        this.f51344r.v(i10 == 0 ? new androidx.media3.exoplayer.source.c0(pVar.f54427a, pVar.f54428b, j10) : new androidx.media3.exoplayer.source.c0(pVar.f54427a, pVar.f54428b, pVar.f(), pVar.d(), j10, j11, pVar.b()), pVar.f54429c, i10);
    }

    void P0(p<Long> pVar, long j10, long j11) {
        androidx.media3.exoplayer.source.c0 c0Var = new androidx.media3.exoplayer.source.c0(pVar.f54427a, pVar.f54428b, pVar.f(), pVar.d(), j10, j11, pVar.b());
        this.f51338n.getClass();
        this.f51344r.o(c0Var, pVar.f54429c);
        S0(pVar.e().longValue() - j10);
    }

    Loader.c Q0(p<Long> pVar, long j10, long j11, IOException iOException) {
        this.f51344r.s(new androidx.media3.exoplayer.source.c0(pVar.f54427a, pVar.f54428b, pVar.f(), pVar.d(), j10, j11, pVar.b()), pVar.f54429c, iOException, true);
        this.f51338n.getClass();
        R0(iOException);
        return Loader.f54079k;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(z0 z0Var) {
        z0.h hVar = b().f49337b;
        hVar.getClass();
        z0.h hVar2 = z0Var.f49337b;
        return hVar2 != null && hVar2.f49438a.equals(hVar.f49438a) && hVar2.f49442e.equals(hVar.f49442e) && Objects.equals(hVar2.f49440c, hVar.f49440c);
    }

    public void U0(Uri uri) {
        synchronized (this.f51347u) {
            this.G = uri;
            this.H = uri;
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized z0 b() {
        return this.f51342p1;
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void o0(@q0 m1 m1Var) {
        this.D = m1Var;
        this.f51337m.b(Looper.myLooper(), f0());
        this.f51337m.prepare();
        if (this.f51332h) {
            T0(false);
            return;
        }
        this.B = this.f51333i.a();
        this.C = this.A != null ? new Loader(this.A.get()) : new Loader("DashMediaSource");
        this.F = r1.J();
        c1();
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void q0() {
        this.L = false;
        this.B = null;
        Loader loader = this.C;
        if (loader != null) {
            loader.m(null);
            this.C = null;
        }
        Z0(b().f49339d);
        this.M = 0L;
        this.Q = 0L;
        this.G = this.H;
        this.E = null;
        Handler handler = this.F;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.F = null;
        }
        this.X = -9223372036854775807L;
        this.Y = 0;
        this.Z = -9223372036854775807L;
        this.f51348v.clear();
        this.f51339o.i();
        this.f51337m.release();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        androidx.media3.exoplayer.dash.e eVar = (androidx.media3.exoplayer.dash.e) r0Var;
        eVar.O();
        this.f51348v.remove(eVar.f51383a);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void v() throws IOException {
        this.f51352z.b();
    }

    private DashMediaSource(z0 z0Var, @q0 androidx.media3.exoplayer.dash.manifest.c cVar, @q0 o.a aVar, @q0 p.a<? extends androidx.media3.exoplayer.dash.manifest.c> aVar2, c.a aVar3, androidx.media3.exoplayer.source.h hVar, @q0 androidx.media3.exoplayer.upstream.f fVar, r rVar, androidx.media3.exoplayer.upstream.m mVar, long j10, long j11, @q0 com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
        this.f51342p1 = z0Var;
        this.Q1 = z0Var.f49339d;
        z0.h hVar2 = z0Var.f49337b;
        hVar2.getClass();
        this.G = hVar2.f49438a;
        this.H = z0Var.f49337b.f49438a;
        this.I = cVar;
        this.f51333i = aVar;
        this.f51345s = aVar2;
        this.f51334j = aVar3;
        this.f51336l = fVar;
        this.f51337m = rVar;
        this.f51338n = mVar;
        this.f51340p = j10;
        this.f51343q = j11;
        this.f51335k = hVar;
        this.A = s0Var;
        this.f51339o = new androidx.media3.exoplayer.dash.b();
        boolean z10 = cVar != null;
        this.f51332h = z10;
        a aVar4 = null;
        this.f51344r = a0(null);
        this.f51347u = new Object();
        this.f51348v = new SparseArray<>();
        this.f51351y = new c(this, aVar4);
        this.Z = -9223372036854775807L;
        this.X = -9223372036854775807L;
        if (!z10) {
            this.f51346t = new e(this, aVar4);
            this.f51352z = new f();
            this.f51349w = new Runnable() { // from class: androidx.media3.exoplayer.dash.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f51420a.c1();
                }
            };
            this.f51350x = new Runnable() { // from class: androidx.media3.exoplayer.dash.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f51421a.a1();
                }
            };
            return;
        }
        j0.g0(true ^ cVar.f51495d);
        this.f51346t = null;
        this.f51349w = null;
        this.f51350x = null;
        this.f51352z = new o.a();
    }

    public static final class Factory implements b1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c.a f51353c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private final o.a f51354d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private f.c f51355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private t f51356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private androidx.media3.exoplayer.source.h f51357g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.m f51358h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f51359i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f51360j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @q0
        private p.a<? extends androidx.media3.exoplayer.dash.manifest.c> f51361k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @q0
        private com.google.common.base.s0<androidx.media3.exoplayer.util.c> f51362l;

        public Factory(o.a aVar) {
            this(new k.a(aVar, 1), aVar);
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public /* bridge */ /* synthetic */ s0.a a(q.a aVar) {
            w(aVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public s0.a b(int i10) {
            this.f51353c.b(i10);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @Deprecated
        @y5.a
        public s0.a c(boolean z10) {
            this.f51353c.c(z10);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public /* bridge */ /* synthetic */ s0.a d(t tVar) {
            r(tVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        public int[] e() {
            return new int[]{0};
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public /* bridge */ /* synthetic */ s0.a f(androidx.media3.exoplayer.upstream.m mVar) {
            t(mVar);
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public s0.a g(f.c cVar) {
            cVar.getClass();
            this.f51355e = cVar;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        @y5.a
        public s0.a i(com.google.common.base.s0 s0Var) {
            this.f51362l = s0Var;
            return this;
        }

        @Override // androidx.media3.exoplayer.source.s0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public DashMediaSource h(z0 z0Var) {
            z0Var.f49337b.getClass();
            p.a dVar = this.f51361k;
            if (dVar == null) {
                dVar = new androidx.media3.exoplayer.dash.manifest.d();
            }
            List list = z0Var.f49337b.f49442e;
            p.a xVar = !list.isEmpty() ? new x(dVar, list) : dVar;
            f.c cVar = this.f51355e;
            return new DashMediaSource(z0Var, null, this.f51354d, xVar, this.f51353c, this.f51357g, cVar == null ? null : cVar.b(z0Var), this.f51356f.a(z0Var), this.f51358h, this.f51359i, this.f51360j, this.f51362l, null);
        }

        public DashMediaSource k(androidx.media3.exoplayer.dash.manifest.c cVar) {
            z0.c cVar2 = new z0.c();
            cVar2.M(Uri.EMPTY);
            cVar2.E("DashMediaSource");
            cVar2.G("application/dash+xml");
            return l(cVar, cVar2.a());
        }

        public DashMediaSource l(androidx.media3.exoplayer.dash.manifest.c cVar, z0 z0Var) {
            j0.d(!cVar.f51495d);
            z0.c cVarA = z0Var.a();
            cVarA.G("application/dash+xml");
            if (z0Var.f49337b == null) {
                cVarA.M(Uri.EMPTY);
            }
            z0 z0VarA = cVarA.a();
            f.c cVar2 = this.f51355e;
            return new DashMediaSource(z0VarA, cVar, null, null, this.f51353c, this.f51357g, cVar2 == null ? null : cVar2.b(z0VarA), this.f51356f.a(z0VarA), this.f51358h, this.f51359i, this.f51360j, this.f51362l, null);
        }

        @Deprecated
        @y5.a
        public Factory m(boolean z10) {
            this.f51353c.c(z10);
            return this;
        }

        @y5.a
        public Factory n(int i10) {
            this.f51353c.b(i10);
            return this;
        }

        @y5.a
        public Factory o(f.c cVar) {
            cVar.getClass();
            this.f51355e = cVar;
            return this;
        }

        @y5.a
        public Factory p(androidx.media3.exoplayer.source.h hVar) {
            j0.F(hVar, "DashMediaSource.Factory#setCompositeSequenceableLoaderFactory no longer handles null by instantiating a new DefaultCompositeSequenceableLoaderFactory. Explicitly construct and pass an instance in order to retain the old behavior.");
            this.f51357g = hVar;
            return this;
        }

        @y5.a
        public Factory q(com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
            this.f51362l = s0Var;
            return this;
        }

        @y5.a
        public Factory r(t tVar) {
            j0.F(tVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            this.f51356f = tVar;
            return this;
        }

        @y5.a
        public Factory s(long j10) {
            this.f51359i = j10;
            return this;
        }

        @y5.a
        public Factory t(androidx.media3.exoplayer.upstream.m mVar) {
            j0.F(mVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            this.f51358h = mVar;
            return this;
        }

        @y5.a
        public Factory u(@q0 p.a<? extends androidx.media3.exoplayer.dash.manifest.c> aVar) {
            this.f51361k = aVar;
            return this;
        }

        @y5.a
        public Factory v(long j10) {
            this.f51360j = j10;
            return this;
        }

        @y5.a
        public Factory w(q.a aVar) {
            c.a aVar2 = this.f51353c;
            aVar.getClass();
            aVar2.a(aVar);
            return this;
        }

        public Factory(c.a aVar, @q0 o.a aVar2) {
            aVar.getClass();
            this.f51353c = aVar;
            this.f51354d = aVar2;
            this.f51356f = new androidx.media3.exoplayer.drm.j();
            this.f51358h = new androidx.media3.exoplayer.upstream.l(-1);
            this.f51359i = 30000L;
            this.f51360j = 5000000L;
            this.f51357g = new androidx.media3.exoplayer.source.m();
            m(true);
            this.f51362l = null;
        }
    }
}