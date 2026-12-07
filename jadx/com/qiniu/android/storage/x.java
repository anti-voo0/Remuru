package com.qiniu.android.storage;

import com.qiniu.android.storage.v;
import com.qiniu.android.utils.p;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UploadInfoV1.java */
/* JADX INFO: loaded from: classes5.dex */
class x extends w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f94280i = "infoType";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f94281j = "UploadInfoV1";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f94282k = 4194304;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f94283l = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f94284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.qiniu.android.utils.p<u> f94285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f94286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IOException f94287h;

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class a implements p.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f94288a;

        a(boolean[] zArr) {
            this.f94288a = zArr;
        }

        @Override // com.qiniu.android.utils.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(u uVar) {
            if (uVar.f()) {
                return false;
            }
            this.f94288a[0] = false;
            return true;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class b implements p.a<u> {
        b() {
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(u uVar) {
            b(uVar);
            return false;
        }

        public boolean b(u uVar) {
            uVar.c();
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class c implements p.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long[] f94291a;

        c(long[] jArr) {
            this.f94291a = jArr;
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(u uVar) {
            b(uVar);
            return false;
        }

        public boolean b(u uVar) {
            long[] jArr = this.f94291a;
            jArr[0] = jArr[0] + uVar.i();
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class d implements p.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f94293a;

        d(boolean[] zArr) {
            this.f94293a = zArr;
        }

        @Override // com.qiniu.android.utils.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(u uVar) {
            if (uVar.e()) {
                return false;
            }
            this.f94293a[0] = false;
            return true;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class e implements p.a<u> {
        e() {
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(u uVar) {
            b(uVar);
            return false;
        }

        public boolean b(u uVar) {
            uVar.b();
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class f implements p.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONArray f94296a;

        f(JSONArray jSONArray) {
            this.f94296a = jSONArray;
        }

        @Override // com.qiniu.android.utils.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(u uVar) {
            try {
                this.f94296a.put(uVar.h());
                return false;
            } catch (Exception unused) {
                return true;
            }
        }
    }

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class g implements p.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u[] f94298a;

        g(u[] uVarArr) {
            this.f94298a = uVarArr;
        }

        @Override // com.qiniu.android.utils.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(u uVar) {
            if (uVar.g() == null) {
                return false;
            }
            this.f94298a[0] = uVar;
            return true;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV1.java */
    class h implements p.a<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f94300a;

        h(ArrayList arrayList) {
            this.f94300a = arrayList;
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(u uVar) {
            b(uVar);
            return false;
        }

        public boolean b(u uVar) {
            String str = uVar.f94266g;
            if (com.qiniu.android.utils.w.d(str)) {
                return false;
            }
            this.f94300a.add(str);
            return false;
        }
    }

    private x(b0 b0Var, int i10, com.qiniu.android.utils.p<u> pVar) {
        super(b0Var);
        this.f94286g = false;
        this.f94287h = null;
        this.f94284e = i10;
        this.f94285f = pVar;
    }

    static x q(b0 b0Var, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("infoType");
            int i10 = jSONObject.getInt("dataSize");
            JSONArray jSONArray = jSONObject.getJSONArray("blockList");
            com.qiniu.android.utils.p pVar = new com.qiniu.android.utils.p(jSONArray.length(), 2);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                try {
                    u uVarA = u.a(jSONArray.getJSONObject(i11));
                    if (uVarA != null) {
                        pVar.add(uVarA);
                    }
                } catch (Exception unused) {
                }
            }
            x xVar = new x(b0Var, i10, pVar);
            xVar.m(jSONObject);
            if ("UploadInfoV1".equals(strOptString) && b0Var.d().equals(xVar.e())) {
                return xVar;
            }
            return null;
        } catch (JSONException unused2) {
            return null;
        }
    }

    private u s(u uVar) throws IOException {
        String str;
        if (uVar == null) {
            return null;
        }
        v vVarG = uVar.g();
        if (vVarG.d() == v.b.WaitToUpload && vVarG.f94274h != null) {
            return uVar;
        }
        byte[] bArrK = k(uVar.f94261b, uVar.f94260a);
        if (bArrK == null || bArrK.length == 0) {
            return null;
        }
        String strA = com.qiniu.android.utils.r.a(bArrK);
        if (bArrK.length != uVar.f94261b || (str = uVar.f94265f) == null || !str.equals(strA)) {
            u uVar2 = new u(uVar.f94260a, bArrK.length, this.f94284e, uVar.f94262c);
            uVar2.f94265f = strA;
            uVar = uVar2;
        }
        for (v vVar : uVar.f94263d) {
            v.b bVarD = vVar.d();
            v.b bVar = v.b.Complete;
            if (bVarD != bVar) {
                vVar.f94274h = com.qiniu.android.utils.c.a(bArrK, (int) vVar.f94267a, vVar.f94268b);
                vVar.i(v.b.WaitToUpload);
            } else {
                vVar.i(bVar);
            }
        }
        return uVar;
    }

    private u u() {
        com.qiniu.android.utils.p<u> pVar = this.f94285f;
        if (pVar == null || pVar.size() == 0) {
            return null;
        }
        u[] uVarArr = {null};
        this.f94285f.b(new g(uVarArr));
        return uVarArr[0];
    }

    @Override // com.qiniu.android.storage.w
    void a() {
        this.f94285f.b(new e());
    }

    @Override // com.qiniu.android.storage.w
    void b() {
        com.qiniu.android.utils.p<u> pVar = this.f94285f;
        if (pVar == null || pVar.size() == 0) {
            return;
        }
        this.f94285f.b(new b());
    }

    @Override // com.qiniu.android.storage.w
    boolean h() {
        if (!this.f94286g) {
            return false;
        }
        com.qiniu.android.utils.p<u> pVar = this.f94285f;
        if (pVar == null || pVar.size() == 0) {
            return true;
        }
        boolean[] zArr = {true};
        this.f94285f.b(new d(zArr));
        return zArr[0];
    }

    @Override // com.qiniu.android.storage.w
    boolean i(w wVar) {
        return super.i(wVar) && (wVar instanceof x) && this.f94284e == ((x) wVar).f94284e;
    }

    @Override // com.qiniu.android.storage.w
    boolean j() {
        if (!g()) {
            return false;
        }
        boolean[] zArr = {true};
        this.f94285f.b(new a(zArr));
        return zArr[0];
    }

    @Override // com.qiniu.android.storage.w
    boolean l() {
        this.f94286g = false;
        this.f94287h = null;
        return super.l();
    }

    @Override // com.qiniu.android.storage.w
    JSONObject n() {
        JSONObject jSONObjectN = super.n();
        try {
            jSONObjectN.put("infoType", "UploadInfoV1");
            jSONObjectN.put("dataSize", this.f94284e);
            com.qiniu.android.utils.p<u> pVar = this.f94285f;
            if (pVar != null && pVar.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                this.f94285f.b(new f(jSONArray));
                if (jSONArray.length() != this.f94285f.size()) {
                    return null;
                }
                jSONObjectN.put("blockList", jSONArray);
            }
            return jSONObjectN;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.qiniu.android.storage.w
    long o() {
        com.qiniu.android.utils.p<u> pVar = this.f94285f;
        if (pVar == null || pVar.size() == 0) {
            return 0L;
        }
        long[] jArr = {0};
        this.f94285f.b(new c(jArr));
        return jArr[0];
    }

    ArrayList<String> p() {
        com.qiniu.android.utils.p<u> pVar = this.f94285f;
        if (pVar == null || pVar.size() == 0) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        this.f94285f.b(new h(arrayList));
        return arrayList;
    }

    boolean r(v vVar) {
        return vVar.f94269c == 0;
    }

    u t() throws IOException {
        long j10;
        u uVarU = u();
        if (uVarU == null) {
            if (this.f94286g) {
                return null;
            }
            IOException iOException = this.f94287h;
            if (iOException != null) {
                throw iOException;
            }
            if (this.f94285f.size() > 0) {
                com.qiniu.android.utils.p<u> pVar = this.f94285f;
                u uVar = pVar.get(pVar.size() - 1);
                j10 = uVar.f94260a + ((long) uVar.f94261b);
            } else {
                j10 = 0;
            }
            uVarU = new u(j10, 4194304, this.f94284e, this.f94285f.size());
        }
        try {
            u uVarS = s(uVarU);
            if (uVarS == null) {
                this.f94286g = true;
                int size = this.f94285f.size();
                int i10 = uVarU.f94262c;
                if (size > i10) {
                    this.f94285f = this.f94285f.subList(0, i10);
                    return uVarS;
                }
            } else {
                if (uVarS.f94262c == this.f94285f.size()) {
                    this.f94285f.add(uVarS);
                } else if (uVarS != uVarU) {
                    this.f94285f.set(uVarS.f94262c, uVarS);
                }
                if (uVarS.f94261b < 4194304) {
                    this.f94286g = true;
                    int size2 = this.f94285f.size();
                    int i11 = uVarU.f94262c + 1;
                    if (size2 > i11) {
                        this.f94285f = this.f94285f.subList(0, i11);
                    }
                }
            }
            return uVarS;
        } catch (IOException e10) {
            this.f94287h = e10;
            throw e10;
        }
    }

    v v(u uVar) throws IOException {
        if (uVar == null) {
            return null;
        }
        return uVar.g();
    }

    x(b0 b0Var, com.qiniu.android.storage.c cVar) {
        int i10;
        super(b0Var);
        this.f94286g = false;
        this.f94287h = null;
        if (!cVar.f94066j && (i10 = cVar.f94058b) <= 4194304) {
            this.f94284e = i10;
        } else {
            this.f94284e = 4194304;
        }
        this.f94285f = new com.qiniu.android.utils.p<>(2, 2);
    }
}