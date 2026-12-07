package com.loc;

import android.content.Context;
import android.os.Build;
import org.json.JSONObject;

/* JADX INFO: compiled from: AAIDRemapRequest.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ae extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f91502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f91503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f91504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f91505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f91506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f91507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f91508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f91509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f91510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected byte[] f91511j;

    public ae(Context context) {
        super(context);
    }

    @Override // com.loc.bu
    public final byte[] d() {
        byte[] bArr = this.f91511j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "remap");
            jSONObject.put("package_name", m.c(this.f91517k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", "Android");
            jSONObject.put("sdk_version", "4.3.13");
            String strA = ac.a();
            this.f91502a = strA;
            jSONObject.put("t1", strA);
            jSONObject.put("old_t1", z.g(this.f91517k));
            String strB = ac.b();
            this.f91503b = strB;
            jSONObject.put("t2", strB);
            jSONObject.put("old_t2", z.h(this.f91517k));
            String strC = ac.c();
            this.f91504c = strC;
            jSONObject.put("t3", strC);
            jSONObject.put("old_t3", z.i(this.f91517k));
            String strD = ac.d();
            this.f91505d = strD;
            jSONObject.put("s1", strD);
            jSONObject.put("old_s1", z.j(this.f91517k));
            String strE = ac.e();
            this.f91506e = strE;
            jSONObject.put("s2", strE);
            jSONObject.put("old_s2", z.k(this.f91517k));
            String strF = ac.f();
            this.f91507f = strF;
            jSONObject.put("s3", strF);
            jSONObject.put("old_s3", z.l(this.f91517k));
            String strG = ac.g();
            this.f91508g = strG;
            jSONObject.put("s4", strG);
            jSONObject.put("old_s4", z.m(this.f91517k));
            jSONObject.put("uuid", ac.a(this.f91517k));
            jSONObject.put("android_id", p.g());
            jSONObject.put("hostname", ac.h());
            String strT = p.t(this.f91517k);
            this.f91509h = strT;
            jSONObject.put("gaid", strT);
            jSONObject.put("old_gaid", z.n(this.f91517k));
            String strE2 = p.e(this.f91517k);
            this.f91510i = strE2;
            jSONObject.put("oaid", strE2);
            jSONObject.put("old_oaid", z.b(this.f91517k));
            jSONObject.put("aaid", z.c(this.f91517k));
            jSONObject.put("resetToken", z.f(this.f91517k));
            jSONObject.put("uabc", z.e(this.f91517k));
            this.f91511j = ac.a(y.d(jSONObject.toString().getBytes("utf-8")), y.c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.f91511j;
    }
}