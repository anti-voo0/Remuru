package okhttp3.internal.cache;

import androidx.compose.material3.internal.j1;
import gc.f;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.u;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CacheStrategy.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0002\b\nB\u001d\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lokhttp3/internal/cache/c;", "", "Lokhttp3/d0;", "networkRequest", "Lokhttp3/f0;", "cacheResponse", "<init>", "(Lokhttp3/d0;Lokhttp3/f0;)V", "a", "Lokhttp3/d0;", "b", "()Lokhttp3/d0;", "Lokhttp3/f0;", "()Lokhttp3/f0;", "c", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f114845c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final d0 f114846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final f0 f114847b;

    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/cache/c$a;", "", "<init>", "()V", "Lokhttp3/f0;", "response", "Lokhttp3/d0;", "request", "", "a", "(Lokhttp3/f0;Lokhttp3/d0;)Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean a(@l f0 response, @l d0 request) {
            Intrinsics.p(response, "response");
            Intrinsics.p(request, "request");
            int iY = response.y();
            if (iY != 200 && iY != 410 && iY != 414 && iY != 501 && iY != 203 && iY != 204) {
                if (iY == 307) {
                    if (response.D("Expires", null) == null && response.u().n() == -1 && !response.u().m() && !response.u().l()) {
                        return false;
                    }
                } else if (iY != 308 && iY != 404 && iY != 405) {
                    switch (iY) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (response.u().s() || request.g().s()) ? false : true;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CacheStrategy.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001cR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001cR\u0016\u0010&\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0016R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0016R\u0018\u0010*\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010\u001fR\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lokhttp3/internal/cache/c$b;", "", "", "nowMillis", "Lokhttp3/d0;", "request", "Lokhttp3/f0;", "cacheResponse", "<init>", "(JLokhttp3/d0;Lokhttp3/f0;)V", "", "g", "()Z", "Lokhttp3/internal/cache/c;", "c", "()Lokhttp3/internal/cache/c;", "d", "()J", "a", "f", "(Lokhttp3/d0;)Z", "b", "J", "Lokhttp3/d0;", "e", "()Lokhttp3/d0;", "Lokhttp3/f0;", "Ljava/util/Date;", "Ljava/util/Date;", "servedDate", "", "Ljava/lang/String;", "servedDateString", "lastModified", "lastModifiedString", "h", "expires", "i", "sentRequestMillis", "j", "receivedResponseMillis", "k", "etag", "", "l", "I", "ageSeconds", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f114848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final d0 f114849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @m
        private final f0 f114850c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @m
        private Date f114851d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @m
        private String f114852e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @m
        private Date f114853f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @m
        private String f114854g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @m
        private Date f114855h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f114856i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f114857j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @m
        private String f114858k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f114859l;

        public b(long j10, @l d0 request, @m f0 f0Var) {
            Intrinsics.p(request, "request");
            this.f114848a = j10;
            this.f114849b = request;
            this.f114850c = f0Var;
            this.f114859l = -1;
            if (f0Var != null) {
                this.f114856i = f0Var.b0();
                this.f114857j = f0Var.Z();
                u uVarL = f0Var.L();
                int size = uVarL.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strL = uVarL.l(i10);
                    String strS = uVarL.s(i10);
                    if (StringsKt.c2(strL, "Date", true)) {
                        this.f114851d = okhttp3.internal.http.c.a(strS);
                        this.f114852e = strS;
                    } else if (StringsKt.c2(strL, "Expires", true)) {
                        this.f114855h = okhttp3.internal.http.c.a(strS);
                    } else if (StringsKt.c2(strL, "Last-Modified", true)) {
                        this.f114853f = okhttp3.internal.http.c.a(strS);
                        this.f114854g = strS;
                    } else if (StringsKt.c2(strL, "ETag", true)) {
                        this.f114858k = strS;
                    } else if (StringsKt.c2(strL, "Age", true)) {
                        this.f114859l = f.k0(strS, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f114851d;
            long jMax = date != null ? Math.max(0L, this.f114857j - date.getTime()) : 0L;
            int i10 = this.f114859l;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.f114857j;
            return jMax + (j10 - this.f114856i) + (this.f114848a - j10);
        }

        private final c c() {
            String str;
            if (this.f114850c == null) {
                return new c(this.f114849b, null);
            }
            if (this.f114849b.l() && this.f114850c.A() == null) {
                return new c(this.f114849b, null);
            }
            if (!c.f114845c.a(this.f114850c, this.f114849b)) {
                return new c(this.f114849b, null);
            }
            okhttp3.d dVarG = this.f114849b.g();
            if (dVarG.r() || f(this.f114849b)) {
                return new c(this.f114849b, null);
            }
            okhttp3.d dVarU = this.f114850c.u();
            long jA = a();
            long jD = d();
            if (dVarG.n() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(dVarG.n()));
            }
            long millis = 0;
            long millis2 = dVarG.p() != -1 ? TimeUnit.SECONDS.toMillis(dVarG.p()) : 0L;
            if (!dVarU.q() && dVarG.o() != -1) {
                millis = TimeUnit.SECONDS.toMillis(dVarG.o());
            }
            if (!dVarU.r()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jD) {
                    f0 f0Var = this.f114850c;
                    f0Var.getClass();
                    f0.a aVar = new f0.a(f0Var);
                    if (j10 >= jD) {
                        aVar.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > j1.f23309b && g()) {
                        aVar.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVar.c());
                }
            }
            String str2 = this.f114858k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f114853f != null) {
                    str2 = this.f114854g;
                } else {
                    if (this.f114851d == null) {
                        return new c(this.f114849b, null);
                    }
                    str2 = this.f114852e;
                }
                str = "If-Modified-Since";
            }
            u.a aVarM = this.f114849b.k().m();
            Intrinsics.m(str2);
            aVarM.g(str, str2);
            d0 d0Var = this.f114849b;
            d0Var.getClass();
            d0.a aVar2 = new d0.a(d0Var);
            aVar2.o(aVarM.i());
            return new c(aVar2.b(), this.f114850c);
        }

        private final long d() {
            f0 f0Var = this.f114850c;
            Intrinsics.m(f0Var);
            if (f0Var.u().n() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.n());
            }
            Date date = this.f114855h;
            if (date != null) {
                Date date2 = this.f114851d;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f114857j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f114853f != null && this.f114850c.a0().q().O() == null) {
                Date date3 = this.f114851d;
                long time2 = date3 != null ? date3.getTime() : this.f114856i;
                Date date4 = this.f114853f;
                Intrinsics.m(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        private final boolean f(d0 d0Var) {
            return (d0Var.i("If-Modified-Since") == null && d0Var.i("If-None-Match") == null) ? false : true;
        }

        private final boolean g() {
            f0 f0Var = this.f114850c;
            Intrinsics.m(f0Var);
            return f0Var.u().n() == -1 && this.f114855h == null;
        }

        @l
        public final c b() {
            c cVarC = c();
            return (cVarC.b() == null || !this.f114849b.g().u()) ? cVarC : new c(null, null);
        }

        @l
        public final d0 e() {
            return this.f114849b;
        }
    }

    public c(@m d0 d0Var, @m f0 f0Var) {
        this.f114846a = d0Var;
        this.f114847b = f0Var;
    }

    @m
    public final f0 a() {
        return this.f114847b;
    }

    @m
    public final d0 b() {
        return this.f114846a;
    }
}