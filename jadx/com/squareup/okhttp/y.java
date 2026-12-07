package com.squareup.okhttp;

import com.squareup.okhttp.r;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.util.List;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f95302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f95303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f95304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z f95305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f95306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile URL f95307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile URI f95308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile d f95309h;

    /* JADX INFO: compiled from: Request.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f95310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f95311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r.b f95312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private z f95313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Object f95314e;

        public b f(String str, String str2) {
            this.f95312c.c(str, str2);
            return this;
        }

        public y g() {
            if (this.f95310a != null) {
                return new y(this);
            }
            throw new IllegalStateException("url == null");
        }

        public b h(d dVar) {
            String string = dVar.toString();
            return string.isEmpty() ? s("Cache-Control") : m("Cache-Control", string);
        }

        public b i() {
            return j(z.g(null, new byte[0], 0, 0));
        }

        public b j(z zVar) {
            return o("DELETE", zVar);
        }

        public b k() {
            return o("GET", null);
        }

        public b l() {
            return o("HEAD", null);
        }

        public b m(String str, String str2) {
            this.f95312c.j(str, str2);
            return this;
        }

        public b n(r rVar) {
            this.f95312c = rVar.f();
            return this;
        }

        public b o(String str, z zVar) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            if (zVar != null && !com.squareup.okhttp.internal.http.i.b(str)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("method ", str, " must not have a request body."));
            }
            if (zVar == null && com.squareup.okhttp.internal.http.i.d(str)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("method ", str, " must have a request body."));
            }
            this.f95311b = str;
            this.f95313d = zVar;
            return this;
        }

        public b p(z zVar) {
            return o("PATCH", zVar);
        }

        public b q(z zVar) {
            return o("POST", zVar);
        }

        public b r(z zVar) {
            return o("PUT", zVar);
        }

        public b s(String str) {
            this.f95312c.i(str);
            return this;
        }

        public b t(Object obj) {
            this.f95314e = obj;
            return this;
        }

        public b u(s sVar) {
            if (sVar == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f95310a = sVar;
            return this;
        }

        public b v(String str) {
            String str2;
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str2 = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str2 = "https:" + str.substring(4);
            } else {
                str2 = str;
            }
            s sVarY = s.y(str2);
            if (sVarY != null) {
                return u(sVarY);
            }
            throw new IllegalArgumentException("unexpected url: ".concat(str2));
        }

        public b w(URL url) {
            if (url == null) {
                throw new IllegalArgumentException("url == null");
            }
            s sVarY = s.y(url.toString());
            if (sVarY != null) {
                return u(sVarY);
            }
            throw new IllegalArgumentException("unexpected url: " + url);
        }

        public b() {
            this.f95311b = "GET";
            this.f95312c = new r.b();
        }

        private b(y yVar) {
            this.f95310a = yVar.f95302a;
            this.f95311b = yVar.f95303b;
            this.f95313d = yVar.f95305d;
            this.f95314e = yVar.f95306e;
            this.f95312c = yVar.f95304c.f();
        }
    }

    public z f() {
        return this.f95305d;
    }

    public d g() {
        d dVar = this.f95309h;
        if (dVar != null) {
            return dVar;
        }
        d dVarL = d.l(this.f95304c);
        this.f95309h = dVarL;
        return dVarL;
    }

    public String h(String str) {
        return this.f95304c.a(str);
    }

    public r i() {
        return this.f95304c;
    }

    public List<String> j(String str) {
        return this.f95304c.l(str);
    }

    public s k() {
        return this.f95302a;
    }

    public boolean l() {
        return this.f95302a.v();
    }

    public String m() {
        return this.f95303b;
    }

    public b n() {
        return new b();
    }

    public Object o() {
        return this.f95306e;
    }

    public URI p() throws IOException {
        try {
            URI uri = this.f95308g;
            if (uri != null) {
                return uri;
            }
            URI uriS = this.f95302a.S();
            this.f95308g = uriS;
            return uriS;
        } catch (IllegalStateException e10) {
            throw new IOException(e10.getMessage());
        }
    }

    public URL q() {
        URL url = this.f95307f;
        if (url != null) {
            return url;
        }
        URL urlT = this.f95302a.T();
        this.f95307f = urlT;
        return urlT;
    }

    public String r() {
        return this.f95302a.toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f95303b);
        sb2.append(", url=");
        sb2.append(this.f95302a);
        sb2.append(", tag=");
        Object obj = this.f95306e;
        if (obj == this) {
            obj = null;
        }
        return androidx.compose.foundation.text.modifiers.g.a(sb2, obj, '}');
    }

    private y(b bVar) {
        this.f95302a = bVar.f95310a;
        this.f95303b = bVar.f95311b;
        this.f95304c = bVar.f95312c.f();
        this.f95305d = bVar.f95313d;
        this.f95306e = bVar.f95314e != null ? bVar.f95314e : this;
    }
}