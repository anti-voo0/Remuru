package com.squareup.okhttp;

import androidx.collection.n3;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: CacheControl.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final d f94689m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final d f94690n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f94691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f94692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f94693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f94694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f94695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f94696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f94697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f94698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f94699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f94700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f94701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f94702l;

    /* JADX INFO: compiled from: CacheControl.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f94703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f94704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f94705c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f94706d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f94707e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f94708f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f94709g;

        public d a() {
            return new d(this);
        }

        public b b(int i10, TimeUnit timeUnit) {
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("maxAge < 0: ", i10));
            }
            long seconds = timeUnit.toSeconds(i10);
            this.f94705c = seconds > n3.f6103c ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        public b c(int i10, TimeUnit timeUnit) {
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("maxStale < 0: ", i10));
            }
            long seconds = timeUnit.toSeconds(i10);
            this.f94706d = seconds > n3.f6103c ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        public b d(int i10, TimeUnit timeUnit) {
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("minFresh < 0: ", i10));
            }
            long seconds = timeUnit.toSeconds(i10);
            this.f94707e = seconds > n3.f6103c ? Integer.MAX_VALUE : (int) seconds;
            return this;
        }

        public b e() {
            this.f94703a = true;
            return this;
        }

        public b f() {
            this.f94704b = true;
            return this;
        }

        public b g() {
            this.f94709g = true;
            return this;
        }

        public b h() {
            this.f94708f = true;
            return this;
        }
    }

    static {
        b bVar = new b();
        bVar.f94703a = true;
        f94689m = bVar.a();
        b bVar2 = new b();
        bVar2.f94708f = true;
        bVar2.c(Integer.MAX_VALUE, TimeUnit.SECONDS);
        f94690n = bVar2.a();
    }

    private String a() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f94691a) {
            sb2.append("no-cache, ");
        }
        if (this.f94692b) {
            sb2.append("no-store, ");
        }
        if (this.f94693c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f94693c);
            sb2.append(", ");
        }
        if (this.f94694d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f94694d);
            sb2.append(", ");
        }
        if (this.f94695e) {
            sb2.append("private, ");
        }
        if (this.f94696f) {
            sb2.append("public, ");
        }
        if (this.f94697g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f94698h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f94698h);
            sb2.append(", ");
        }
        if (this.f94699i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f94699i);
            sb2.append(", ");
        }
        if (this.f94700j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f94701k) {
            sb2.append("no-transform, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d l(r rVar) {
        int i10;
        int iB;
        String strTrim;
        r rVar2 = rVar;
        int i11 = rVar2.i();
        int i12 = 0;
        boolean z10 = true;
        String str = null;
        boolean z11 = false;
        boolean z12 = false;
        int iA = -1;
        int iA2 = -1;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        int iA3 = -1;
        int iA4 = -1;
        boolean z16 = false;
        boolean z17 = false;
        while (i12 < i11) {
            String strD = rVar2.d(i12);
            String strK = rVar2.k(i12);
            if (strD.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strK;
                }
                for (i10 = 0; i10 < strK.length(); i10 = iB) {
                    int iB2 = com.squareup.okhttp.internal.http.d.b(strK, i10, "=,;");
                    String strTrim2 = strK.substring(i10, iB2).trim();
                    if (iB2 == strK.length() || strK.charAt(iB2) == ',' || strK.charAt(iB2) == ';') {
                        iB = iB2 + 1;
                        strTrim = null;
                    } else {
                        int iC = com.squareup.okhttp.internal.http.d.c(strK, iB2 + 1);
                        if (iC >= strK.length() || strK.charAt(iC) != '\"') {
                            iB = com.squareup.okhttp.internal.http.d.b(strK, iC, ",;");
                            strTrim = strK.substring(iC, iB).trim();
                        } else {
                            int i13 = iC + 1;
                            int iB3 = com.squareup.okhttp.internal.http.d.b(strK, i13, "\"");
                            strTrim = strK.substring(i13, iB3);
                            iB = iB3 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(strTrim2)) {
                        z11 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim2)) {
                        z12 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(strTrim2)) {
                            iA = com.squareup.okhttp.internal.http.d.a(strTrim, -1);
                        } else if ("s-maxage".equalsIgnoreCase(strTrim2)) {
                            iA2 = com.squareup.okhttp.internal.http.d.a(strTrim, -1);
                        } else if ("private".equalsIgnoreCase(strTrim2)) {
                            z13 = true;
                        } else if ("public".equalsIgnoreCase(strTrim2)) {
                            z14 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(strTrim2)) {
                            z15 = true;
                        } else if ("max-stale".equalsIgnoreCase(strTrim2)) {
                            iA3 = com.squareup.okhttp.internal.http.d.a(strTrim, Integer.MAX_VALUE);
                        } else if ("min-fresh".equalsIgnoreCase(strTrim2)) {
                            iA4 = com.squareup.okhttp.internal.http.d.a(strTrim, -1);
                        } else if ("only-if-cached".equalsIgnoreCase(strTrim2)) {
                            z16 = true;
                        } else if ("no-transform".equalsIgnoreCase(strTrim2)) {
                            z17 = true;
                        }
                    }
                }
                i12++;
                rVar2 = rVar;
            } else if (!strD.equalsIgnoreCase("Pragma")) {
                i12++;
                rVar2 = rVar;
            }
            z10 = false;
            while (i10 < strK.length()) {
            }
            i12++;
            rVar2 = rVar;
        }
        return new d(z11, z12, iA, iA2, z13, z14, z15, iA3, iA4, z16, z17, !z10 ? null : str);
    }

    public boolean b() {
        return this.f94695e;
    }

    public boolean c() {
        return this.f94696f;
    }

    public int d() {
        return this.f94693c;
    }

    public int e() {
        return this.f94698h;
    }

    public int f() {
        return this.f94699i;
    }

    public boolean g() {
        return this.f94697g;
    }

    public boolean h() {
        return this.f94691a;
    }

    public boolean i() {
        return this.f94692b;
    }

    public boolean j() {
        return this.f94701k;
    }

    public boolean k() {
        return this.f94700j;
    }

    public int m() {
        return this.f94694d;
    }

    public String toString() {
        String str = this.f94702l;
        if (str != null) {
            return str;
        }
        String strA = a();
        this.f94702l = strA;
        return strA;
    }

    private d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, String str) {
        this.f94691a = z10;
        this.f94692b = z11;
        this.f94693c = i10;
        this.f94694d = i11;
        this.f94695e = z12;
        this.f94696f = z13;
        this.f94697g = z14;
        this.f94698h = i12;
        this.f94699i = i13;
        this.f94700j = z15;
        this.f94701k = z16;
        this.f94702l = str;
    }

    private d(b bVar) {
        this.f94691a = bVar.f94703a;
        this.f94692b = bVar.f94704b;
        this.f94693c = bVar.f94705c;
        this.f94694d = -1;
        this.f94695e = false;
        this.f94696f = false;
        this.f94697g = false;
        this.f94698h = bVar.f94706d;
        this.f94699i = bVar.f94707e;
        this.f94700j = bVar.f94708f;
        this.f94701k = bVar.f94709g;
    }
}