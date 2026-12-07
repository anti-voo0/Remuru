package com.qiniu.android.storage;

import com.qiniu.android.http.request.g;
import com.qiniu.android.storage.a;
import org.json.JSONObject;

/* JADX INFO: compiled from: FormUpload.java */
/* JADX INFO: loaded from: classes5.dex */
class f extends com.qiniu.android.storage.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f94110r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final q f94111s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private com.qiniu.android.http.request.g f94112t;

    /* JADX INFO: compiled from: FormUpload.java */
    class a implements i8.b {
        a() {
        }

        @Override // i8.b
        public void a(long j10, long j11) throws Throwable {
            f.this.f94111s.d(f.this.f94021a, j10, j11);
        }
    }

    /* JADX INFO: compiled from: FormUpload.java */
    class b implements g.w {
        b() {
        }

        @Override // com.qiniu.android.http.request.g.w
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, JSONObject jSONObject) {
            f.this.c(bVar);
            if (!eVar.s()) {
                if (f.this.r(eVar)) {
                    return;
                }
                f.this.d(eVar, jSONObject);
            } else {
                f.this.f94111s.c(f.this.f94021a, r0.f94023c.length);
                f.this.d(eVar, jSONObject);
            }
        }
    }

    protected f(byte[] bArr, String str, String str2, t tVar, a0 a0Var, c cVar, a.b bVar) {
        super(bArr, str, str2, tVar, a0Var, cVar, bVar);
        this.f94110r = true;
        this.f94111s = new q(this.f94026f.f94040e);
    }

    @Override // com.qiniu.android.storage.a
    String h() {
        return "form";
    }

    @Override // com.qiniu.android.storage.a
    protected void o() {
        super.o();
        com.qiniu.android.utils.q.k("key:" + com.qiniu.android.utils.w.k(this.f94021a) + " form上传");
        com.qiniu.android.http.request.g gVar = new com.qiniu.android.http.request.g(this.f94027g, this.f94026f, g(), e(), this.f94021a, this.f94025e);
        this.f94112t = gVar;
        gVar.n(this.f94023c, this.f94022b, this.f94110r, new a(), new b());
    }
}