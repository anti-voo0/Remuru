package com.qiniu.android.storage;

import com.qiniu.android.storage.v;
import com.qiniu.android.utils.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UploadInfoV2.java */
/* JADX INFO: loaded from: classes5.dex */
class y extends w {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f94302k = "infoType";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f94303l = "UploadInfoV2";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f94304m = 1073741824;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f94305n = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f94306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.qiniu.android.utils.p<v> f94307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f94308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IOException f94309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f94310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Long f94311j;

    /* JADX INFO: compiled from: UploadInfoV2.java */
    class a implements p.a<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v[] f94312a;

        a(v[] vVarArr) {
            this.f94312a = vVarArr;
        }

        @Override // com.qiniu.android.utils.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(v vVar) {
            if (!vVar.f()) {
                return false;
            }
            this.f94312a[0] = vVar;
            return true;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV2.java */
    class b implements p.a<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f94314a;

        b(ArrayList arrayList) {
            this.f94314a = arrayList;
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(v vVar) {
            b(vVar);
            return false;
        }

        public boolean b(v vVar) {
            if (vVar.d() != v.b.Complete || com.qiniu.android.utils.w.d(vVar.f94271e)) {
                return false;
            }
            HashMap map = new HashMap();
            map.put("etag", vVar.f94271e);
            map.put("partNumber", Integer.valueOf(y.this.p(vVar)));
            this.f94314a.add(map);
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV2.java */
    class c implements p.a<v> {
        c() {
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(v vVar) {
            b(vVar);
            return false;
        }

        public boolean b(v vVar) {
            vVar.b();
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV2.java */
    class d implements p.a<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long[] f94317a;

        d(long[] jArr) {
            this.f94317a = jArr;
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(v vVar) {
            b(vVar);
            return false;
        }

        public boolean b(v vVar) {
            long[] jArr = this.f94317a;
            jArr[0] = jArr[0] + vVar.j();
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV2.java */
    class e implements p.a<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f94319a;

        e(boolean[] zArr) {
            this.f94319a = zArr;
        }

        @Override // com.qiniu.android.utils.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(v vVar) {
            if (vVar.e()) {
                return false;
            }
            this.f94319a[0] = false;
            return true;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV2.java */
    class f implements p.a<v> {
        f() {
        }

        @Override // com.qiniu.android.utils.p.a
        public /* bridge */ /* synthetic */ boolean a(v vVar) {
            b(vVar);
            return false;
        }

        public boolean b(v vVar) {
            vVar.a();
            return false;
        }
    }

    /* JADX INFO: compiled from: UploadInfoV2.java */
    class g implements p.a<v> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONArray f94322a;

        g(JSONArray jSONArray) {
            this.f94322a = jSONArray;
        }

        @Override // com.qiniu.android.utils.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean a(v vVar) {
            try {
                this.f94322a.put(vVar.h());
                return false;
            } catch (Exception unused) {
                return true;
            }
        }
    }

    private y(b0 b0Var, int i10, com.qiniu.android.utils.p<v> pVar) {
        super(b0Var);
        this.f94308g = false;
        this.f94309h = null;
        this.f94306e = i10;
        this.f94307f = pVar;
    }

    static y r(b0 b0Var, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String strOptString = jSONObject.optString("infoType");
            int i10 = jSONObject.getInt("dataSize");
            Long lValueOf = Long.valueOf(jSONObject.getLong("expireAt"));
            String strOptString2 = jSONObject.optString("uploadId");
            JSONArray jSONArray = jSONObject.getJSONArray("dataList");
            com.qiniu.android.utils.p pVar = new com.qiniu.android.utils.p(jSONArray.length(), 2);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                v vVarC = v.c(jSONArray.getJSONObject(i11));
                if (vVarC != null) {
                    pVar.add(vVarC);
                }
            }
            y yVar = new y(b0Var, i10, pVar);
            yVar.m(jSONObject);
            yVar.f94311j = lValueOf;
            yVar.f94310i = strOptString2;
            if ("UploadInfoV2".equals(strOptString) && b0Var.d().equals(yVar.e())) {
                return yVar;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private v s(v vVar) throws IOException {
        String str;
        if (vVar == null) {
            return null;
        }
        if (vVar.f94274h != null) {
            return vVar;
        }
        try {
            byte[] bArrK = k(vVar.f94268b, vVar.f94267a);
            if (bArrK == null || bArrK.length == 0) {
                return null;
            }
            String strA = com.qiniu.android.utils.r.a(bArrK);
            if (bArrK.length != vVar.f94268b || (str = vVar.f94270d) == null || !str.equals(strA)) {
                v vVar2 = new v(vVar.f94267a, bArrK.length, vVar.f94269c);
                vVar2.f94270d = strA;
                vVar = vVar2;
            }
            if (!com.qiniu.android.utils.w.d(vVar.f94271e)) {
                vVar.i(v.b.Complete);
                return vVar;
            }
            vVar.f94274h = bArrK;
            vVar.i(v.b.WaitToUpload);
            return vVar;
        } catch (IOException e10) {
            this.f94309h = e10;
            throw e10;
        }
    }

    private v u() {
        com.qiniu.android.utils.p<v> pVar = this.f94307f;
        if (pVar == null || pVar.size() == 0) {
            return null;
        }
        v[] vVarArr = {null};
        this.f94307f.b(new a(vVarArr));
        return vVarArr[0];
    }

    @Override // com.qiniu.android.storage.w
    void a() {
        this.f94307f.b(new f());
    }

    @Override // com.qiniu.android.storage.w
    void b() {
        this.f94311j = null;
        this.f94310i = null;
        this.f94307f.b(new c());
    }

    @Override // com.qiniu.android.storage.w
    boolean h() {
        if (!this.f94308g) {
            return false;
        }
        com.qiniu.android.utils.p<v> pVar = this.f94307f;
        if (pVar == null || pVar.size() == 0) {
            return true;
        }
        boolean[] zArr = {true};
        this.f94307f.b(new e(zArr));
        return zArr[0];
    }

    @Override // com.qiniu.android.storage.w
    boolean i(w wVar) {
        return super.i(wVar) && (wVar instanceof y) && this.f94306e == ((y) wVar).f94306e;
    }

    @Override // com.qiniu.android.storage.w
    boolean j() {
        Long l10;
        return g() && !com.qiniu.android.utils.w.d(this.f94310i) && (l10 = this.f94311j) != null && l10.longValue() - 7200 > com.qiniu.android.utils.z.b();
    }

    @Override // com.qiniu.android.storage.w
    boolean l() {
        this.f94308g = false;
        this.f94309h = null;
        return super.l();
    }

    @Override // com.qiniu.android.storage.w
    JSONObject n() {
        JSONObject jSONObjectN = super.n();
        try {
            jSONObjectN.put("infoType", "UploadInfoV2");
            jSONObjectN.put("dataSize", this.f94306e);
            jSONObjectN.put("expireAt", this.f94311j);
            jSONObjectN.put("uploadId", this.f94310i);
            com.qiniu.android.utils.p<v> pVar = this.f94307f;
            if (pVar != null && pVar.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                this.f94307f.b(new g(jSONArray));
                if (jSONArray.length() != this.f94307f.size()) {
                    return null;
                }
                jSONObjectN.put("dataList", jSONArray);
            }
            return jSONObjectN;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.qiniu.android.storage.w
    long o() {
        com.qiniu.android.utils.p<v> pVar = this.f94307f;
        if (pVar == null || pVar.size() == 0) {
            return 0L;
        }
        long[] jArr = {0};
        this.f94307f.b(new d(jArr));
        return jArr[0];
    }

    int p(v vVar) {
        return vVar.f94269c + 1;
    }

    List<Map<String, Object>> q() {
        String str = this.f94310i;
        if (str == null || str.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        this.f94307f.b(new b(arrayList));
        return arrayList;
    }

    v t() throws IOException {
        long j10;
        v vVarU = u();
        if (vVarU == null) {
            if (this.f94308g) {
                return null;
            }
            IOException iOException = this.f94309h;
            if (iOException != null) {
                throw iOException;
            }
            if (this.f94307f.size() > 0) {
                com.qiniu.android.utils.p<v> pVar = this.f94307f;
                v vVar = pVar.get(pVar.size() - 1);
                j10 = vVar.f94267a + ((long) vVar.f94268b);
            } else {
                j10 = 0;
            }
            vVarU = new v(j10, this.f94306e, this.f94307f.size());
        }
        try {
            v vVarS = s(vVarU);
            if (vVarS == null) {
                this.f94308g = true;
                int size = this.f94307f.size();
                int i10 = vVarU.f94269c;
                if (size > i10) {
                    this.f94307f = this.f94307f.subList(0, i10);
                    return vVarS;
                }
            } else {
                if (vVarS.f94269c == this.f94307f.size()) {
                    this.f94307f.add(vVarS);
                } else if (vVarS != vVarU) {
                    this.f94307f.set(vVarS.f94269c, vVarS);
                }
                if (vVarS.f94268b < vVarU.f94268b) {
                    this.f94308g = true;
                    int size2 = this.f94307f.size();
                    int i11 = vVarU.f94269c + 1;
                    if (size2 > i11) {
                        this.f94307f = this.f94307f.subList(0, i11);
                    }
                }
            }
            return vVarS;
        } catch (IOException e10) {
            this.f94309h = e10;
            throw e10;
        }
    }

    y(b0 b0Var, com.qiniu.android.storage.c cVar) {
        super(b0Var);
        this.f94308g = false;
        this.f94309h = null;
        this.f94306e = Math.min(cVar.f94058b, 1073741824);
        this.f94307f = new com.qiniu.android.utils.p<>(2, 2);
    }
}