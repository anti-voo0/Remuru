package com.squareup.okhttp;

import com.squareup.okhttp.r;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f94623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f94624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f94625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f94626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f94627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f94628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b0 f94629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a0 f94630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a0 f94631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a0 f94632j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile d f94633k;

    /* JADX INFO: compiled from: Response.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private y f94634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private x f94635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f94636c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f94637d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private q f94638e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private r.b f94639f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b0 f94640g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private a0 f94641h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private a0 f94642i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private a0 f94643j;

        private void o(a0 a0Var) {
            if (a0Var.f94629g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private void p(String str, a0 a0Var) {
            if (a0Var.f94629g != null) {
                throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".body != null"));
            }
            if (a0Var.f94630h != null) {
                throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".networkResponse != null"));
            }
            if (a0Var.f94631i != null) {
                throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".cacheResponse != null"));
            }
            if (a0Var.f94632j != null) {
                throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".priorResponse != null"));
            }
        }

        public b k(String str, String str2) {
            this.f94639f.c(str, str2);
            return this;
        }

        public b l(b0 b0Var) {
            this.f94640g = b0Var;
            return this;
        }

        public a0 m() {
            if (this.f94634a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f94635b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f94636c >= 0) {
                return new a0(this);
            }
            throw new IllegalStateException("code < 0: " + this.f94636c);
        }

        public b n(a0 a0Var) {
            if (a0Var != null) {
                p("cacheResponse", a0Var);
            }
            this.f94642i = a0Var;
            return this;
        }

        public b q(int i10) {
            this.f94636c = i10;
            return this;
        }

        public b r(q qVar) {
            this.f94638e = qVar;
            return this;
        }

        public b s(String str, String str2) {
            this.f94639f.j(str, str2);
            return this;
        }

        public b t(r rVar) {
            this.f94639f = rVar.f();
            return this;
        }

        public b u(String str) {
            this.f94637d = str;
            return this;
        }

        public b v(a0 a0Var) {
            if (a0Var != null) {
                p("networkResponse", a0Var);
            }
            this.f94641h = a0Var;
            return this;
        }

        public b w(a0 a0Var) {
            if (a0Var != null) {
                o(a0Var);
            }
            this.f94643j = a0Var;
            return this;
        }

        public b x(x xVar) {
            this.f94635b = xVar;
            return this;
        }

        public b y(String str) {
            this.f94639f.i(str);
            return this;
        }

        public b z(y yVar) {
            this.f94634a = yVar;
            return this;
        }

        public b() {
            this.f94636c = -1;
            this.f94639f = new r.b();
        }

        private b(a0 a0Var) {
            this.f94636c = -1;
            this.f94634a = a0Var.f94623a;
            this.f94635b = a0Var.f94624b;
            this.f94636c = a0Var.f94625c;
            this.f94637d = a0Var.f94626d;
            this.f94638e = a0Var.f94627e;
            this.f94639f = a0Var.f94628f.f();
            this.f94640g = a0Var.f94629g;
            this.f94641h = a0Var.f94630h;
            this.f94642i = a0Var.f94631i;
            this.f94643j = a0Var.f94632j;
        }
    }

    public x A() {
        return this.f94624b;
    }

    public y B() {
        return this.f94623a;
    }

    public b0 k() {
        return this.f94629g;
    }

    public d l() {
        d dVar = this.f94633k;
        if (dVar != null) {
            return dVar;
        }
        d dVarL = d.l(this.f94628f);
        this.f94633k = dVarL;
        return dVarL;
    }

    public a0 m() {
        return this.f94631i;
    }

    public List<h> n() {
        String str;
        int i10 = this.f94625c;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i10 != 407) {
                return Collections.EMPTY_LIST;
            }
            str = "Proxy-Authenticate";
        }
        return com.squareup.okhttp.internal.http.k.i(this.f94628f, str);
    }

    public int o() {
        return this.f94625c;
    }

    public q p() {
        return this.f94627e;
    }

    public String q(String str) {
        return r(str, null);
    }

    public String r(String str, String str2) {
        String strA = this.f94628f.a(str);
        return strA != null ? strA : str2;
    }

    public r s() {
        return this.f94628f;
    }

    public List<String> t(String str) {
        return this.f94628f.l(str);
    }

    public String toString() {
        return "Response{protocol=" + this.f94624b + ", code=" + this.f94625c + ", message=" + this.f94626d + ", url=" + this.f94623a.r() + '}';
    }

    public boolean u() {
        int i10 = this.f94625c;
        if (i10 == 307 || i10 == 308) {
            return true;
        }
        switch (i10) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    public boolean v() {
        int i10 = this.f94625c;
        return i10 >= 200 && i10 < 300;
    }

    public String w() {
        return this.f94626d;
    }

    public a0 x() {
        return this.f94630h;
    }

    public b y() {
        return new b();
    }

    public a0 z() {
        return this.f94632j;
    }

    private a0(b bVar) {
        this.f94623a = bVar.f94634a;
        this.f94624b = bVar.f94635b;
        this.f94625c = bVar.f94636c;
        this.f94626d = bVar.f94637d;
        this.f94627e = bVar.f94638e;
        this.f94628f = bVar.f94639f.f();
        this.f94629g = bVar.f94640g;
        this.f94630h = bVar.f94641h;
        this.f94631i = bVar.f94642i;
        this.f94632j = bVar.f94643j;
    }
}