package com.squareup.okhttp.internal.framed;

import com.squareup.okhttp.internal.framed.b;
import com.squareup.okhttp.x;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import okio.m0;

/* JADX INFO: compiled from: FramedConnection.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final ExecutorService f94787x = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.squareup.okhttp.internal.j.u("OkHttp FramedConnection", true));

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f94788y = 16777216;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final /* synthetic */ boolean f94789z = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final x f94790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f94791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f94792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, com.squareup.okhttp.internal.framed.e> f94793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f94794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f94795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f94796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f94797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f94798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExecutorService f94799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<Integer, l> f94800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final m f94801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f94802m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    long f94803n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f94804o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    n f94805p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final n f94806q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f94807r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final p f94808s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Socket f94809t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final com.squareup.okhttp.internal.framed.c f94810u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final j f94811v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Set<Integer> f94812w;

    /* JADX INFO: compiled from: FramedConnection.java */
    class a extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f94813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.squareup.okhttp.internal.framed.a f94814c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Object[] objArr, int i10, com.squareup.okhttp.internal.framed.a aVar) {
            super(str, objArr);
            this.f94813b = i10;
            this.f94814c = aVar;
        }

        @Override // com.squareup.okhttp.internal.f
        public void a() {
            try {
                d.this.w0(this.f94813b, this.f94814c);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    class b extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f94816b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f94817c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Object[] objArr, int i10, long j10) {
            super(str, objArr);
            this.f94816b = i10;
            this.f94817c = j10;
        }

        @Override // com.squareup.okhttp.internal.f
        public void a() {
            try {
                d.this.f94810u.q(this.f94816b, this.f94817c);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    class c extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f94819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f94820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f94821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l f94822e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Object[] objArr, boolean z10, int i10, int i11, l lVar) {
            super(str, objArr);
            this.f94819b = z10;
            this.f94820c = i10;
            this.f94821d = i11;
            this.f94822e = lVar;
        }

        @Override // com.squareup.okhttp.internal.f
        public void a() {
            try {
                d.this.q0(this.f94819b, this.f94820c, this.f94821d, this.f94822e);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.squareup.okhttp.internal.framed.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FramedConnection.java */
    class C1035d extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f94824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f94825c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C1035d(String str, Object[] objArr, int i10, List list) {
            super(str, objArr);
            this.f94824b = i10;
            this.f94825c = list;
        }

        @Override // com.squareup.okhttp.internal.f
        public void a() {
            d.this.f94801l.getClass();
            try {
                d.this.f94810u.B(this.f94824b, com.squareup.okhttp.internal.framed.a.CANCEL);
                synchronized (d.this) {
                    d.this.f94812w.remove(Integer.valueOf(this.f94824b));
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    class e extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f94827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f94828c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f94829d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, Object[] objArr, int i10, List list, boolean z10) {
            super(str, objArr);
            this.f94827b = i10;
            this.f94828c = list;
            this.f94829d = z10;
        }

        @Override // com.squareup.okhttp.internal.f
        public void a() {
            d.this.f94801l.getClass();
            try {
                d.this.f94810u.B(this.f94827b, com.squareup.okhttp.internal.framed.a.CANCEL);
                synchronized (d.this) {
                    d.this.f94812w.remove(Integer.valueOf(this.f94827b));
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    class f extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f94831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ okio.l f94832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f94833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f94834e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, Object[] objArr, int i10, okio.l lVar, int i11, boolean z10) {
            super(str, objArr);
            this.f94831b = i10;
            this.f94832c = lVar;
            this.f94833d = i11;
            this.f94834e = z10;
        }

        @Override // com.squareup.okhttp.internal.f
        public void a() {
            try {
                d.this.f94801l.c(this.f94831b, this.f94832c, this.f94833d, this.f94834e);
                d.this.f94810u.B(this.f94831b, com.squareup.okhttp.internal.framed.a.CANCEL);
                synchronized (d.this) {
                    d.this.f94812w.remove(Integer.valueOf(this.f94831b));
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    class g extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f94836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.squareup.okhttp.internal.framed.a f94837c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Object[] objArr, int i10, com.squareup.okhttp.internal.framed.a aVar) {
            super(str, objArr);
            this.f94836b = i10;
            this.f94837c = aVar;
        }

        @Override // com.squareup.okhttp.internal.f
        public void a() {
            d.this.f94801l.getClass();
            synchronized (d.this) {
                d.this.f94812w.remove(Integer.valueOf(this.f94836b));
            }
        }
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Socket f94839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f94840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private okio.n f94841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private okio.m f94842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private i f94843e = i.f94847a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private x f94844f = x.SPDY_3;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private m f94845g = m.f94961a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f94846h;

        public h(boolean z10) throws IOException {
            this.f94846h = z10;
        }

        public d i() throws IOException {
            return new d(this, null);
        }

        public h j(i iVar) {
            this.f94843e = iVar;
            return this;
        }

        public h k(x xVar) {
            this.f94844f = xVar;
            return this;
        }

        public h l(m mVar) {
            this.f94845g = mVar;
            return this;
        }

        public h m(Socket socket) throws IOException {
            return n(socket, ((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), m0.e(m0.v(socket)), m0.d(m0.q(socket)));
        }

        public h n(Socket socket, String str, okio.n nVar, okio.m mVar) {
            this.f94839a = socket;
            this.f94840b = str;
            this.f94841c = nVar;
            this.f94842d = mVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    public static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f94847a = new a();

        /* JADX INFO: compiled from: FramedConnection.java */
        static class a extends i {
            a() {
            }

            @Override // com.squareup.okhttp.internal.framed.d.i
            public void b(com.squareup.okhttp.internal.framed.e eVar) throws IOException {
                eVar.l(com.squareup.okhttp.internal.framed.a.REFUSED_STREAM);
            }
        }

        public void a(d dVar) {
        }

        public abstract void b(com.squareup.okhttp.internal.framed.e eVar) throws IOException;
    }

    /* JADX INFO: compiled from: FramedConnection.java */
    class j extends com.squareup.okhttp.internal.f implements b.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.squareup.okhttp.internal.framed.b f94848b;

        /* JADX INFO: compiled from: FramedConnection.java */
        class a extends com.squareup.okhttp.internal.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.squareup.okhttp.internal.framed.e f94850b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String str, Object[] objArr, com.squareup.okhttp.internal.framed.e eVar) {
                super(str, objArr);
                this.f94850b = eVar;
            }

            @Override // com.squareup.okhttp.internal.f
            public void a() {
                try {
                    d.this.f94792c.b(this.f94850b);
                } catch (IOException e10) {
                    com.squareup.okhttp.internal.d.f94784a.log(Level.INFO, "FramedConnection.Listener failure for " + d.this.f94794e, (Throwable) e10);
                    try {
                        this.f94850b.l(com.squareup.okhttp.internal.framed.a.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        /* JADX INFO: compiled from: FramedConnection.java */
        class b extends com.squareup.okhttp.internal.f {
            b(String str, Object... objArr) {
                super(str, objArr);
            }

            @Override // com.squareup.okhttp.internal.f
            public void a() {
                i iVar = d.this.f94792c;
                d dVar = d.this;
                iVar.getClass();
            }
        }

        /* JADX INFO: compiled from: FramedConnection.java */
        class c extends com.squareup.okhttp.internal.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f94853b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, Object[] objArr, n nVar) {
                super(str, objArr);
                this.f94853b = nVar;
            }

            @Override // com.squareup.okhttp.internal.f
            public void a() {
                try {
                    d.this.f94810u.g2(this.f94853b);
                } catch (IOException unused) {
                }
            }
        }

        /* synthetic */ j(d dVar, com.squareup.okhttp.internal.framed.b bVar, a aVar) {
            this(bVar);
        }

        private void b(n nVar) {
            d.f94787x.execute(new c("OkHttp %s ACK Settings", new Object[]{d.this.f94794e}, nVar));
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void B(int i10, com.squareup.okhttp.internal.framed.a aVar) {
            if (d.this.f0(i10)) {
                d.this.d0(i10, aVar);
                return;
            }
            com.squareup.okhttp.internal.framed.e eVarK0 = d.this.k0(i10);
            if (eVarK0 != null) {
                eVarK0.B(aVar);
            }
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void C(int i10, String str, okio.o oVar, String str2, int i11, long j10) {
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void D() {
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void E(boolean z10, int i10, okio.n nVar, int i11) throws IOException {
            if (d.this.f0(i10)) {
                d.this.a0(i10, nVar, i11, z10);
                return;
            }
            com.squareup.okhttp.internal.framed.e eVarP = d.this.P(i10);
            if (eVarP == null) {
                d.this.E0(i10, com.squareup.okhttp.internal.framed.a.INVALID_STREAM);
                nVar.skip(i11);
            } else {
                eVarP.y(nVar, i11);
                if (z10) {
                    eVarP.z();
                }
            }
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void F(int i10, int i11, int i12, boolean z10) {
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void G(boolean z10, boolean z11, int i10, int i11, List<com.squareup.okhttp.internal.framed.f> list, com.squareup.okhttp.internal.framed.g gVar) {
            if (d.this.f0(i10)) {
                d.this.b0(i10, list, z11);
                return;
            }
            synchronized (d.this) {
                try {
                    if (d.this.f94797h) {
                        return;
                    }
                    com.squareup.okhttp.internal.framed.e eVarP = d.this.P(i10);
                    if (eVarP != null) {
                        if (gVar.d()) {
                            eVarP.n(com.squareup.okhttp.internal.framed.a.PROTOCOL_ERROR);
                            d.this.k0(i10);
                            return;
                        } else {
                            eVarP.A(list, gVar);
                            if (z11) {
                                eVarP.z();
                                return;
                            }
                            return;
                        }
                    }
                    if (gVar.c()) {
                        d.this.E0(i10, com.squareup.okhttp.internal.framed.a.INVALID_STREAM);
                        return;
                    }
                    if (i10 <= d.this.f94795f) {
                        return;
                    }
                    if (i10 % 2 == d.this.f94796g % 2) {
                        return;
                    }
                    com.squareup.okhttp.internal.framed.e eVar = new com.squareup.okhttp.internal.framed.e(i10, d.this, z10, z11, list);
                    d.this.f94795f = i10;
                    d.this.f94793d.put(Integer.valueOf(i10), eVar);
                    d.f94787x.execute(new a("OkHttp %s stream %d", new Object[]{d.this.f94794e, Integer.valueOf(i10)}, eVar));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void I(boolean z10, n nVar) {
            com.squareup.okhttp.internal.framed.e[] eVarArr;
            long j10;
            synchronized (d.this) {
                try {
                    int iJ = d.this.f94806q.j(65536);
                    if (z10) {
                        d.this.f94806q.a();
                    }
                    d.this.f94806q.s(nVar);
                    if (d.this.f94790a == x.HTTP_2) {
                        b(nVar);
                    }
                    int iJ2 = d.this.f94806q.j(65536);
                    eVarArr = null;
                    if (iJ2 == -1 || iJ2 == iJ) {
                        j10 = 0;
                    } else {
                        j10 = iJ2 - iJ;
                        if (!d.this.f94807r) {
                            d.this.H(j10);
                            d.this.f94807r = true;
                        }
                        if (!d.this.f94793d.isEmpty()) {
                            eVarArr = (com.squareup.okhttp.internal.framed.e[]) d.this.f94793d.values().toArray(new com.squareup.okhttp.internal.framed.e[d.this.f94793d.size()]);
                        }
                    }
                    d.f94787x.execute(new b("OkHttp %s settings", d.this.f94794e));
                } finally {
                }
            }
            if (eVarArr == null || j10 == 0) {
                return;
            }
            for (com.squareup.okhttp.internal.framed.e eVar : eVarArr) {
                synchronized (eVar) {
                    eVar.i(j10);
                }
            }
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void J(int i10, com.squareup.okhttp.internal.framed.a aVar, okio.o oVar) {
            com.squareup.okhttp.internal.framed.e[] eVarArr;
            oVar.s();
            synchronized (d.this) {
                eVarArr = (com.squareup.okhttp.internal.framed.e[]) d.this.f94793d.values().toArray(new com.squareup.okhttp.internal.framed.e[d.this.f94793d.size()]);
                d.this.f94797h = true;
            }
            for (com.squareup.okhttp.internal.framed.e eVar : eVarArr) {
                if (eVar.q() > i10 && eVar.v()) {
                    eVar.B(com.squareup.okhttp.internal.framed.a.REFUSED_STREAM);
                    d.this.k0(eVar.q());
                }
            }
        }

        @Override // com.squareup.okhttp.internal.f
        protected void a() throws Throwable {
            com.squareup.okhttp.internal.framed.a aVar;
            com.squareup.okhttp.internal.framed.a aVar2;
            com.squareup.okhttp.internal.framed.a aVar3 = com.squareup.okhttp.internal.framed.a.INTERNAL_ERROR;
            try {
                try {
                    if (!d.this.f94791b) {
                        this.f94848b.e1();
                    }
                    while (this.f94848b.X0(this)) {
                    }
                    aVar2 = com.squareup.okhttp.internal.framed.a.NO_ERROR;
                    try {
                        try {
                            d.this.K(aVar2, com.squareup.okhttp.internal.framed.a.CANCEL);
                        } catch (IOException unused) {
                            com.squareup.okhttp.internal.framed.a aVar4 = com.squareup.okhttp.internal.framed.a.PROTOCOL_ERROR;
                            d.this.K(aVar4, aVar4);
                        }
                    } catch (Throwable th) {
                        aVar = aVar2;
                        th = th;
                        try {
                            d.this.K(aVar, aVar3);
                        } catch (IOException unused2) {
                        }
                        com.squareup.okhttp.internal.j.c(this.f94848b);
                        throw th;
                    }
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
                aVar2 = aVar3;
            } catch (Throwable th2) {
                th = th2;
                aVar = aVar3;
                d.this.K(aVar, aVar3);
                com.squareup.okhttp.internal.j.c(this.f94848b);
                throw th;
            }
            com.squareup.okhttp.internal.j.c(this.f94848b);
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void j(int i10, int i11, List<com.squareup.okhttp.internal.framed.f> list) throws Throwable {
            d.this.c0(i11, list);
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void l(boolean z10, int i10, int i11) {
            if (!z10) {
                d.this.t0(true, i10, i11, null);
                return;
            }
            l lVarG0 = d.this.g0(i10);
            if (lVarG0 != null) {
                lVarG0.b();
            }
        }

        @Override // com.squareup.okhttp.internal.framed.b.a
        public void q(int i10, long j10) {
            if (i10 == 0) {
                synchronized (d.this) {
                    d dVar = d.this;
                    dVar.f94804o += j10;
                    dVar.notifyAll();
                }
                return;
            }
            com.squareup.okhttp.internal.framed.e eVarP = d.this.P(i10);
            if (eVarP != null) {
                synchronized (eVarP) {
                    eVarP.i(j10);
                }
            }
        }

        private j(com.squareup.okhttp.internal.framed.b bVar) {
            super("OkHttp %s", d.this.f94794e);
            this.f94848b = bVar;
        }
    }

    /* synthetic */ d(h hVar, a aVar) throws IOException {
        this(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(com.squareup.okhttp.internal.framed.a aVar, com.squareup.okhttp.internal.framed.a aVar2) throws IOException {
        int i10;
        com.squareup.okhttp.internal.framed.e[] eVarArr;
        l[] lVarArr = null;
        try {
            o0(aVar);
            e = null;
        } catch (IOException e10) {
            e = e10;
        }
        synchronized (this) {
            try {
                if (this.f94793d.isEmpty()) {
                    eVarArr = null;
                } else {
                    eVarArr = (com.squareup.okhttp.internal.framed.e[]) this.f94793d.values().toArray(new com.squareup.okhttp.internal.framed.e[this.f94793d.size()]);
                    this.f94793d.clear();
                    m0(false);
                }
                Map<Integer, l> map = this.f94800k;
                if (map != null) {
                    l[] lVarArr2 = (l[]) map.values().toArray(new l[this.f94800k.size()]);
                    this.f94800k = null;
                    lVarArr = lVarArr2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eVarArr != null) {
            for (com.squareup.okhttp.internal.framed.e eVar : eVarArr) {
                try {
                    eVar.l(aVar2);
                } catch (IOException e11) {
                    if (e != null) {
                        e = e11;
                    }
                }
            }
        }
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                lVar.a();
            }
        }
        try {
            this.f94810u.close();
        } catch (IOException e12) {
            if (e == null) {
                e = e12;
            }
        }
        try {
            this.f94809t.close();
        } catch (IOException e13) {
            e = e13;
        }
        if (e != null) {
            throw e;
        }
    }

    private com.squareup.okhttp.internal.framed.e T(int i10, List<com.squareup.okhttp.internal.framed.f> list, boolean z10, boolean z11) throws Throwable {
        boolean z12 = !z10;
        boolean z13 = !z11;
        synchronized (this.f94810u) {
            try {
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                synchronized (this) {
                    try {
                        if (this.f94797h) {
                            throw new IOException("shutdown");
                        }
                        int i11 = this.f94796g;
                        this.f94796g = i11 + 2;
                        try {
                            com.squareup.okhttp.internal.framed.e eVar = new com.squareup.okhttp.internal.framed.e(i11, this, z12, z13, list);
                            if (eVar.w()) {
                                this.f94793d.put(Integer.valueOf(i11), eVar);
                                m0(false);
                            }
                            if (i10 == 0) {
                                this.f94810u.K4(z12, z13, i11, i10, list);
                            } else {
                                if (this.f94791b) {
                                    throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                }
                                this.f94810u.j(i10, i11, list);
                            }
                            if (!z10) {
                                this.f94810u.flush();
                            }
                            return eVar;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(int i10, okio.n nVar, int i11, boolean z10) throws IOException {
        okio.l lVar = new okio.l();
        long j10 = i11;
        nVar.M3(j10);
        nVar.D4(lVar, j10);
        if (lVar.size() == j10) {
            this.f94799j.execute(new f("OkHttp %s Push Data[%s]", new Object[]{this.f94794e, Integer.valueOf(i10)}, i10, lVar, i11, z10));
            return;
        }
        throw new IOException(lVar.size() + " != " + i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(int i10, List<com.squareup.okhttp.internal.framed.f> list, boolean z10) {
        this.f94799j.execute(new e("OkHttp %s Push Headers[%s]", new Object[]{this.f94794e, Integer.valueOf(i10)}, i10, list, z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:19:0x0041
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public void c0(int r8, java.util.List<com.squareup.okhttp.internal.framed.f> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            monitor-enter(r7)
            java.util.Set<java.lang.Integer> r0 = r7.f94812w     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L3c
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> L3c
            if (r0 == 0) goto L18
            com.squareup.okhttp.internal.framed.a r9 = com.squareup.okhttp.internal.framed.a.PROTOCOL_ERROR     // Catch: java.lang.Throwable -> L14
            r7.E0(r8, r9)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L14
            return
        L14:
            r0 = move-exception
            r8 = r0
            r2 = r7
            goto L3f
        L18:
            java.util.Set<java.lang.Integer> r0 = r7.f94812w     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L3c
            r0.add(r1)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.ExecutorService r0 = r7.f94799j
            com.squareup.okhttp.internal.framed.d$d r1 = new com.squareup.okhttp.internal.framed.d$d
            java.lang.String r3 = "OkHttp %s Push Request[%s]"
            java.lang.String r2 = r7.f94794e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r4 = new java.lang.Object[]{r2, r4}
            r2 = r7
            r5 = r8
            r6 = r9
            r1.<init>(r3, r4, r5, r6)
            r0.execute(r1)
            return
        L3c:
            r0 = move-exception
            r2 = r7
        L3e:
            r8 = r0
        L3f:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L41
            throw r8
        L41:
            r0 = move-exception
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.framed.d.c0(int, java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(int i10, com.squareup.okhttp.internal.framed.a aVar) {
        this.f94799j.execute(new g("OkHttp %s Push Reset[%s]", new Object[]{this.f94794e, Integer.valueOf(i10)}, i10, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f0(int i10) {
        return this.f94790a == x.HTTP_2 && i10 != 0 && (i10 & 1) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized l g0(int i10) {
        Map<Integer, l> map;
        map = this.f94800k;
        return map != null ? map.remove(Integer.valueOf(i10)) : null;
    }

    private synchronized void m0(boolean z10) {
        long jNanoTime;
        if (z10) {
            try {
                jNanoTime = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            jNanoTime = Long.MAX_VALUE;
        }
        this.f94798i = jNanoTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0(boolean z10, int i10, int i11, l lVar) throws IOException {
        synchronized (this.f94810u) {
            if (lVar != null) {
                try {
                    lVar.e();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f94810u.l(z10, i10, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(boolean z10, int i10, int i11, l lVar) {
        f94787x.execute(new c("OkHttp %s ping %08x%08x", new Object[]{this.f94794e, Integer.valueOf(i10), Integer.valueOf(i11)}, z10, i10, i11, lVar));
    }

    void E0(int i10, com.squareup.okhttp.internal.framed.a aVar) {
        f94787x.submit(new a("OkHttp %s stream %d", new Object[]{this.f94794e, Integer.valueOf(i10)}, i10, aVar));
    }

    void H(long j10) {
        this.f94804o += j10;
        if (j10 > 0) {
            notifyAll();
        }
    }

    void H0(int i10, long j10) {
        f94787x.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.f94794e, Integer.valueOf(i10)}, i10, j10));
    }

    public synchronized long L() {
        return this.f94798i;
    }

    public x N() {
        return this.f94790a;
    }

    synchronized com.squareup.okhttp.internal.framed.e P(int i10) {
        return this.f94793d.get(Integer.valueOf(i10));
    }

    public synchronized boolean Q() {
        return this.f94798i != Long.MAX_VALUE;
    }

    public synchronized int R() {
        return this.f94806q.k(Integer.MAX_VALUE);
    }

    public com.squareup.okhttp.internal.framed.e V(List<com.squareup.okhttp.internal.framed.f> list, boolean z10, boolean z11) throws IOException {
        return T(0, list, z10, z11);
    }

    public synchronized int W() {
        return this.f94793d.size();
    }

    public l Z() throws IOException {
        int i10;
        l lVar = new l();
        synchronized (this) {
            try {
                if (this.f94797h) {
                    throw new IOException("shutdown");
                }
                i10 = this.f94802m;
                this.f94802m = i10 + 2;
                if (this.f94800k == null) {
                    this.f94800k = new HashMap();
                }
                this.f94800k.put(Integer.valueOf(i10), lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        q0(false, i10, 1330343787, lVar);
        return lVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        K(com.squareup.okhttp.internal.framed.a.NO_ERROR, com.squareup.okhttp.internal.framed.a.CANCEL);
    }

    public com.squareup.okhttp.internal.framed.e e0(int i10, List<com.squareup.okhttp.internal.framed.f> list, boolean z10) throws IOException {
        if (this.f94791b) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        if (this.f94790a == x.HTTP_2) {
            return T(i10, list, z10, false);
        }
        throw new IllegalStateException("protocol != HTTP_2");
    }

    public void flush() throws IOException {
        this.f94810u.flush();
    }

    synchronized com.squareup.okhttp.internal.framed.e k0(int i10) {
        com.squareup.okhttp.internal.framed.e eVarRemove;
        try {
            eVarRemove = this.f94793d.remove(Integer.valueOf(i10));
            if (eVarRemove != null && this.f94793d.isEmpty()) {
                m0(true);
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
        return eVarRemove;
    }

    public void l0() throws IOException {
        this.f94810u.L0();
        this.f94810u.B2(this.f94805p);
        if (this.f94805p.j(65536) != 65536) {
            this.f94810u.q(0, r0 - 65536);
        }
    }

    public void n0(n nVar) throws IOException {
        synchronized (this.f94810u) {
            synchronized (this) {
                if (this.f94797h) {
                    throw new IOException("shutdown");
                }
                this.f94805p.s(nVar);
                this.f94810u.B2(nVar);
            }
        }
    }

    public void o0(com.squareup.okhttp.internal.framed.a aVar) throws IOException {
        synchronized (this.f94810u) {
            synchronized (this) {
                if (this.f94797h) {
                    return;
                }
                this.f94797h = true;
                this.f94810u.F0(this.f94795f, aVar, com.squareup.okhttp.internal.j.f95170a);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f94810u.J3());
        r6 = r2;
        r8.f94804o -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p0(int i10, boolean z10, okio.l lVar, long j10) throws IOException {
        int iMin;
        long j11;
        if (j10 == 0) {
            this.f94810u.S2(z10, i10, lVar, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j12 = this.f94804o;
                            if (j12 > 0) {
                                break;
                            } else {
                                if (!this.f94793d.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j10 -= j11;
            this.f94810u.S2(z10 && j10 == 0, i10, lVar, iMin);
        }
    }

    void v0(int i10, boolean z10, List<com.squareup.okhttp.internal.framed.f> list) throws IOException {
        this.f94810u.z2(z10, i10, list);
    }

    void w0(int i10, com.squareup.okhttp.internal.framed.a aVar) throws IOException {
        this.f94810u.B(i10, aVar);
    }

    private d(h hVar) throws IOException {
        this.f94793d = new HashMap();
        this.f94798i = System.nanoTime();
        this.f94803n = 0L;
        this.f94805p = new n();
        n nVar = new n();
        this.f94806q = nVar;
        this.f94807r = false;
        this.f94812w = new LinkedHashSet();
        x xVar = hVar.f94844f;
        this.f94790a = xVar;
        this.f94801l = hVar.f94845g;
        boolean z10 = hVar.f94846h;
        this.f94791b = z10;
        this.f94792c = hVar.f94843e;
        this.f94796g = hVar.f94846h ? 1 : 2;
        if (hVar.f94846h && xVar == x.HTTP_2) {
            this.f94796g += 2;
        }
        this.f94802m = hVar.f94846h ? 1 : 2;
        if (hVar.f94846h) {
            this.f94805p.u(7, 0, 16777216);
        }
        String str = hVar.f94840b;
        this.f94794e = str;
        a aVar = null;
        if (xVar == x.HTTP_2) {
            this.f94808s = new com.squareup.okhttp.internal.framed.i();
            this.f94799j = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.squareup.okhttp.internal.j.u(String.format("OkHttp %s Push Observer", str), true));
            nVar.u(7, 0, 65535);
            nVar.u(5, 0, 16384);
        } else {
            if (xVar != x.SPDY_3) {
                throw new AssertionError(xVar);
            }
            this.f94808s = new o();
            this.f94799j = null;
        }
        this.f94804o = nVar.j(65536);
        this.f94809t = hVar.f94839a;
        this.f94810u = this.f94808s.b(hVar.f94842d, z10);
        j jVar = new j(this, this.f94808s.a(hVar.f94841c, z10), aVar);
        this.f94811v = jVar;
        new Thread(jVar).start();
    }
}