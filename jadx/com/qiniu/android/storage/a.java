package com.qiniu.android.storage;

import com.qiniu.android.common.f;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: BaseUpload.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f94021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final String f94022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final byte[] f94023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final b0 f94024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final t f94025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final a0 f94026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final c f94027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final n f94028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final String f94029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final b f94030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.qiniu.android.http.metrics.b f94031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.qiniu.android.http.metrics.d f94032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f94033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ArrayList<com.qiniu.android.http.request.d> f94034n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected static final String f94019p = "resumable_v1";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static final String f94020q = "resumable_v2";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static final String f94018o = "form";

    /* JADX INFO: renamed from: com.qiniu.android.storage.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseUpload.java */
    class C1018a implements f.b {
        C1018a() {
        }

        @Override // com.qiniu.android.common.f.b
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.b bVar, com.qiniu.android.common.h hVar) {
            a.this.f94032l.l(bVar);
            if (eVar == null || !eVar.s() || hVar == null) {
                if (eVar == null) {
                    eVar = com.qiniu.android.http.e.i(-9, "can't get regions");
                }
                a.this.d(eVar, eVar.f93768l);
            } else {
                if (!a.this.n(hVar)) {
                    com.qiniu.android.http.e eVarI = com.qiniu.android.http.e.i(-4, "setup regions host fail, origin response:" + eVar);
                    a.this.d(eVarI, eVarI.f93768l);
                    return;
                }
                int iL = a.this.l();
                if (iL == 0) {
                    a.this.o();
                } else {
                    a.this.d(com.qiniu.android.http.e.i(iL, null), null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: BaseUpload.java */
    protected interface b {
        void a(com.qiniu.android.http.e eVar, String str, com.qiniu.android.http.metrics.d dVar, JSONObject jSONObject);
    }

    private a(b0 b0Var, byte[] bArr, String str, String str2, t tVar, a0 a0Var, c cVar, n nVar, String str3, b bVar) {
        this.f94024d = b0Var;
        this.f94023c = bArr;
        this.f94022b = str == null ? "?" : str;
        this.f94021a = str2;
        this.f94025e = tVar;
        this.f94026f = a0Var == null ? a0.a() : a0Var;
        this.f94027g = cVar;
        this.f94028h = nVar;
        this.f94029i = str3;
        this.f94030j = bVar;
        i();
    }

    private void j() {
        this.f94032l.c();
        c cVar = this.f94027g;
        cVar.f94057a.c(cVar, this.f94025e, new C1018a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n(com.qiniu.android.common.h hVar) {
        int i10 = 0;
        if (hVar == null || com.qiniu.android.utils.o.a(hVar.f93558b)) {
            return false;
        }
        ArrayList arrayList = hVar.f93558b;
        ArrayList<com.qiniu.android.http.request.d> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            com.qiniu.android.http.serverRegion.b bVar = new com.qiniu.android.http.serverRegion.b(this.f94027g);
            bVar.b((com.qiniu.android.common.g) obj);
            if (bVar.isValid()) {
                arrayList2.add(bVar);
            }
        }
        this.f94034n = arrayList2;
        this.f94032l.f93800c = arrayList2;
        return !arrayList2.isEmpty();
    }

    protected void c(com.qiniu.android.http.metrics.b bVar) {
        if (bVar == null) {
            return;
        }
        com.qiniu.android.http.metrics.b bVar2 = this.f94031k;
        if (bVar2 == null) {
            this.f94031k = bVar;
        } else {
            bVar2.e(bVar);
        }
    }

    protected void d(com.qiniu.android.http.e eVar, JSONObject jSONObject) {
        com.qiniu.android.http.metrics.d dVar;
        com.qiniu.android.http.metrics.d dVar2 = this.f94032l;
        if (dVar2 != null) {
            dVar2.a();
        }
        com.qiniu.android.http.metrics.b bVar = this.f94031k;
        if (bVar != null) {
            bVar.a();
        }
        com.qiniu.android.http.metrics.b bVar2 = this.f94031k;
        if (bVar2 != null && (dVar = this.f94032l) != null) {
            dVar.e(bVar2);
        }
        b bVar3 = this.f94030j;
        if (bVar3 != null) {
            bVar3.a(eVar, this.f94021a, this.f94032l, jSONObject);
        }
    }

    protected com.qiniu.android.http.request.d e() {
        com.qiniu.android.http.request.d dVar;
        if (this.f94034n == null) {
            return null;
        }
        synchronized (this) {
            try {
                dVar = this.f94033m < this.f94034n.size() ? this.f94034n.get(this.f94033m) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    protected com.qiniu.android.http.metrics.b f() {
        return this.f94031k;
    }

    protected com.qiniu.android.http.request.d g() {
        ArrayList<com.qiniu.android.http.request.d> arrayList = this.f94034n;
        if (arrayList == null || arrayList.size() == 0) {
            return null;
        }
        return this.f94034n.get(0);
    }

    abstract String h();

    protected void i() {
        this.f94033m = 0;
        this.f94032l = new com.qiniu.android.http.metrics.d(h());
    }

    protected void k(com.qiniu.android.http.request.d dVar) {
        if (dVar == null) {
            return;
        }
        ArrayList<com.qiniu.android.http.request.d> arrayList = this.f94034n;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            com.qiniu.android.http.request.d dVar2 = arrayList.get(i10);
            i10++;
            if (dVar.c(dVar2)) {
                return;
            }
        }
        this.f94034n.add(0, dVar);
    }

    protected int l() {
        return 0;
    }

    protected boolean m() {
        return true;
    }

    protected void o() {
        com.qiniu.android.http.metrics.b bVar = new com.qiniu.android.http.metrics.b(e());
        this.f94031k = bVar;
        bVar.c();
    }

    protected boolean p() {
        boolean z10 = false;
        if (this.f94034n == null) {
            return false;
        }
        synchronized (this) {
            try {
                int i10 = this.f94033m + 1;
                if (i10 < this.f94034n.size()) {
                    this.f94033m = i10;
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    @Deprecated
    protected boolean q() {
        com.qiniu.android.http.metrics.b bVar = this.f94031k;
        if (bVar != null) {
            bVar.a();
            this.f94032l.e(this.f94031k);
            this.f94031k = null;
        }
        boolean zP = p();
        if (zP) {
            o();
        }
        return zP;
    }

    protected boolean r(com.qiniu.android.http.e eVar) {
        if (eVar == null || eVar.s() || !eVar.f() || !this.f94027g.f94070n) {
            return false;
        }
        com.qiniu.android.http.metrics.b bVar = this.f94031k;
        if (bVar != null) {
            bVar.a();
            this.f94032l.e(this.f94031k);
            this.f94031k = null;
        }
        if (!m()) {
            return false;
        }
        if (!eVar.o() && !p()) {
            return false;
        }
        o();
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            j();
        } catch (Exception e10) {
            d(com.qiniu.android.http.e.i(-10, e10.getMessage()), null);
        }
    }

    protected a(b0 b0Var, String str, t tVar, a0 a0Var, c cVar, n nVar, String str2, b bVar) {
        this(b0Var, null, b0Var.c(), str, tVar, a0Var, cVar, nVar, str2, bVar);
    }

    protected a(byte[] bArr, String str, String str2, t tVar, a0 a0Var, c cVar, b bVar) {
        this(null, bArr, str2, str, tVar, a0Var, cVar, null, null, bVar);
    }
}