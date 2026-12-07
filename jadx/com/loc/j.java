package com.loc;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: LastLocationManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static fm f92591b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static ba f92592e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static long f92593g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f92594a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    fm f92595c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    fm f92596d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f92597f = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f92598h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f92599i;

    public j(Context context) {
        this.f92599i = context.getApplicationContext();
    }

    private void e() {
        if (f92591b == null || gd.b() - f92593g > 180000) {
            fm fmVarF = f();
            f92593g = gd.b();
            if (fmVarF == null || !gd.a(fmVarF.a())) {
                return;
            }
            f92591b = fmVarF;
        }
    }

    private fm f() {
        Throwable th;
        fm fmVar;
        byte[] bArrB;
        byte[] bArrB2;
        String str = null;
        if (this.f92599i == null) {
            return null;
        }
        a();
        try {
            ba baVar = f92592e;
            if (baVar == null) {
                return null;
            }
            List listA = baVar.a("_id=1", fm.class);
            if (listA == null || listA.size() <= 0) {
                fmVar = null;
            } else {
                fmVar = (fm) listA.get(0);
                try {
                    byte[] bArrB3 = q.b(fmVar.c());
                    String str2 = (bArrB3 == null || bArrB3.length <= 0 || (bArrB2 = fk.b(bArrB3, this.f92594a)) == null || bArrB2.length <= 0) ? null : new String(bArrB2, "UTF-8");
                    byte[] bArrB4 = q.b(fmVar.b());
                    if (bArrB4 != null && bArrB4.length > 0 && (bArrB = fk.b(bArrB4, this.f92594a)) != null && bArrB.length > 0) {
                        str = new String(bArrB, "UTF-8");
                    }
                    fmVar.a(str);
                    str = str2;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (!TextUtils.isEmpty(str)) {
                AMapLocation aMapLocation = new AMapLocation("");
                fv.a(aMapLocation, new JSONObject(str));
                if (gd.b(aMapLocation)) {
                    fmVar.a(aMapLocation);
                }
            }
            return fmVar;
        } catch (Throwable th3) {
            th = th3;
            fmVar = null;
        }
        fv.a(th, "LastLocationManager", "readLastFix");
        return fmVar;
    }

    public final AMapLocation a(AMapLocation aMapLocation, String str, long j10) {
        boolean zA;
        if (aMapLocation == null) {
            return aMapLocation;
        }
        if (aMapLocation.getErrorCode() != 0 && aMapLocation.getLocationType() != 1 && aMapLocation.getErrorCode() != 7) {
            try {
                e();
                fm fmVar = f92591b;
                if (fmVar != null && fmVar.a() != null) {
                    if (TextUtils.isEmpty(str)) {
                        long jB = gd.b() - f92591b.d();
                        zA = jB >= 0 && jB <= j10;
                        aMapLocation.setTrustedLevel(3);
                    } else {
                        zA = gd.a(f92591b.b(), str);
                        aMapLocation.setTrustedLevel(2);
                    }
                    if (zA) {
                        AMapLocation aMapLocationA = f92591b.a();
                        try {
                            aMapLocationA.setLocationType(9);
                            aMapLocationA.setFixLastLocation(true);
                            aMapLocationA.setLocationDetail(aMapLocation.getLocationDetail());
                            return aMapLocationA;
                        } catch (Throwable th) {
                            th = th;
                            aMapLocation = aMapLocationA;
                            fv.a(th, "LastLocationManager", "fixLastLocation");
                            return aMapLocation;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return aMapLocation;
    }

    public final AMapLocation b() {
        e();
        fm fmVar = f92591b;
        if (fmVar != null && gd.a(fmVar.a())) {
            return f92591b.a();
        }
        return null;
    }

    public final void c() {
        try {
            d();
            this.f92597f = 0L;
            this.f92598h = false;
            this.f92595c = null;
            this.f92596d = null;
        } catch (Throwable th) {
            fv.a(th, "LastLocationManager", "destroy");
        }
    }

    public final void d() {
        fm fmVar;
        String strB;
        try {
            a();
            fm fmVar2 = this.f92595c;
            if (fmVar2 != null && gd.a(fmVar2.a()) && f92592e != null && (fmVar = this.f92595c) != this.f92596d && fmVar.d() == 0) {
                String str = this.f92595c.a().toStr();
                String strB2 = this.f92595c.b();
                this.f92596d = this.f92595c;
                if (TextUtils.isEmpty(str)) {
                    strB = null;
                } else {
                    String strB3 = q.b(fk.a(str.getBytes("UTF-8"), this.f92594a));
                    strB = TextUtils.isEmpty(strB2) ? null : q.b(fk.a(strB2.getBytes("UTF-8"), this.f92594a));
                    str = strB3;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                fm fmVar3 = new fm();
                fmVar3.b(str);
                fmVar3.a(gd.b());
                fmVar3.a(strB);
                f92592e.a(fmVar3, "_id=1");
                this.f92597f = gd.b();
                fm fmVar4 = f92591b;
                if (fmVar4 != null) {
                    fmVar4.a(gd.b());
                }
            }
        } catch (Throwable th) {
            fv.a(th, "LastLocationManager", "saveLastFix");
        }
    }

    public final void a() {
        if (this.f92598h) {
            return;
        }
        try {
            if (this.f92594a == null) {
                this.f92594a = fk.a("MD5", p.k());
            }
            if (f92592e == null) {
                f92592e = new ba(this.f92599i, ba.a(fn.class));
            }
        } catch (Throwable th) {
            fv.a(th, "LastLocationManager", "<init>:DBOperation");
        }
        this.f92598h = true;
    }

    public final boolean a(AMapLocation aMapLocation, String str) {
        if (this.f92599i != null && aMapLocation != null && gd.a(aMapLocation) && aMapLocation.getLocationType() != 2 && !aMapLocation.isMock() && !aMapLocation.isFixLastLocation()) {
            fm fmVar = new fm();
            fmVar.a(aMapLocation);
            if (aMapLocation.getLocationType() == 1) {
                fmVar.a((String) null);
            } else {
                fmVar.a(str);
            }
            try {
                f92591b = fmVar;
                f92593g = gd.b();
                this.f92595c = fmVar;
                fm fmVar2 = this.f92596d;
                if (fmVar2 != null && gd.a(fmVar2.a(), fmVar.a()) <= 500.0f) {
                    return false;
                }
                if (gd.b() - this.f92597f > 30000) {
                    return true;
                }
            } catch (Throwable th) {
                fv.a(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }
}