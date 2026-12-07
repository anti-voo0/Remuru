package okhttp3.internal.cache;

import gc.f;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.internal.cache.c;
import okhttp3.internal.http.h;
import okhttp3.r;
import okhttp3.u;
import okhttp3.w;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.m0;
import okio.n;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CacheInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/cache/a;", "Lokhttp3/w;", "Lokhttp3/c;", "cache", "<init>", "(Lokhttp3/c;)V", "Lokhttp3/internal/cache/b;", "cacheRequest", "Lokhttp3/f0;", "response", "b", "(Lokhttp3/internal/cache/b;Lokhttp3/f0;)Lokhttp3/f0;", "Lokhttp3/w$a;", "chain", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;", "Lokhttp3/c;", "c", "()Lokhttp3/c;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final C1254a f114839c = new C1254a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final okhttp3.c f114840b;

    /* JADX INFO: renamed from: okhttp3.internal.cache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheInterceptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/cache/a$a;", "", "<init>", "()V", "Lokhttp3/f0;", "response", "f", "(Lokhttp3/f0;)Lokhttp3/f0;", "Lokhttp3/u;", "cachedHeaders", "networkHeaders", "c", "(Lokhttp3/u;Lokhttp3/u;)Lokhttp3/u;", "", "fieldName", "", "e", "(Ljava/lang/String;)Z", "d", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C1254a {
        private C1254a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final u c(u uVar, u uVar2) {
            u.a aVar = new u.a();
            int size = uVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strL = uVar.l(i10);
                String strS = uVar.s(i10);
                if ((!StringsKt.c2("Warning", strL, true) || !StringsKt.J2(strS, "1", false, 2, null)) && (d(strL) || !e(strL) || uVar2.e(strL) == null)) {
                    aVar.g(strL, strS);
                }
            }
            int size2 = uVar2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String strL2 = uVar2.l(i11);
                if (!d(strL2) && e(strL2)) {
                    aVar.g(strL2, uVar2.s(i11));
                }
            }
            return aVar.i();
        }

        private final boolean d(String str) {
            return StringsKt.c2("Content-Length", str, true) || StringsKt.c2("Content-Encoding", str, true) || StringsKt.c2("Content-Type", str, true);
        }

        private final boolean e(String str) {
            return (StringsKt.c2("Connection", str, true) || StringsKt.c2("Keep-Alive", str, true) || StringsKt.c2("Proxy-Authenticate", str, true) || StringsKt.c2("Proxy-Authorization", str, true) || StringsKt.c2("TE", str, true) || StringsKt.c2("Trailers", str, true) || StringsKt.c2("Transfer-Encoding", str, true) || StringsKt.c2("Upgrade", str, true)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final f0 f(f0 f0Var) {
            if ((f0Var != null ? f0Var.t() : null) == null) {
                return f0Var;
            }
            f0Var.getClass();
            f0.a aVar = new f0.a(f0Var);
            aVar.b(null);
            return aVar.c();
        }

        public C1254a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CacheInterceptor.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"okhttp3/internal/cache/a$b", "Lokio/c1;", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "", "close", "()V", "", "a", "Z", "cacheRequestClosed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f114841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f114842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ okhttp3.internal.cache.b f114843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ okio.m f114844d;

        b(n nVar, okhttp3.internal.cache.b bVar, okio.m mVar) {
            this.f114842b = nVar;
            this.f114843c = bVar;
            this.f114844d = mVar;
        }

        @Override // okio.c1
        public long D4(@l okio.l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            try {
                long jD4 = this.f114842b.D4(sink, j10);
                if (jD4 != -1) {
                    sink.o(this.f114844d.getBuffer(), sink.size() - jD4, jD4);
                    this.f114844d.W2();
                    return jD4;
                }
                if (!this.f114841a) {
                    this.f114841a = true;
                    this.f114844d.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (this.f114841a) {
                    throw e10;
                }
                this.f114841a = true;
                this.f114843c.abort();
                throw e10;
            }
        }

        @Override // okio.c1
        @l
        public f1 I() {
            return this.f114842b.I();
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f114841a && !f.w(this, 100, TimeUnit.MILLISECONDS)) {
                this.f114841a = true;
                this.f114843c.abort();
            }
            this.f114842b.close();
        }
    }

    public a(@m okhttp3.c cVar) {
        this.f114840b = cVar;
    }

    private final f0 b(okhttp3.internal.cache.b bVar, f0 f0Var) throws IOException {
        if (bVar == null) {
            return f0Var;
        }
        a1 a1VarA = bVar.a();
        g0 g0VarT = f0Var.t();
        Intrinsics.m(g0VarT);
        b bVar2 = new b(g0VarT.source(), bVar, m0.d(a1VarA));
        String strD = f0Var.D("Content-Type", null);
        long jG = f0Var.t().g();
        f0.a aVar = new f0.a(f0Var);
        aVar.b(new h(strD, jG, m0.e(bVar2)));
        return aVar.c();
    }

    @Override // okhttp3.w
    @l
    public f0 a(@l w.a chain) throws Throwable {
        r rVarM;
        g0 g0VarT;
        g0 g0VarT2;
        Intrinsics.p(chain, "chain");
        okhttp3.e eVarCall = chain.call();
        okhttp3.c cVar = this.f114840b;
        f0 f0VarF = cVar != null ? cVar.f(chain.z()) : null;
        c cVarB = new c.b(System.currentTimeMillis(), chain.z(), f0VarF).b();
        d0 d0VarB = cVarB.b();
        f0 f0VarA = cVarB.a();
        okhttp3.c cVar2 = this.f114840b;
        if (cVar2 != null) {
            cVar2.C(cVarB);
        }
        okhttp3.internal.connection.e eVar = eVarCall != null ? (okhttp3.internal.connection.e) eVarCall : null;
        if (eVar == null || (rVarM = eVar.m()) == null) {
            rVarM = r.f115611b;
        }
        if (f0VarF != null && f0VarA == null && (g0VarT2 = f0VarF.t()) != null) {
            f.o(g0VarT2);
        }
        if (d0VarB == null && f0VarA == null) {
            f0.a aVar = new f0.a();
            aVar.E(chain.z());
            aVar.B(c0.HTTP_1_1);
            aVar.g(504);
            aVar.y("Unsatisfiable Request (only-if-cached)");
            aVar.b(f.f98156c);
            aVar.F(-1L);
            aVar.C(System.currentTimeMillis());
            f0 f0VarC = aVar.c();
            rVarM.A(eVarCall, f0VarC);
            return f0VarC;
        }
        if (d0VarB == null) {
            Intrinsics.m(f0VarA);
            f0.a aVar2 = new f0.a(f0VarA);
            aVar2.d(f114839c.f(f0VarA));
            f0 f0VarC2 = aVar2.c();
            rVarM.b(eVarCall, f0VarC2);
            return f0VarC2;
        }
        if (f0VarA != null) {
            rVarM.a(eVarCall, f0VarA);
        } else if (this.f114840b != null) {
            rVarM.c(eVarCall);
        }
        try {
            f0 f0VarC3 = chain.c(d0VarB);
            if (f0VarA != null) {
                if (f0VarC3.y() == 304) {
                    f0.a aVar3 = new f0.a(f0VarA);
                    C1254a c1254a = f114839c;
                    aVar3.w(c1254a.c(f0VarA.L(), f0VarC3.L()));
                    aVar3.F(f0VarC3.b0());
                    aVar3.C(f0VarC3.Z());
                    aVar3.d(c1254a.f(f0VarA));
                    aVar3.z(c1254a.f(f0VarC3));
                    f0 f0VarC4 = aVar3.c();
                    g0 g0VarT3 = f0VarC3.t();
                    Intrinsics.m(g0VarT3);
                    g0VarT3.close();
                    okhttp3.c cVar3 = this.f114840b;
                    Intrinsics.m(cVar3);
                    cVar3.A();
                    this.f114840b.D(f0VarA, f0VarC4);
                    rVarM.b(eVarCall, f0VarC4);
                    return f0VarC4;
                }
                g0 g0VarT4 = f0VarA.t();
                if (g0VarT4 != null) {
                    f.o(g0VarT4);
                }
            }
            f0.a aVar4 = new f0.a(f0VarC3);
            C1254a c1254a2 = f114839c;
            aVar4.d(c1254a2.f(f0VarA));
            aVar4.z(c1254a2.f(f0VarC3));
            f0 f0VarC5 = aVar4.c();
            if (this.f114840b != null) {
                if (okhttp3.internal.http.e.c(f0VarC5) && c.f114845c.a(f0VarC5, d0VarB)) {
                    f0 f0VarB = b(this.f114840b.u(f0VarC5), f0VarC5);
                    if (f0VarA != null) {
                        rVarM.c(eVarCall);
                    }
                    return f0VarB;
                }
                if (okhttp3.internal.http.f.f115080a.a(d0VarB.m())) {
                    try {
                        this.f114840b.v(d0VarB);
                    } catch (IOException unused) {
                    }
                }
            }
            return f0VarC5;
        } catch (Throwable th) {
            if (f0VarF != null && (g0VarT = f0VarF.t()) != null) {
                f.o(g0VarT);
            }
            throw th;
        }
    }

    @m
    public final okhttp3.c c() {
        return this.f114840b;
    }
}