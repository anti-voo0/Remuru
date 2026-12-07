package androidx.media3.datasource;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DataSpec.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f50122l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f50123m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f50124n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f50125o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f50126p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f50127q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f50128r = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f50129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f50130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f50131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    public final byte[] f50132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f50133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public final long f50134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f50135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f50136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    public final String f50137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f50138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    public final Object f50139k;

    /* JADX INFO: compiled from: DataSpec.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private Uri f50140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f50141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f50142c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private byte[] f50143d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<String, String> f50144e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f50145f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f50146g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.q0
        private String f50147h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f50148i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.q0
        private Object f50149j;

        public v a() {
            com.google.common.base.j0.F(this.f50140a, "The uri must be set.");
            return new v(this.f50140a, this.f50141b, this.f50142c, this.f50143d, this.f50144e, this.f50145f, this.f50146g, this.f50147h, this.f50148i, this.f50149j);
        }

        @y5.a
        public b b(@androidx.annotation.q0 Object obj) {
            this.f50149j = obj;
            return this;
        }

        @y5.a
        public b c(int i10) {
            this.f50148i = i10;
            return this;
        }

        @y5.a
        public b d(@androidx.annotation.q0 byte[] bArr) {
            this.f50143d = bArr;
            return this;
        }

        @y5.a
        public b e(int i10) {
            this.f50142c = i10;
            return this;
        }

        @y5.a
        public b f(Map<String, String> map) {
            this.f50144e = map;
            return this;
        }

        @y5.a
        public b g(@androidx.annotation.q0 String str) {
            this.f50147h = str;
            return this;
        }

        @y5.a
        public b h(long j10) {
            this.f50146g = j10;
            return this;
        }

        @y5.a
        public b i(long j10) {
            this.f50145f = j10;
            return this;
        }

        @y5.a
        public b j(Uri uri) {
            this.f50140a = uri;
            return this;
        }

        @y5.a
        public b k(String str) {
            this.f50140a = Uri.parse(str);
            return this;
        }

        @y5.a
        public b l(long j10) {
            this.f50141b = j10;
            return this;
        }

        public b() {
            this.f50142c = 1;
            this.f50144e = Collections.EMPTY_MAP;
            this.f50146g = -1L;
        }

        private b(v vVar) {
            this.f50140a = vVar.f50129a;
            this.f50141b = vVar.f50130b;
            this.f50142c = vVar.f50131c;
            this.f50143d = vVar.f50132d;
            this.f50144e = vVar.f50133e;
            this.f50145f = vVar.f50135g;
            this.f50146g = vVar.f50136h;
            this.f50147h = vVar.f50137i;
            this.f50148i = vVar.f50138j;
            this.f50149j = vVar.f50139k;
        }
    }

    /* JADX INFO: compiled from: DataSpec.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: DataSpec.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    static {
        androidx.media3.common.e1.a("media3.datasource");
    }

    public static String c(int i10) {
        if (i10 == 1) {
            return "GET";
        }
        if (i10 == 2) {
            return "POST";
        }
        if (i10 == 3) {
            return "HEAD";
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f50131c);
    }

    public boolean d(int i10) {
        return (this.f50138j & i10) == i10;
    }

    public v e(long j10) {
        long j11 = this.f50136h;
        return f(j10, j11 != -1 ? j11 - j10 : -1L);
    }

    public v f(long j10, long j11) {
        return (j10 == 0 && this.f50136h == j11) ? this : new v(this.f50129a, this.f50130b, this.f50131c, this.f50132d, this.f50133e, this.f50135g + j10, j11, this.f50137i, this.f50138j, this.f50139k);
    }

    public v g(Map<String, String> map) {
        HashMap map2 = new HashMap(this.f50133e);
        map2.putAll(map);
        return new v(this.f50129a, this.f50130b, this.f50131c, this.f50132d, map2, this.f50135g, this.f50136h, this.f50137i, this.f50138j, this.f50139k);
    }

    public v h(Map<String, String> map) {
        return new v(this.f50129a, this.f50130b, this.f50131c, this.f50132d, map, this.f50135g, this.f50136h, this.f50137i, this.f50138j, this.f50139k);
    }

    public v i(Uri uri) {
        return new v(uri, this.f50130b, this.f50131c, this.f50132d, this.f50133e, this.f50135g, this.f50136h, this.f50137i, this.f50138j, this.f50139k);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("DataSpec[");
        sb2.append(c(this.f50131c));
        sb2.append(" ");
        sb2.append(this.f50129a);
        sb2.append(", ");
        sb2.append(this.f50135g);
        sb2.append(", ");
        sb2.append(this.f50136h);
        sb2.append(", ");
        sb2.append(this.f50137i);
        sb2.append(", ");
        return android.support.v4.media.b.a(sb2, this.f50138j, "]");
    }

    public v(Uri uri) {
        this(uri, 0L, -1L, null);
    }

    public v(Uri uri, long j10, long j11) {
        this(uri, j10, j11, null);
    }

    @Deprecated
    public v(Uri uri, long j10, long j11, @androidx.annotation.q0 String str) {
        this(uri, 0L, 1, null, Collections.EMPTY_MAP, j10, j11, str, 0, null);
    }

    private v(Uri uri, long j10, int i10, @androidx.annotation.q0 byte[] bArr, Map<String, String> map, long j11, long j12, @androidx.annotation.q0 String str, int i11, @androidx.annotation.q0 Object obj) {
        byte[] bArr2 = bArr;
        long j13 = j10 + j11;
        com.google.common.base.j0.d(j13 >= 0);
        com.google.common.base.j0.d(j11 >= 0);
        com.google.common.base.j0.d(j12 > 0 || j12 == -1);
        uri.getClass();
        this.f50129a = uri;
        this.f50130b = j10;
        this.f50131c = i10;
        this.f50132d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.f50133e = Collections.unmodifiableMap(new HashMap(map));
        this.f50135g = j11;
        this.f50134f = j13;
        this.f50136h = j12;
        this.f50137i = str;
        this.f50138j = i11;
        this.f50139k = obj;
    }
}