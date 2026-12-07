package androidx.media3.datasource;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.o;
import androidx.media3.datasource.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DefaultDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
public final class w implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f50158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<m1> f50159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f50160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50164h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50165i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50166j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50167k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private o f50168l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f50153p = "rtmp";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f50154q = "udp";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f50155r = "data";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f50156s = "rawresource";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f50157t = "android.resource";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f50150m = "DefaultDataSource";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f50151n = "asset";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f50152o = "content";

    /* JADX INFO: compiled from: DefaultDataSource.java */
    public static final class a implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f50169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o.a f50170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private m1 f50171c;

        public a(Context context) {
            this(context, new z.b());
        }

        @Override // androidx.media3.datasource.o.a
        @androidx.media3.common.util.h1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public w a() {
            w wVar = new w(this.f50169a, this.f50170b.a());
            m1 m1Var = this.f50171c;
            if (m1Var != null) {
                wVar.k(m1Var);
            }
            return wVar;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public a d(@androidx.annotation.q0 m1 m1Var) {
            this.f50171c = m1Var;
            return this;
        }

        public a(Context context, o.a aVar) {
            this.f50169a = context.getApplicationContext();
            aVar.getClass();
            this.f50170b = aVar;
        }
    }

    @androidx.media3.common.util.h1
    public w(Context context, boolean z10) {
        this(context, null, 8000, 8000, z10);
    }

    private o A() {
        if (this.f50164h == null) {
            try {
                o oVar = (o) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                this.f50164h = oVar;
                u(oVar);
            } catch (ClassNotFoundException unused) {
                androidx.media3.common.util.c0.n("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e10) {
                throw new RuntimeException("Error instantiating RTMP extension", e10);
            }
            if (this.f50164h == null) {
                this.f50164h = this.f50160d;
            }
        }
        return this.f50164h;
    }

    private o B() {
        if (this.f50165i == null) {
            UdpDataSource udpDataSource = new UdpDataSource();
            this.f50165i = udpDataSource;
            u(udpDataSource);
        }
        return this.f50165i;
    }

    private void C(@androidx.annotation.q0 o oVar, m1 m1Var) {
        if (oVar != null) {
            oVar.k(m1Var);
        }
    }

    private void u(o oVar) {
        for (int i10 = 0; i10 < this.f50159c.size(); i10++) {
            oVar.k(this.f50159c.get(i10));
        }
    }

    private o v() {
        if (this.f50162f == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f50158b);
            this.f50162f = assetDataSource;
            u(assetDataSource);
        }
        return this.f50162f;
    }

    private o w() {
        if (this.f50163g == null) {
            ContentDataSource contentDataSource = new ContentDataSource(this.f50158b);
            this.f50163g = contentDataSource;
            u(contentDataSource);
        }
        return this.f50163g;
    }

    private o x() {
        if (this.f50166j == null) {
            m mVar = new m(false);
            this.f50166j = mVar;
            u(mVar);
        }
        return this.f50166j;
    }

    private o y() {
        if (this.f50161e == null) {
            FileDataSource fileDataSource = new FileDataSource(false);
            this.f50161e = fileDataSource;
            u(fileDataSource);
        }
        return this.f50161e;
    }

    private o z() {
        if (this.f50167k == null) {
            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(this.f50158b);
            this.f50167k = rawResourceDataSource;
            u(rawResourceDataSource);
        }
        return this.f50167k;
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public long a(v vVar) throws IOException {
        com.google.common.base.j0.g0(this.f50168l == null);
        String scheme = vVar.f50129a.getScheme();
        if (r1.s1(vVar.f50129a)) {
            String path = vVar.f50129a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                this.f50168l = y();
            } else {
                this.f50168l = v();
            }
        } else if ("asset".equals(scheme)) {
            this.f50168l = v();
        } else if ("content".equals(scheme)) {
            this.f50168l = w();
        } else if ("rtmp".equals(scheme)) {
            this.f50168l = A();
        } else if ("udp".equals(scheme)) {
            this.f50168l = B();
        } else if ("data".equals(scheme)) {
            this.f50168l = x();
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            this.f50168l = z();
        } else {
            this.f50168l = this.f50160d;
        }
        return this.f50168l.a(vVar);
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public Map<String, List<String>> b() {
        o oVar = this.f50168l;
        return oVar == null ? Collections.EMPTY_MAP : oVar.b();
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public void close() throws IOException {
        o oVar = this.f50168l;
        if (oVar != null) {
            try {
                oVar.close();
            } finally {
                this.f50168l = null;
            }
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public Uri getUri() {
        o oVar = this.f50168l;
        if (oVar == null) {
            return null;
        }
        return oVar.getUri();
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    public void k(m1 m1Var) {
        m1Var.getClass();
        this.f50160d.k(m1Var);
        this.f50159c.add(m1Var);
        C(this.f50161e, m1Var);
        C(this.f50162f, m1Var);
        C(this.f50163g, m1Var);
        C(this.f50164h, m1Var);
        C(this.f50165i, m1Var);
        C(this.f50166j, m1Var);
        C(this.f50167k, m1Var);
    }

    @Override // androidx.media3.common.b0
    @androidx.media3.common.util.h1
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        o oVar = this.f50168l;
        oVar.getClass();
        return oVar.read(bArr, i10, i11);
    }

    @androidx.media3.common.util.h1
    public w(Context context, @androidx.annotation.q0 String str, boolean z10) {
        this(context, str, 8000, 8000, z10);
    }

    @androidx.media3.common.util.h1
    public w(Context context, @androidx.annotation.q0 String str, int i10, int i11, boolean z10) {
        z.b bVar = new z.b();
        bVar.l(str);
        bVar.e(i10);
        bVar.j(i11);
        bVar.d(z10);
        this(context, bVar.a());
    }

    @androidx.media3.common.util.h1
    public w(Context context, o oVar) {
        this.f50158b = context.getApplicationContext();
        oVar.getClass();
        this.f50160d = oVar;
        this.f50159c = new ArrayList();
    }
}