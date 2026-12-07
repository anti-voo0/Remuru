package com.loc;

import android.content.Context;
import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: compiled from: AAIDCreateRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ab extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f91486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f91487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f91488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f91489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f91490e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f91491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f91492g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f91493h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f91494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected byte[] f91495j;

    public ab(Context context) {
        super(context);
    }

    @Override // com.loc.bu
    public final byte[] d() {
        byte[] bArr = this.f91495j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "create");
            jSONObject.put("package_name", m.c(this.f91517k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", "Android");
            jSONObject.put("sdk_version", "4.3.13");
            String strA = ac.a();
            this.f91486a = strA;
            jSONObject.put("t1", strA);
            String strB = ac.b();
            this.f91487b = strB;
            jSONObject.put("t2", strB);
            String strC = ac.c();
            this.f91488c = strC;
            jSONObject.put("t3", strC);
            String strD = ac.d();
            this.f91489d = strD;
            jSONObject.put("s1", strD);
            String strE = ac.e();
            this.f91490e = strE;
            jSONObject.put("s2", strE);
            String strF = ac.f();
            this.f91491f = strF;
            jSONObject.put("s3", strF);
            String strG = ac.g();
            this.f91492g = strG;
            jSONObject.put("s4", strG);
            jSONObject.put("uuid", ac.a(this.f91517k));
            jSONObject.put("android_id", p.g());
            jSONObject.put("hostname", ac.h());
            String strT = p.t(this.f91517k);
            this.f91493h = strT;
            jSONObject.put("gaid", strT);
            String strE2 = p.e(this.f91517k);
            this.f91494i = strE2;
            jSONObject.put("oaid", strE2);
            this.f91495j = ac.a(y.d(jSONObject.toString().getBytes("utf-8")), y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.f91495j;
    }
}