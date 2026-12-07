package okhttp3.internal.http;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealInterceptorChain.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u001f\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0018J\u001f\u0010!\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\u0003\u001a\u00020\"H\u0016¢\u0006\u0004\b\u0003\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010,R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010-R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u00101\u001a\u0004\b2\u0010%R\u001a\u0010\r\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b3\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b4\u0010\u0018R\u001a\u0010\u000f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b5\u0010\u0018R\u0016\u00107\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010-¨\u00068"}, d2 = {"Lokhttp3/internal/http/g;", "Lokhttp3/w$a;", "Lokhttp3/internal/connection/e;", "call", "", "Lokhttp3/w;", "interceptors", "", "index", "Lokhttp3/internal/connection/c;", "exchange", "Lokhttp3/d0;", "request", "connectTimeoutMillis", "readTimeoutMillis", "writeTimeoutMillis", "<init>", "(Lokhttp3/internal/connection/e;Ljava/util/List;ILokhttp3/internal/connection/c;Lokhttp3/d0;III)V", "h", "(ILokhttp3/internal/connection/c;Lokhttp3/d0;III)Lokhttp3/internal/http/g;", "Lokhttp3/j;", "A", "()Lokhttp3/j;", "g", "()I", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "b", "(ILjava/util/concurrent/TimeUnit;)Lokhttp3/w$a;", "a", "d", "f", "e", "Lokhttp3/e;", "()Lokhttp3/e;", "z", "()Lokhttp3/d0;", "Lokhttp3/f0;", "c", "(Lokhttp3/d0;)Lokhttp3/f0;", "Lokhttp3/internal/connection/e;", "j", "()Lokhttp3/internal/connection/e;", "Ljava/util/List;", "I", "Lokhttp3/internal/connection/c;", "l", "()Lokhttp3/internal/connection/c;", "Lokhttp3/d0;", "n", "k", "m", "o", "i", "calls", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealInterceptorChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealInterceptorChain.kt\nokhttp3/internal/http/RealInterceptorChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
public final class g implements w.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final okhttp3.internal.connection.e f115081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final List<w> f115082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f115083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final okhttp3.internal.connection.c f115084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final d0 f115085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f115086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f115087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f115088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f115089i;

    /* JADX WARN: Multi-variable type inference failed */
    public g(@l okhttp3.internal.connection.e call, @l List<? extends w> interceptors, int i10, @m okhttp3.internal.connection.c cVar, @l d0 request, int i11, int i12, int i13) {
        Intrinsics.p(call, "call");
        Intrinsics.p(interceptors, "interceptors");
        Intrinsics.p(request, "request");
        this.f115081a = call;
        this.f115082b = interceptors;
        this.f115083c = i10;
        this.f115084d = cVar;
        this.f115085e = request;
        this.f115086f = i11;
        this.f115087g = i12;
        this.f115088h = i13;
    }

    public static /* synthetic */ g i(g gVar, int i10, okhttp3.internal.connection.c cVar, d0 d0Var, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gVar.f115083c;
        }
        if ((i14 & 2) != 0) {
            cVar = gVar.f115084d;
        }
        if ((i14 & 4) != 0) {
            d0Var = gVar.f115085e;
        }
        if ((i14 & 8) != 0) {
            i11 = gVar.f115086f;
        }
        if ((i14 & 16) != 0) {
            i12 = gVar.f115087g;
        }
        if ((i14 & 32) != 0) {
            i13 = gVar.f115088h;
        }
        int i15 = i12;
        int i16 = i13;
        return gVar.h(i10, cVar, d0Var, i11, i15, i16);
    }

    @Override // okhttp3.w.a
    @m
    public okhttp3.j A() {
        okhttp3.internal.connection.c cVar = this.f115084d;
        if (cVar != null) {
            return cVar.h();
        }
        return null;
    }

    @Override // okhttp3.w.a
    public int a() {
        return this.f115087g;
    }

    @Override // okhttp3.w.a
    @l
    public w.a b(int i10, @l TimeUnit unit) {
        Intrinsics.p(unit, "unit");
        if (this.f115084d == null) {
            return i(this, 0, null, null, gc.f.m("connectTimeout", i10, unit), 0, 0, 55, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.w.a
    @l
    public f0 c(@l d0 request) throws IOException {
        Intrinsics.p(request, "request");
        if (this.f115083c >= this.f115082b.size()) {
            throw new IllegalStateException("Check failed.");
        }
        this.f115089i++;
        okhttp3.internal.connection.c cVar = this.f115084d;
        if (cVar != null) {
            if (!cVar.j().g(request.q())) {
                throw new IllegalStateException(("network interceptor " + this.f115082b.get(this.f115083c - 1) + " must retain the same host and port").toString());
            }
            if (this.f115089i != 1) {
                throw new IllegalStateException(("network interceptor " + this.f115082b.get(this.f115083c - 1) + " must call proceed() exactly once").toString());
            }
        }
        g gVarI = i(this, this.f115083c + 1, null, request, 0, 0, 0, 58, null);
        w wVar = this.f115082b.get(this.f115083c);
        f0 f0VarA = wVar.a(gVarI);
        if (f0VarA == null) {
            throw new NullPointerException("interceptor " + wVar + " returned null");
        }
        if (this.f115084d != null && this.f115083c + 1 < this.f115082b.size() && gVarI.f115089i != 1) {
            throw new IllegalStateException(("network interceptor " + wVar + " must call proceed() exactly once").toString());
        }
        if (f0VarA.t() != null) {
            return f0VarA;
        }
        throw new IllegalStateException(("interceptor " + wVar + " returned a response with no body").toString());
    }

    @Override // okhttp3.w.a
    @l
    public okhttp3.e call() {
        return this.f115081a;
    }

    @Override // okhttp3.w.a
    @l
    public w.a d(int i10, @l TimeUnit unit) {
        Intrinsics.p(unit, "unit");
        if (this.f115084d == null) {
            return i(this, 0, null, null, 0, gc.f.m("readTimeout", i10, unit), 0, 47, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.w.a
    @l
    public w.a e(int i10, @l TimeUnit unit) {
        Intrinsics.p(unit, "unit");
        if (this.f115084d == null) {
            return i(this, 0, null, null, 0, 0, gc.f.m("writeTimeout", i10, unit), 31, null);
        }
        throw new IllegalStateException("Timeouts can't be adjusted in a network interceptor");
    }

    @Override // okhttp3.w.a
    public int f() {
        return this.f115088h;
    }

    @Override // okhttp3.w.a
    public int g() {
        return this.f115086f;
    }

    @l
    public final g h(int i10, @m okhttp3.internal.connection.c cVar, @l d0 request, int i11, int i12, int i13) {
        Intrinsics.p(request, "request");
        return new g(this.f115081a, this.f115082b, i10, cVar, request, i11, i12, i13);
    }

    @l
    public final okhttp3.internal.connection.e j() {
        return this.f115081a;
    }

    public final int k() {
        return this.f115086f;
    }

    @m
    public final okhttp3.internal.connection.c l() {
        return this.f115084d;
    }

    public final int m() {
        return this.f115087g;
    }

    @l
    public final d0 n() {
        return this.f115085e;
    }

    public final int o() {
        return this.f115088h;
    }

    @Override // okhttp3.w.a
    @l
    public d0 z() {
        return this.f115085e;
    }
}