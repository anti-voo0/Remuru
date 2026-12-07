package androidx.media3.exoplayer.dash.offline;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.u0;
import androidx.media3.common.z0;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.dash.h;
import androidx.media3.exoplayer.dash.i;
import androidx.media3.exoplayer.dash.manifest.j;
import androidx.media3.exoplayer.offline.DownloadException;
import androidx.media3.exoplayer.offline.b0;
import androidx.media3.exoplayer.offline.c0;
import androidx.media3.exoplayer.upstream.p;
import androidx.media3.extractor.g;
import com.google.common.base.s0;
import com.google.common.collect.m6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DashDownloader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c extends b0<androidx.media3.exoplayer.dash.manifest.c> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.b f51600p;

    /* JADX INFO: compiled from: DashDownloader.java */
    class a extends u0<g, IOException> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ o f51601h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ int f51602i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ j f51603j;

        a(o oVar, int i10, j jVar) {
            this.f51601h = oVar;
            this.f51602i = i10;
            this.f51603j = jVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.media3.common.util.u0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public g d() throws IOException {
            return i.f(this.f51601h, this.f51602i, this.f51603j, 0);
        }
    }

    /* JADX INFO: compiled from: DashDownloader.java */
    public static final class b extends b0.b<androidx.media3.exoplayer.dash.manifest.c> {
        public b(a.d dVar) {
            super(dVar, new androidx.media3.exoplayer.dash.manifest.d());
        }

        @Override // androidx.media3.exoplayer.offline.b0.b, androidx.media3.exoplayer.offline.c0
        @y5.a
        public c0 a(long j10) {
            super.a(j10);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.b0.b, androidx.media3.exoplayer.offline.c0
        @y5.a
        public c0 c(long j10) {
            super.c(j10);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.b0.b, androidx.media3.exoplayer.offline.c0
        @y5.a
        public c0 d(long j10) {
            super.d(j10);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.b0.b, androidx.media3.exoplayer.offline.c0
        @y5.a
        public c0 e(Executor executor) {
            super.e(executor);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.b0.b
        @y5.a
        /* JADX INFO: renamed from: f */
        public b0.b c(long j10) {
            super.c(j10);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.b0.b
        @y5.a
        /* JADX INFO: renamed from: g */
        public b0.b e(Executor executor) {
            super.e(executor);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.b0.b
        @y5.a
        /* JADX INFO: renamed from: h */
        public b0.b d(long j10) {
            super.d(j10);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.b0.b
        @y5.a
        /* JADX INFO: renamed from: i */
        public b0.b a(long j10) {
            super.a(j10);
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.c0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public c b(z0 z0Var) {
            return new c(z0Var, this.f52575b, this.f52574a, this.f52576c, this.f52577d, this.f52578e, this.f52579f, null);
        }

        @y5.a
        public b k(long j10) {
            super.c(j10);
            return this;
        }

        @y5.a
        public b l(Executor executor) {
            super.e(executor);
            return this;
        }

        @y5.a
        public b m(androidx.media3.exoplayer.dash.manifest.d dVar) {
            this.f52575b = dVar;
            return this;
        }

        @y5.a
        public b n(long j10) {
            super.d(j10);
            return this;
        }

        @y5.a
        public b o(long j10) {
            super.a(j10);
            return this;
        }
    }

    /* synthetic */ c(z0 z0Var, p.a aVar, a.d dVar, Executor executor, long j10, long j11, long j12, a aVar2) {
        this(z0Var, aVar, dVar, executor, j10, j11, j12);
    }

    public static /* synthetic */ u0 m(c cVar, o oVar, int i10, j jVar) {
        cVar.getClass();
        return cVar.new a(oVar, i10, jVar);
    }

    private void n(o oVar, androidx.media3.exoplayer.dash.manifest.a aVar, long j10, long j11, boolean z10, ArrayList<b0.d> arrayList) throws InterruptedException, IOException {
        c cVar = this;
        int i10 = 0;
        while (i10 < aVar.f51481c.size()) {
            j jVar = (j) aVar.f51481c.get(i10);
            try {
            } catch (IOException e10) {
                e = e10;
            }
            try {
                h hVarP = cVar.p(oVar, aVar.f51480b, jVar, z10);
                if (hVarP == null) {
                    throw new DownloadException("Missing segment index");
                }
                long jF = hVarP.f(j11);
                if (jF == -1) {
                    throw new DownloadException("Unbounded segment index");
                }
                androidx.media3.exoplayer.dash.manifest.b bVarJ = cVar.f51600p.j(jVar.f51546d);
                r1.o(bVarJ);
                String str = bVarJ.f51488a;
                androidx.media3.exoplayer.dash.manifest.i iVarN = jVar.n();
                if (iVarN != null) {
                    arrayList.add(cVar.o(jVar, str, j10, iVarN));
                }
                androidx.media3.exoplayer.dash.manifest.i iVarM = jVar.m();
                c cVar2 = this;
                if (iVarM != null) {
                    arrayList.add(cVar2.o(jVar, str, j10, iVarM));
                }
                long j12 = cVar2.f52558a - j10;
                j jVar2 = jVar;
                String str2 = str;
                long j13 = cVar2.f52559b;
                long j14 = j13 != -9223372036854775807L ? j13 + j12 : -9223372036854775807L;
                long jG = (z10 || j12 <= 0) ? hVarP.g() : hVarP.e(j12, j11);
                long jG2 = (j14 == -9223372036854775807L || z10 || j14 >= j10 + j11) ? (hVarP.g() + jF) - 1 : hVarP.e(j14, j11);
                while (true) {
                    long j15 = jG;
                    if (j15 <= jG2) {
                        j jVar3 = jVar2;
                        String str3 = str2;
                        arrayList.add(cVar2.o(jVar3, str3, hVarP.a(j15) + j10, hVarP.h(j15)));
                        jG = j15 + 1;
                        cVar2 = this;
                        jVar2 = jVar3;
                        str2 = str3;
                    }
                }
            } catch (IOException e11) {
                e = e11;
                if (!z10) {
                    throw e;
                }
            }
            i10++;
            cVar = this;
        }
    }

    private b0.d o(j jVar, String str, long j10, androidx.media3.exoplayer.dash.manifest.i iVar) {
        return new b0.d(j10, i.c(jVar, str, iVar, 0, m6.r()));
    }

    @q0
    private h p(final o oVar, final int i10, final j jVar, boolean z10) throws InterruptedException, IOException {
        h hVarL = jVar.l();
        if (hVarL != null) {
            return hVarL;
        }
        g gVar = (g) f(new s0() { // from class: androidx.media3.exoplayer.dash.offline.a
            @Override // com.google.common.base.s0
            public final Object get() {
                return c.m(this.f51596a, oVar, i10, jVar);
            }
        }, z10);
        if (gVar == null) {
            return null;
        }
        return new androidx.media3.exoplayer.dash.j(gVar, jVar.f51547e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.offline.b0
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public List<b0.d> i(o oVar, androidx.media3.exoplayer.dash.manifest.c cVar, boolean z10) throws InterruptedException, IOException {
        int i10;
        c cVar2 = this;
        ArrayList<b0.d> arrayList = new ArrayList<>();
        int i11 = 0;
        while (i11 < cVar.e()) {
            androidx.media3.exoplayer.dash.manifest.g gVarD = cVar.d(i11);
            long jN1 = r1.N1(gVarD.f51530b);
            long jG = cVar.g(i11);
            if (jG != -9223372036854775807L) {
                i10 = i11;
                if (jN1 + jG <= cVar2.f52558a) {
                    continue;
                }
                i11 = i10 + 1;
                cVar2 = this;
            } else {
                i10 = i11;
            }
            long j10 = cVar2.f52559b;
            if (j10 != -9223372036854775807L && jN1 >= cVar2.f52558a + j10) {
                break;
            }
            List list = gVarD.f51531c;
            int i12 = 0;
            while (i12 < list.size()) {
                cVar2.n(oVar, (androidx.media3.exoplayer.dash.manifest.a) list.get(i12), jN1, jG, z10, arrayList);
                i12++;
                cVar2 = this;
            }
            i11 = i10 + 1;
            cVar2 = this;
        }
        return arrayList;
    }

    @Deprecated
    public c(z0 z0Var, a.d dVar) {
        this(z0Var, dVar, new androidx.media3.exoplayer.dash.offline.b());
    }

    @Deprecated
    public c(z0 z0Var, a.d dVar, Executor executor) {
        this(z0Var, new androidx.media3.exoplayer.dash.manifest.d(), dVar, executor, 20000L, 0L, -9223372036854775807L);
    }

    private c(z0 z0Var, p.a<androidx.media3.exoplayer.dash.manifest.c> aVar, a.d dVar, Executor executor, long j10, long j11, long j12) {
        super(z0Var, aVar, dVar, executor, j10, j11, j12);
        this.f51600p = new androidx.media3.exoplayer.dash.b();
    }
}