package com.qiniu.android.storage;

import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UploadInfo.java */
/* JADX INFO: loaded from: classes5.dex */
abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f94276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f94277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f94278c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b0 f94279d;

    w(b0 b0Var) {
        this.f94277b = -1L;
        this.f94279d = b0Var;
        this.f94277b = b0Var.e();
        this.f94276a = b0Var.d() != null ? b0Var.d() : "";
    }

    abstract void a();

    abstract void b();

    void c() {
        this.f94279d.a();
    }

    boolean d() {
        return this.f94279d.b();
    }

    String e() {
        return this.f94276a;
    }

    long f() {
        return this.f94279d.e();
    }

    boolean g() {
        return this.f94279d != null;
    }

    abstract boolean h();

    boolean i(w wVar) {
        if (wVar == null || !this.f94276a.equals(wVar.f94276a)) {
            return false;
        }
        long j10 = wVar.f94277b;
        if (j10 <= -1) {
            return true;
        }
        long j11 = this.f94277b;
        return j11 <= -1 || j10 == j11;
    }

    boolean j() {
        return g();
    }

    byte[] k(int i10, long j10) throws IOException {
        byte[] bArrG;
        b0 b0Var = this.f94279d;
        if (b0Var == null) {
            throw new IOException("file is not exist");
        }
        synchronized (b0Var) {
            bArrG = this.f94279d.g(i10, j10);
        }
        if (bArrG.length == i10 && bArrG.length != 0) {
            return bArrG;
        }
        this.f94277b = j10 + ((long) bArrG.length);
        return bArrG;
    }

    boolean l() {
        return this.f94279d.h();
    }

    void m(JSONObject jSONObject) {
        try {
            this.f94277b = jSONObject.getLong("sourceSize");
            this.f94276a = jSONObject.optString("sourceId");
        } catch (JSONException unused) {
        }
    }

    JSONObject n() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sourceId", this.f94276a);
            jSONObject.put("sourceSize", f());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    abstract long o();
}