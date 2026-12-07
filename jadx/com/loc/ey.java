package com.loc;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import org.json.JSONObject;

/* JADX INFO: compiled from: AMapLocationServer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ey extends AMapLocation {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f92203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f92204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f92205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f92206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f92207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f92208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f92209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f92210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f92211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private JSONObject f92212m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f92213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f92214o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f92215p;

    public ey(String str) {
        super(str);
        this.f92203d = "";
        this.f92206g = null;
        this.f92207h = "";
        this.f92209j = "";
        this.f92210k = 0;
        this.f92211l = "new";
        this.f92212m = null;
        this.f92213n = "";
        this.f92204e = true;
        this.f92205f = String.valueOf(AMapLocationClientOption.GeoLanguage.DEFAULT);
        this.f92214o = "";
        this.f92215p = null;
    }

    private void i(String str) {
        this.f92213n = str;
    }

    public final String a() {
        return this.f92206g;
    }

    public final String b() {
        return this.f92207h;
    }

    public final int c() {
        return this.f92208i;
    }

    public final String d() {
        return this.f92209j;
    }

    public final String e() {
        return this.f92211l;
    }

    public final JSONObject f() {
        return this.f92212m;
    }

    public final String g() {
        return this.f92213n;
    }

    public final ey h() {
        String strG = g();
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        String[] strArrSplit = strG.split(",");
        if (strArrSplit.length != 3) {
            return null;
        }
        ey eyVar = new ey("");
        eyVar.setProvider(getProvider());
        eyVar.setLongitude(gd.c(strArrSplit[0]));
        eyVar.setLatitude(gd.c(strArrSplit[1]));
        eyVar.setAccuracy(gd.d(strArrSplit[2]));
        eyVar.setCityCode(getCityCode());
        eyVar.setAdCode(getAdCode());
        eyVar.setCountry(getCountry());
        eyVar.setProvince(getProvince());
        eyVar.setCity(getCity());
        eyVar.setTime(getTime());
        eyVar.e(e());
        eyVar.c(String.valueOf(c()));
        if (gd.a(eyVar)) {
            return eyVar;
        }
        return null;
    }

    public final String j() {
        return this.f92205f;
    }

    public final String k() {
        return this.f92215p;
    }

    public final int l() {
        return this.f92210k;
    }

    @Override // com.amap.api.location.AMapLocation
    public final JSONObject toJson(int i10) {
        try {
            JSONObject json = super.toJson(i10);
            if (i10 == 1) {
                json.put("retype", this.f92209j);
                json.put("cens", this.f92214o);
                json.put("coord", this.f92208i);
                json.put("mcell", this.f92213n);
                json.put("desc", this.f92203d);
                json.put("address", getAddress());
                if (this.f92212m != null && gd.a(json, "offpct")) {
                    json.put("offpct", this.f92212m.getString("offpct"));
                }
            } else if (i10 != 2 && i10 != 3) {
                return json;
            }
            json.put("type", this.f92211l);
            json.put("isReversegeo", this.f92204e);
            json.put("geoLanguage", this.f92205f);
            return json;
        } catch (Throwable th) {
            fv.a(th, "AmapLoc", "toStr");
            return null;
        }
    }

    @Override // com.amap.api.location.AMapLocation
    public final String toStr() {
        return toStr(1);
    }

    private void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split("\\*");
        int length = strArrSplit.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            String str2 = strArrSplit[i10];
            if (!TextUtils.isEmpty(str2)) {
                String[] strArrSplit2 = str2.split(",");
                setLongitude(gd.c(strArrSplit2[0]));
                setLatitude(gd.c(strArrSplit2[1]));
                setAccuracy(gd.e(strArrSplit2[2]));
                break;
            }
            i10++;
        }
        this.f92214o = str;
    }

    public final void a(int i10) {
        this.f92210k = i10;
    }

    public final void b(String str) {
        this.f92207h = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(String str) {
        int i10;
        if (TextUtils.isEmpty(str)) {
            i10 = -1;
        } else if (str.equals("0")) {
            i10 = 0;
        } else if (str.equals("1")) {
            i10 = 1;
        }
        this.f92208i = i10;
        super.setCoordType(this.f92208i == 0 ? "WGS84" : "GCJ02");
    }

    public final void d(String str) {
        this.f92209j = str;
    }

    public final void e(String str) {
        this.f92211l = str;
    }

    public final void f(String str) {
        this.f92205f = str;
    }

    public final void g(String str) {
        this.f92203d = str;
    }

    public final void h(String str) {
        this.f92215p = str;
    }

    public final boolean i() {
        return this.f92204e;
    }

    @Override // com.amap.api.location.AMapLocation
    public final String toStr(int i10) {
        JSONObject json;
        try {
            json = toJson(i10);
            json.put("nb", this.f92215p);
        } catch (Throwable th) {
            fv.a(th, "AMapLocation", "toStr part2");
            json = null;
        }
        if (json == null) {
            return null;
        }
        return json.toString();
    }

    public final void a(String str) {
        this.f92206g = str;
    }

    public final void b(JSONObject jSONObject) {
        try {
            fv.a(this, jSONObject);
            e(jSONObject.optString("type", this.f92211l));
            d(jSONObject.optString("retype", this.f92209j));
            j(jSONObject.optString("cens", this.f92214o));
            g(jSONObject.optString("desc", this.f92203d));
            c(jSONObject.optString("coord", String.valueOf(this.f92208i)));
            i(jSONObject.optString("mcell", this.f92213n));
            a(jSONObject.optBoolean("isReversegeo", this.f92204e));
            f(jSONObject.optString("geoLanguage", this.f92205f));
            if (gd.a(jSONObject, "poiid")) {
                setBuildingId(jSONObject.optString("poiid"));
            }
            if (gd.a(jSONObject, "pid")) {
                setBuildingId(jSONObject.optString("pid"));
            }
            if (gd.a(jSONObject, "floor")) {
                setFloor(jSONObject.optString("floor"));
            }
            if (gd.a(jSONObject, "flr")) {
                setFloor(jSONObject.optString("flr"));
            }
        } catch (Throwable th) {
            fv.a(th, "AmapLoc", "AmapLoc");
        }
    }

    public final void a(JSONObject jSONObject) {
        this.f92212m = jSONObject;
    }

    public final void a(boolean z10) {
        this.f92204e = z10;
    }
}