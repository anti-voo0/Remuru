package androidx.media3.exoplayer.offline;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.StreamKey;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.u0;
import androidx.media3.common.z0;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.cache.h;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.offline.u;
import androidx.media3.exoplayer.offline.w;
import androidx.media3.exoplayer.upstream.p;
import com.google.common.base.s0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SegmentDownloader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class b0<M extends w<M>> implements u {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f52556n = 20000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f52557o = 131072;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f52558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f52559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.datasource.v f52560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p.a<M> f52561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<StreamKey> f52562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a.d f52563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Cache f52564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.media3.datasource.cache.f f52565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private final PriorityTaskManager f52566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Executor f52567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f52568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ArrayList<u0<?, ?>> f52569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile boolean f52570m;

    /* JADX INFO: compiled from: SegmentDownloader.java */
    class a extends u0<M, IOException> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.media3.datasource.o f52571h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.media3.datasource.v f52572i;

        a(androidx.media3.datasource.o oVar, androidx.media3.datasource.v vVar) {
            this.f52571h = oVar;
            this.f52572i = vVar;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.media3.common.util.u0
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public M d() throws IOException {
            return (M) androidx.media3.exoplayer.upstream.p.h(this.f52571h, b0.this.f52561d, this.f52572i, 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: SegmentDownloader.java */
    public static abstract class b<M extends w<M>> implements c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final a.d f52574a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected p.a<M> f52575b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected long f52578e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected Executor f52576c = new androidx.media3.exoplayer.dash.offline.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected long f52577d = 20000;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected long f52579f = -9223372036854775807L;

        public b(a.d dVar, p.a<M> aVar) {
            this.f52574a = dVar;
            this.f52575b = aVar;
        }

        @Override // androidx.media3.exoplayer.offline.c0
        @y5.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public b<M> c(long j10) {
            this.f52579f = j10;
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.c0
        @y5.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public b<M> e(Executor executor) {
            this.f52576c = executor;
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.c0
        @y5.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b<M> d(long j10) {
            this.f52577d = j10;
            return this;
        }

        @Override // androidx.media3.exoplayer.offline.c0
        @y5.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b<M> a(long j10) {
            this.f52578e = j10;
            return this;
        }
    }

    /* JADX INFO: compiled from: SegmentDownloader.java */
    private static final class c implements h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u.a f52580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f52581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f52582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f52583d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f52584e;

        public c(u.a aVar, long j10, int i10, long j11, int i11) {
            this.f52580a = aVar;
            this.f52581b = j10;
            this.f52582c = i10;
            this.f52583d = j11;
            this.f52584e = i11;
        }

        private float b() {
            long j10 = this.f52581b;
            if (j10 != -1 && j10 != 0) {
                return r1.Y1(this.f52583d, j10);
            }
            int i10 = this.f52582c;
            if (i10 != 0) {
                return r1.Y1(this.f52584e, i10);
            }
            return -1.0f;
        }

        @Override // androidx.media3.datasource.cache.h.a
        public void a(long j10, long j11, long j12) {
            long j13 = this.f52583d + j12;
            this.f52583d = j13;
            this.f52580a.a(this.f52581b, j13, b());
        }

        public void c() {
            this.f52584e++;
            this.f52580a.a(this.f52581b, this.f52583d, b());
        }
    }

    /* JADX INFO: compiled from: SegmentDownloader.java */
    protected static class d implements Comparable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f52585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.datasource.v f52586b;

        public d(long j10, androidx.media3.datasource.v vVar) {
            this.f52585a = j10;
            this.f52586b = vVar;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return Long.compare(this.f52585a, dVar.f52585a);
        }
    }

    /* JADX INFO: compiled from: SegmentDownloader.java */
    private static final class e extends u0<Void, IOException> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f52587h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.media3.datasource.cache.a f52588i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        private final c f52589j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final byte[] f52590k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final androidx.media3.datasource.cache.h f52591l;

        public e(d dVar, androidx.media3.datasource.cache.a aVar, @q0 c cVar, byte[] bArr) {
            this.f52587h = dVar;
            this.f52588i = aVar;
            this.f52589j = cVar;
            this.f52590k = bArr;
            this.f52591l = new androidx.media3.datasource.cache.h(aVar, dVar.f52586b, bArr, cVar);
        }

        @Override // androidx.media3.common.util.u0
        protected void c() {
            this.f52591l.b();
        }

        @Override // androidx.media3.common.util.u0
        protected /* bridge */ /* synthetic */ Void d() throws Exception {
            f();
            return null;
        }

        protected Void f() throws IOException {
            this.f52591l.a();
            c cVar = this.f52589j;
            if (cVar == null) {
                return null;
            }
            cVar.c();
            return null;
        }
    }

    protected b0(z0 z0Var, p.a<M> aVar, a.d dVar, Executor executor, long j10) {
        this(z0Var, aVar, dVar, executor, j10, 0L, -9223372036854775807L);
    }

    public static /* synthetic */ u0 b(b0 b0Var, androidx.media3.datasource.o oVar, androidx.media3.datasource.v vVar) {
        b0Var.getClass();
        return new a(oVar, vVar);
    }

    private <T> void d(u0<T, ?> u0Var) throws InterruptedException {
        synchronized (this.f52569l) {
            try {
                if (this.f52570m) {
                    throw new InterruptedException();
                }
                this.f52569l.add(u0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean e(androidx.media3.datasource.v vVar, androidx.media3.datasource.v vVar2) {
        if (!vVar.f50129a.equals(vVar2.f50129a)) {
            return false;
        }
        long j10 = vVar.f50136h;
        return j10 != -1 && vVar.f50135g + j10 == vVar2.f50135g && Objects.equals(vVar.f50137i, vVar2.f50137i) && vVar.f50138j == vVar2.f50138j && vVar.f50131c == vVar2.f50131c && vVar.f50133e.equals(vVar2.f50133e);
    }

    protected static androidx.media3.datasource.v g(Uri uri) {
        v.b bVar = new v.b();
        bVar.j(uri);
        bVar.c(1);
        return bVar.a();
    }

    private static void j(List<d> list, androidx.media3.datasource.cache.f fVar, long j10) {
        HashMap map = new HashMap();
        int i10 = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            d dVar = list.get(i11);
            String strB = fVar.b(dVar.f52586b);
            Integer num = (Integer) map.get(strB);
            d dVar2 = num == null ? null : list.get(num.intValue());
            if (dVar2 == null || dVar.f52585a > dVar2.f52585a + j10 || !e(dVar2.f52586b, dVar.f52586b)) {
                map.put(strB, Integer.valueOf(i10));
                list.set(i10, dVar);
                i10++;
            } else {
                long j11 = dVar.f52586b.f50136h;
                androidx.media3.datasource.v vVarF = dVar2.f52586b.f(0L, j11 != -1 ? dVar2.f52586b.f50136h + j11 : -1L);
                num.getClass();
                list.set(num.intValue(), new d(dVar2.f52585a, vVarF));
            }
        }
        r1.h2(list, i10, list.size());
    }

    private void k(int i10) {
        synchronized (this.f52569l) {
            this.f52569l.remove(i10);
        }
    }

    private void l(u0<?, ?> u0Var) {
        synchronized (this.f52569l) {
            this.f52569l.remove(u0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    @Override // androidx.media3.exoplayer.offline.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(@q0 u.a aVar) throws Throwable {
        androidx.media3.datasource.cache.a aVarD;
        byte[] bArr;
        long j10;
        long j11;
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayDeque arrayDeque2 = new ArrayDeque();
        PriorityTaskManager priorityTaskManager = this.f52566i;
        if (priorityTaskManager != null) {
            priorityTaskManager.a(-4000);
        }
        boolean z10 = true;
        try {
            androidx.media3.datasource.cache.a aVarD2 = this.f52563f.d();
            w wVarH = h(aVarD2, this.f52560c, false);
            if (!this.f52562e.isEmpty()) {
                wVarH = (w) wVarH.a(this.f52562e);
            }
            List<d> listI = i(aVarD2, wVarH, false);
            Collections.sort(listI);
            j(listI, this.f52565h, this.f52568k);
            ArrayList arrayList = (ArrayList) listI;
            int size = arrayList.size();
            int size2 = arrayList.size() - 1;
            int i10 = 0;
            long j12 = 0;
            long j13 = 0;
            while (size2 >= 0) {
                try {
                    androidx.media3.datasource.v vVar = ((d) arrayList.get(size2)).f52586b;
                    String strB = this.f52565h.b(vVar);
                    boolean z11 = z10;
                    long j14 = vVar.f50136h;
                    if (j14 == -1) {
                        j10 = j14;
                        long jE = androidx.media3.datasource.cache.l.e(this.f52564g.b(strB));
                        if (jE != -1) {
                            j11 = jE - vVar.f50135g;
                        }
                        long j15 = this.f52564g.j(strB, vVar.f50135g, j11);
                        j12 += j15;
                        if (j11 == -1) {
                            if (j11 == j15) {
                                i10++;
                                arrayList.remove(size2);
                            }
                            if (j13 != -1) {
                                j13 += j11;
                            }
                        } else {
                            j13 = -1;
                        }
                        size2--;
                        z10 = z11;
                    } else {
                        j10 = j14;
                    }
                    j11 = j10;
                    long j152 = this.f52564g.j(strB, vVar.f50135g, j11);
                    j12 += j152;
                    if (j11 == -1) {
                    }
                    size2--;
                    z10 = z11;
                } catch (Throwable th) {
                    th = th;
                    for (int i11 = 0; i11 < this.f52569l.size(); i11++) {
                        this.f52569l.get(i11).cancel(true);
                    }
                    for (int size3 = this.f52569l.size() - 1; size3 >= 0; size3--) {
                        this.f52569l.get(size3).a();
                        k(size3);
                    }
                    PriorityTaskManager priorityTaskManager2 = this.f52566i;
                    if (priorityTaskManager2 != null) {
                        priorityTaskManager2.e(-4000);
                    }
                    throw th;
                }
            }
            boolean z12 = z10;
            c cVar = aVar != null ? new c(aVar, j13, size, j12, i10) : null;
            arrayDeque.addAll(listI);
            while (!this.f52570m && !arrayDeque.isEmpty()) {
                PriorityTaskManager priorityTaskManager3 = this.f52566i;
                if (priorityTaskManager3 != null) {
                    priorityTaskManager3.b(-4000);
                }
                if (arrayDeque2.isEmpty()) {
                    aVarD = this.f52563f.d();
                    bArr = new byte[131072];
                } else {
                    e eVar = (e) arrayDeque2.removeFirst();
                    aVarD = eVar.f52588i;
                    bArr = eVar.f52590k;
                }
                e eVar2 = new e((d) arrayDeque.removeFirst(), aVarD, cVar, bArr);
                d(eVar2);
                this.f52567j.execute(eVar2);
                for (int size4 = this.f52569l.size() - 1; size4 >= 0; size4--) {
                    e eVar3 = (e) this.f52569l.get(size4);
                    if (arrayDeque.isEmpty() || eVar3.isDone()) {
                        try {
                            eVar3.get();
                            k(size4);
                            arrayDeque2.addLast(eVar3);
                        } catch (ExecutionException e10) {
                            Throwable cause = e10.getCause();
                            cause.getClass();
                            if (!(cause instanceof PriorityTaskManager.PriorityTooLowException)) {
                                if (!(cause instanceof IOException)) {
                                    throw cause;
                                }
                                throw ((IOException) cause);
                            }
                            arrayDeque.addFirst(eVar3.f52587h);
                            k(size4);
                            arrayDeque2.addLast(eVar3);
                        }
                    }
                }
                eVar2.b();
            }
            for (int i12 = 0; i12 < this.f52569l.size(); i12++) {
                this.f52569l.get(i12).cancel(z12);
            }
            for (int size5 = this.f52569l.size() - (z12 ? 1 : 0); size5 >= 0; size5--) {
                this.f52569l.get(size5).a();
                k(size5);
            }
            PriorityTaskManager priorityTaskManager4 = this.f52566i;
            if (priorityTaskManager4 != null) {
                priorityTaskManager4.e(-4000);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // androidx.media3.exoplayer.offline.u
    public void cancel() {
        synchronized (this.f52569l) {
            try {
                this.f52570m = true;
                for (int i10 = 0; i10 < this.f52569l.size(); i10++) {
                    this.f52569l.get(i10).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final <T> T f(s0<u0<T, ?>> s0Var, boolean z10) throws Throwable {
        if (z10) {
            u0<T, ?> u0Var = s0Var.get();
            u0Var.run();
            try {
                return (T) u0Var.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                r1.x2(e10);
                throw null;
            }
        }
        while (!this.f52570m) {
            PriorityTaskManager priorityTaskManager = this.f52566i;
            if (priorityTaskManager != null) {
                priorityTaskManager.b(-4000);
            }
            u0<T, ?> u0Var2 = s0Var.get();
            d(u0Var2);
            this.f52567j.execute(u0Var2);
            try {
                return (T) u0Var2.get();
            } catch (ExecutionException e11) {
                Throwable cause2 = e11.getCause();
                cause2.getClass();
                if (!(cause2 instanceof PriorityTaskManager.PriorityTooLowException)) {
                    if (cause2 instanceof IOException) {
                        throw ((IOException) cause2);
                    }
                    r1.x2(e11);
                    throw null;
                }
            } finally {
                u0Var2.a();
                l(u0Var2);
            }
        }
        throw new InterruptedException();
    }

    protected final M h(final androidx.media3.datasource.o oVar, final androidx.media3.datasource.v vVar, boolean z10) throws InterruptedException, IOException {
        return (M) f(new s0() { // from class: androidx.media3.exoplayer.offline.a0
            @Override // com.google.common.base.s0
            public final Object get() {
                return b0.b(this.f52550a, oVar, vVar);
            }
        }, z10);
    }

    protected abstract List<d> i(androidx.media3.datasource.o oVar, M m10, boolean z10) throws InterruptedException, IOException;

    @Override // androidx.media3.exoplayer.offline.u
    public final void remove() {
        androidx.media3.datasource.cache.a aVarE = this.f52563f.e();
        try {
            try {
                List<d> listI = i(aVarE, h(aVarE, this.f52560c, true), true);
                int i10 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) listI;
                    if (i10 >= arrayList.size()) {
                        return;
                    }
                    this.f52564g.g(this.f52565h.b(((d) arrayList.get(i10)).f52586b));
                    i10++;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            this.f52564g.g(this.f52565h.b(this.f52560c));
        }
    }

    public b0(z0 z0Var, p.a<M> aVar, a.d dVar, Executor executor, long j10, long j11, long j12) {
        z0Var.f49337b.getClass();
        this.f52560c = g(z0Var.f49337b.f49438a);
        this.f52561d = aVar;
        this.f52562e = new ArrayList<>(z0Var.f49337b.f49442e);
        this.f52563f = dVar;
        this.f52567j = executor;
        this.f52558a = j11;
        this.f52559b = j12;
        Cache cacheG = dVar.g();
        cacheG.getClass();
        this.f52564g = cacheG;
        this.f52565h = dVar.h();
        this.f52566i = dVar.i();
        this.f52569l = new ArrayList<>();
        this.f52568k = r1.N1(j10);
    }
}