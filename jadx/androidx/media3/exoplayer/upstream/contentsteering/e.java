package androidx.media3.exoplayer.upstream.contentsteering;

import android.net.Uri;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.i1;
import androidx.media3.common.util.k;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.x;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.o;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.c0;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.p;
import com.google.common.base.j0;
import com.google.common.base.s0;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SteeringManifestTracker.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m1
    static final long f54132l = 300000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f54133m = "SteeringManifestTracker";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f54134n = "Retry-After";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.a f54135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final s0<androidx.media3.exoplayer.util.c> f54136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f54137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f54138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private Uri f54139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private b f54140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private a1.a f54141g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private androidx.media3.exoplayer.upstream.contentsteering.a f54142h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private x f54143i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private Loader f54144j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54145k;

    /* JADX INFO: compiled from: SteeringManifestTracker.java */
    public interface b {
        void a(androidx.media3.exoplayer.upstream.contentsteering.a aVar);

        m6<String, String> b();
    }

    /* JADX INFO: compiled from: SteeringManifestTracker.java */
    private class c implements Loader.b<p<androidx.media3.exoplayer.upstream.contentsteering.a>> {
        private c() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void q(p<androidx.media3.exoplayer.upstream.contentsteering.a> pVar, long j10, long j11, boolean z10) {
            if (e.this.f54145k) {
                c0 c0VarM = e.m(pVar, j10, j11);
                a1.a aVar = e.this.f54141g;
                aVar.getClass();
                aVar.l(c0VarM, 8);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void w(p<androidx.media3.exoplayer.upstream.contentsteering.a> pVar, long j10, long j11) {
            if (e.this.f54145k) {
                androidx.media3.exoplayer.upstream.contentsteering.a aVarE = pVar.e();
                aVarE.getClass();
                e.this.f54142h = aVarE;
                b bVar = e.this.f54140f;
                bVar.getClass();
                bVar.a(aVarE);
                e eVar = e.this;
                Uri uri = eVar.f54139e;
                uri.getClass();
                eVar.f54139e = e.n(uri, aVarE.f54110c);
                long j12 = aVarE.f54109b;
                if (j12 == -9223372036854775807L) {
                    j12 = 300000;
                }
                x xVar = e.this.f54143i;
                xVar.getClass();
                final e eVar2 = e.this;
                xVar.m(new Runnable() { // from class: androidx.media3.exoplayer.upstream.contentsteering.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        eVar2.o();
                    }
                }, j12);
                c0 c0VarM = e.m(pVar, j10, j11);
                a1.a aVar = e.this.f54141g;
                aVar.getClass();
                aVar.o(c0VarM, 8);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Loader.c h(p<androidx.media3.exoplayer.upstream.contentsteering.a> pVar, long j10, long j11, IOException iOException, int i10) {
            long j12;
            if (!e.this.f54145k) {
                return Loader.f54079k;
            }
            int i11 = iOException instanceof HttpDataSource.InvalidResponseCodeException ? ((HttpDataSource.InvalidResponseCodeException) iOException).f49801h : Integer.MAX_VALUE;
            if (i11 == 410) {
                Loader loader = e.this.f54144j;
                loader.getClass();
                loader.m(null);
                x xVar = e.this.f54143i;
                xVar.getClass();
                xVar.f(null);
                j12 = -9223372036854775807L;
            } else {
                j12 = 300000;
                if (i11 == 429) {
                    List<String> list = pVar.d().get("Retry-After");
                    if (list != null) {
                        try {
                            j12 = Long.parseLong(list.get(0)) * 1000;
                        } catch (NumberFormatException unused) {
                            androidx.media3.common.util.c0.n("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                        }
                    }
                } else if (e.this.f54142h != null && e.this.f54142h.f54109b != -9223372036854775807L) {
                    j12 = e.this.f54142h.f54109b;
                }
            }
            if (j12 != -9223372036854775807L) {
                x xVar2 = e.this.f54143i;
                xVar2.getClass();
                final e eVar = e.this;
                xVar2.m(new Runnable() { // from class: androidx.media3.exoplayer.upstream.contentsteering.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        eVar.o();
                    }
                }, j12);
            }
            c0 c0VarM = e.m(pVar, j10, j11);
            a1.a aVar = e.this.f54141g;
            aVar.getClass();
            aVar.s(c0VarM, 8, iOException, j12 == -9223372036854775807L);
            return Loader.f54079k;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void n(p<androidx.media3.exoplayer.upstream.contentsteering.a> pVar, long j10, long j11, int i10) {
            if (e.this.f54145k) {
                c0 c0VarM = e.m(pVar, j10, j11);
                a1.a aVar = e.this.f54141g;
                aVar.getClass();
                aVar.v(c0VarM, 8, i10);
            }
        }
    }

    public e(o.a aVar, @q0 s0<androidx.media3.exoplayer.util.c> s0Var) {
        this(aVar, s0Var, k.f48919a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c0 m(p<androidx.media3.exoplayer.upstream.contentsteering.a> pVar, long j10, long j11) {
        return new c0(pVar.f54427a, pVar.f54428b, pVar.f(), pVar.d(), j10, j11, pVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Uri n(Uri uri, @q0 Uri uri2) {
        return uri2 == null ? uri : i1.c(uri2.toString()) ? uri2 : i1.g(uri.toString(), uri2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        j0.g0(this.f54145k);
        Uri uri = this.f54139e;
        uri.getClass();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        b bVar = this.f54140f;
        bVar.getClass();
        mb<Map.Entry<String, String>> it = bVar.b().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            builderBuildUpon.appendQueryParameter(next.getKey(), next.getValue());
        }
        v.b bVar2 = new v.b();
        Uri uriBuild = builderBuildUpon.build();
        uriBuild.getClass();
        bVar2.j(uriBuild);
        p pVar = new p(this.f54135a.a(), bVar2.a(), 8, new d());
        Loader loader = this.f54144j;
        loader.getClass();
        loader.n(pVar, this.f54138d, 0);
    }

    public void p(Uri uri, b bVar, a1.a aVar) {
        this.f54139e = uri;
        this.f54140f = bVar;
        this.f54141g = aVar;
        this.f54143i = this.f54137c.c(r1.s0(), null);
        this.f54144j = this.f54136b != null ? new Loader(this.f54136b.get()) : new Loader("SteeringManifestTracker");
        this.f54145k = true;
        o();
    }

    public void q() {
        this.f54142h = null;
        Loader loader = this.f54144j;
        if (loader != null) {
            loader.m(null);
            this.f54144j = null;
        }
        x xVar = this.f54143i;
        if (xVar != null) {
            xVar.f(null);
            this.f54143i = null;
        }
        this.f54140f = null;
        this.f54141g = null;
        this.f54145k = false;
    }

    e(o.a aVar, @q0 s0<androidx.media3.exoplayer.util.c> s0Var, k kVar) {
        this.f54135a = aVar;
        this.f54136b = s0Var;
        this.f54137c = kVar;
        this.f54138d = new c();
    }
}