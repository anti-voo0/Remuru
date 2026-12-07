package com.squareup.okhttp.internal.http;

import androidx.compose.material3.internal.j1;
import com.squareup.okhttp.a0;
import com.squareup.okhttp.r;
import com.squareup.okhttp.y;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheStrategy.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f95028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f95029b;

    /* JADX INFO: compiled from: CacheStrategy.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f95030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final y f95031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a0 f95032c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f95033d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f95034e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f95035f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f95036g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Date f95037h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f95038i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f95039j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f95040k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f95041l;

        public b(long j10, y yVar, a0 a0Var) {
            this.f95041l = -1;
            this.f95030a = j10;
            this.f95031b = yVar;
            this.f95032c = a0Var;
            if (a0Var != null) {
                r rVarS = a0Var.s();
                int i10 = rVarS.i();
                for (int i11 = 0; i11 < i10; i11++) {
                    String strD = rVarS.d(i11);
                    String strK = rVarS.k(i11);
                    if ("Date".equalsIgnoreCase(strD)) {
                        this.f95033d = g.c(strK);
                        this.f95034e = strK;
                    } else if ("Expires".equalsIgnoreCase(strD)) {
                        this.f95037h = g.c(strK);
                    } else if ("Last-Modified".equalsIgnoreCase(strD)) {
                        this.f95035f = g.c(strK);
                        this.f95036g = strK;
                    } else if ("ETag".equalsIgnoreCase(strD)) {
                        this.f95040k = strK;
                    } else if ("Age".equalsIgnoreCase(strD)) {
                        this.f95041l = d.a(strK, -1);
                    } else if (k.f95125c.equalsIgnoreCase(strD)) {
                        this.f95038i = Long.parseLong(strK);
                    } else if (k.f95126d.equalsIgnoreCase(strD)) {
                        this.f95039j = Long.parseLong(strK);
                    }
                }
            }
        }

        private long a() {
            Date date = this.f95033d;
            long jMax = date != null ? Math.max(0L, this.f95039j - date.getTime()) : 0L;
            int i10 = this.f95041l;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.f95039j;
            return jMax + (j10 - this.f95038i) + (this.f95030a - j10);
        }

        private long b() {
            if (this.f95032c.l().d() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.d());
            }
            if (this.f95037h != null) {
                Date date = this.f95033d;
                long time = this.f95037h.getTime() - (date != null ? date.getTime() : this.f95039j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f95035f != null && this.f95032c.B().k().I() == null) {
                Date date2 = this.f95033d;
                long time2 = (date2 != null ? date2.getTime() : this.f95038i) - this.f95035f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
            }
            return 0L;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private c d() {
            a0 a0Var = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            Object[] objArr10 = 0;
            Object[] objArr11 = 0;
            Object[] objArr12 = 0;
            if (this.f95032c == null) {
                return new c(this.f95031b, a0Var);
            }
            if (this.f95031b.l() && this.f95032c.p() == null) {
                return new c(this.f95031b, objArr11 == true ? 1 : 0);
            }
            if (!c.a(this.f95032c, this.f95031b)) {
                return new c(this.f95031b, objArr9 == true ? 1 : 0);
            }
            com.squareup.okhttp.d dVarG = this.f95031b.g();
            if (dVarG.h() || e(this.f95031b)) {
                return new c(this.f95031b, objArr2 == true ? 1 : 0);
            }
            long jA = a();
            long jB = b();
            if (dVarG.d() != -1) {
                jB = Math.min(jB, TimeUnit.SECONDS.toMillis(dVarG.d()));
            }
            long millis = 0;
            long millis2 = dVarG.f() != -1 ? TimeUnit.SECONDS.toMillis(dVarG.f()) : 0L;
            com.squareup.okhttp.d dVarL = this.f95032c.l();
            if (!dVarL.g() && dVarG.e() != -1) {
                millis = TimeUnit.SECONDS.toMillis(dVarG.e());
            }
            if (!dVarL.h()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jB) {
                    a0.b bVarY = this.f95032c.y();
                    if (j10 >= jB) {
                        bVarY.k("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > j1.f23309b && f()) {
                        bVarY.k("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(objArr7 == true ? 1 : 0, bVarY.m());
                }
            }
            y.b bVarN = this.f95031b.n();
            String str = this.f95040k;
            if (str != null) {
                bVarN.m("If-None-Match", str);
            } else if (this.f95035f != null) {
                bVarN.m("If-Modified-Since", this.f95036g);
            } else if (this.f95033d != null) {
                bVarN.m("If-Modified-Since", this.f95034e);
            }
            y yVarG = bVarN.g();
            return e(yVarG) ? new c(yVarG, this.f95032c) : new c(yVarG, objArr4 == true ? 1 : 0);
        }

        private static boolean e(y yVar) {
            return (yVar.h("If-Modified-Since") == null && yVar.h("If-None-Match") == null) ? false : true;
        }

        private boolean f() {
            return this.f95032c.l().d() == -1 && this.f95037h == null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c c() {
            c cVarD = d();
            return (cVarD.f95028a == null || !this.f95031b.g().k()) ? cVarD : new c(null, 0 == true ? 1 : 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        if (r3.l().b() == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(a0 a0Var, y yVar) {
        int iO = a0Var.o();
        if (iO != 200 && iO != 410 && iO != 414 && iO != 501 && iO != 203 && iO != 204) {
            if (iO != 307) {
                if (iO != 308 && iO != 404 && iO != 405) {
                    switch (iO) {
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
            if (a0Var.r("Expires", null) == null) {
                if (a0Var.l().d() == -1) {
                    if (!a0Var.l().c()) {
                    }
                }
            }
        }
        return (a0Var.l().i() || yVar.g().i()) ? false : true;
    }

    private c(y yVar, a0 a0Var) {
        this.f95028a = yVar;
        this.f95029b = a0Var;
    }
}