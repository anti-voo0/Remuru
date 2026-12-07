package com.qiniu.android.storage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UploadBlock.java */
/* JADX INFO: loaded from: classes5.dex */
class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long f94260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f94261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f94262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<v> f94263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Long f94264e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f94265f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f94266g = null;

    u(long j10, int i10, int i11, int i12) {
        this.f94260a = j10;
        this.f94261b = i10;
        this.f94262c = i12;
        this.f94263d = d(i11);
    }

    static u a(JSONObject jSONObject) throws Exception {
        if (jSONObject == null) {
            return null;
        }
        long j10 = jSONObject.getLong("offset");
        int i10 = jSONObject.getInt("size");
        int i11 = jSONObject.getInt("index");
        long j11 = jSONObject.getLong("expired_at");
        String strOptString = jSONObject.optString("md5");
        String strOptString2 = jSONObject.optString("ctx");
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("uploadDataList");
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            v vVarC = v.c(jSONArray.getJSONObject(i12));
            if (vVarC != null) {
                arrayList.add(vVarC);
            }
        }
        u uVar = new u(j10, i10, i11, arrayList);
        uVar.f94264e = Long.valueOf(j11);
        uVar.f94265f = strOptString;
        uVar.f94266g = strOptString2;
        return uVar;
    }

    private ArrayList<v> d(int i10) {
        ArrayList<v> arrayList = new ArrayList<>();
        long j10 = 0;
        int i11 = 0;
        while (true) {
            int i12 = this.f94261b;
            if (j10 >= i12) {
                return arrayList;
            }
            int iMin = Math.min((int) (((long) i12) - j10), i10);
            arrayList.add(new v(j10, iMin, i11));
            j10 += (long) iMin;
            i11++;
        }
    }

    void b() {
        Iterator<v> it = this.f94263d.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    protected void c() {
        this.f94265f = null;
        this.f94266g = null;
        List<v> list = this.f94263d;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<v> it = this.f94263d.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    boolean e() {
        List<v> list = this.f94263d;
        if (list == null) {
            return true;
        }
        Iterator<v> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().e()) {
                return false;
            }
        }
        return true;
    }

    boolean f() {
        Long l10 = this.f94264e;
        return l10 == null || l10.longValue() == 0 || this.f94264e.longValue() - 7200 > com.qiniu.android.utils.z.b();
    }

    protected v g() {
        List<v> list = this.f94263d;
        if (list != null && list.size() != 0) {
            for (v vVar : this.f94263d) {
                if (vVar.f()) {
                    return vVar;
                }
            }
        }
        return null;
    }

    JSONObject h() throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("offset", Long.valueOf(this.f94260a));
        jSONObject.putOpt("size", Integer.valueOf(this.f94261b));
        jSONObject.putOpt("index", Integer.valueOf(this.f94262c));
        jSONObject.putOpt("expired_at", this.f94264e);
        jSONObject.putOpt("md5", this.f94265f);
        jSONObject.putOpt("ctx", this.f94266g);
        List<v> list = this.f94263d;
        if (list != null && list.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator<v> it = this.f94263d.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().h());
            }
            jSONObject.put("uploadDataList", jSONArray);
        }
        return jSONObject;
    }

    long i() {
        List<v> list = this.f94263d;
        long j10 = 0;
        if (list == null) {
            return 0L;
        }
        Iterator<v> it = list.iterator();
        while (it.hasNext()) {
            j10 += it.next().j();
        }
        return j10;
    }

    private u(long j10, int i10, int i11, List<v> list) {
        this.f94260a = j10;
        this.f94261b = i10;
        this.f94262c = i11;
        this.f94263d = list;
    }
}