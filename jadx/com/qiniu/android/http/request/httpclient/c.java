package com.qiniu.android.http.request.httpclient;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import okhttp3.e0;
import okhttp3.x;
import okio.l;
import okio.m;
import okio.o;

/* JADX INFO: compiled from: MultipartBody.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final x f93938g = x.j("multipart/mixed");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x f93939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x f93940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final x f93941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final x f93942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f93943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f93944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f93945n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f93946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f93947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f93948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<b> f93949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f93950f = -1;

    /* JADX INFO: compiled from: MultipartBody.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f93951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b> f93952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private x f93953c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a a(String str, String str2) {
            d(b.d(str, str2));
            return this;
        }

        public a b(String str, String str2, e0 e0Var) {
            d(b.e(str, str2, e0Var));
            return this;
        }

        public a c(com.qiniu.android.http.a aVar, e0 e0Var) {
            d(b.b(aVar, e0Var));
            return this;
        }

        public a d(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.f93952b.add(bVar);
            return this;
        }

        public a e(e0 e0Var) {
            d(b.b(null, e0Var));
            return this;
        }

        public c f() {
            if (this.f93952b.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new c(this.f93951a, this.f93953c, this.f93952b);
        }

        public a g(x xVar) {
            if (xVar == null) {
                throw new NullPointerException("type == null");
            }
            if (xVar.l().equals("multipart")) {
                this.f93953c = xVar;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + xVar);
        }

        public a(String str) {
            this.f93952b = new ArrayList();
            this.f93953c = c.f93938g;
            this.f93951a = o.m(str);
        }
    }

    /* JADX INFO: compiled from: MultipartBody.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.qiniu.android.http.a f93954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e0 f93955b;

        private b(com.qiniu.android.http.a aVar, e0 e0Var) {
            this.f93954a = aVar;
            this.f93955b = e0Var;
        }

        public static b b(com.qiniu.android.http.a aVar, e0 e0Var) {
            if (e0Var == null) {
                throw new NullPointerException("body == null");
            }
            if (aVar != null && aVar.b("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (aVar == null || aVar.b("Content-Length") == null) {
                return new b(aVar, e0Var);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static b c(e0 e0Var) {
            return b(null, e0Var);
        }

        public static b d(String str, String str2) {
            return e(str, null, e0.f114707a.d(null, str2));
        }

        public static b e(String str, String str2, e0 e0Var) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb2 = new StringBuilder("form-data; name=");
            c.s(sb2, str);
            if (str2 != null) {
                sb2.append("; filename=");
                c.s(sb2, str2);
            }
            return b(com.qiniu.android.http.a.i("Content-Disposition", sb2.toString()), e0Var);
        }

        public e0 a() {
            return this.f93955b;
        }

        public com.qiniu.android.http.a f() {
            return this.f93954a;
        }
    }

    static {
        x.a aVar = x.f115666e;
        f93939h = aVar.d("multipart/alternative");
        f93940i = aVar.d("multipart/digest");
        f93941j = aVar.d("multipart/parallel");
        f93942k = aVar.d("multipart/form-data");
        f93943l = new byte[]{58, 32};
        f93944m = new byte[]{13, 10};
        f93945n = new byte[]{45, 45};
    }

    c(o oVar, x xVar, List<b> list) {
        this.f93946b = oVar;
        this.f93947c = xVar;
        this.f93948d = x.f115666e.c(xVar + "; boundary=" + oVar.s0());
        this.f93949e = Collections.unmodifiableList(list);
    }

    static StringBuilder s(StringBuilder sb2, String str) {
        sb2.append('\"');
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '\n') {
                sb2.append("%0A");
            } else if (cCharAt == '\r') {
                sb2.append("%0D");
            } else if (cCharAt != '\"') {
                sb2.append(cCharAt);
            } else {
                sb2.append("%22");
            }
        }
        sb2.append('\"');
        return sb2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long y(m mVar, boolean z10) throws IOException {
        l lVar;
        if (z10) {
            mVar = new l();
            lVar = mVar;
        } else {
            lVar = 0;
        }
        int size = this.f93949e.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f93949e.get(i10);
            com.qiniu.android.http.a aVar = bVar.f93954a;
            e0 e0Var = bVar.f93955b;
            mVar.write(f93945n);
            mVar.v2(this.f93946b);
            mVar.write(f93944m);
            if (aVar != null) {
                int iJ = aVar.j();
                for (int i11 = 0; i11 < iJ; i11++) {
                    mVar.i3(aVar.e(i11)).write(f93943l).i3(aVar.l(i11)).write(f93944m);
                }
            }
            x xVarB = e0Var.b();
            if (xVarB != null) {
                mVar.i3("Content-Type: ").i3(xVarB.toString()).write(f93944m);
            }
            long jA = e0Var.a();
            if (jA != -1) {
                mVar.i3("Content-Length: ").s1(jA).write(f93944m);
            } else if (z10) {
                lVar.c();
                return -1L;
            }
            byte[] bArr = f93944m;
            mVar.write(bArr);
            if (z10) {
                j10 += jA;
            } else {
                e0Var.r(mVar);
            }
            mVar.write(bArr);
        }
        byte[] bArr2 = f93945n;
        mVar.write(bArr2);
        mVar.v2(this.f93946b);
        mVar.write(bArr2);
        mVar.write(f93944m);
        if (!z10) {
            return j10;
        }
        long size2 = lVar.size() + j10;
        lVar.c();
        return size2;
    }

    @Override // okhttp3.e0
    public long a() throws IOException {
        long j10 = this.f93950f;
        if (j10 != -1) {
            return j10;
        }
        long jY = y(null, true);
        this.f93950f = jY;
        return jY;
    }

    @Override // okhttp3.e0
    public x b() {
        return this.f93948d;
    }

    @Override // okhttp3.e0
    public void r(m mVar) throws IOException {
        y(mVar, false);
    }

    public String t() {
        return this.f93946b.s0();
    }

    public b u(int i10) {
        return this.f93949e.get(i10);
    }

    public List<b> v() {
        return this.f93949e;
    }

    public int w() {
        return this.f93949e.size();
    }

    public x x() {
        return this.f93947c;
    }
}