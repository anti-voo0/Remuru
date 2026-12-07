package com.loc;

import android.content.Context;
import com.loc.bu;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: LocNetManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class fq {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static fq f92388b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    bp f92389a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f92390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f92391d = fv.f92467i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f92392e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f92393f = 0;

    private fq(Context context) {
        this.f92389a = null;
        this.f92390c = null;
        try {
            r.a().a(context);
        } catch (Throwable unused) {
        }
        this.f92390c = context;
        this.f92389a = bp.a();
    }

    public final bv a(fr frVar) throws Throwable {
        if (this.f92392e) {
            frVar.a(bu.c.HTTPS);
        }
        return bp.a(frVar);
    }

    public static fq a(Context context) {
        if (f92388b == null) {
            f92388b = new fq(context);
        }
        return f92388b;
    }

    public final fr a(Context context, byte[] bArr, String str, String str2, boolean z10) {
        String str3;
        try {
            HashMap map = new HashMap(16);
            fr frVar = new fr(context, fv.c());
            try {
                map.put("Content-Type", "application/octet-stream");
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", "1");
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.5");
                map.put("KEY", m.f(context));
                map.put("enginever", fv.f92459a);
                String strA = o.a();
                String strA2 = o.a(context, strA, "key=" + m.f(context));
                map.put("ts", strA);
                map.put("scode", strA2);
                if (Double.valueOf(fv.f92459a).doubleValue() >= 5.3d) {
                    map.put("aps_s_src", "openapi");
                }
                map.put("encr", "1");
                frVar.b(map);
                String str4 = z10 ? "loc" : "locf";
                frVar.c(true);
                frVar.b(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.5", str4, 3));
                frVar.b(z10);
                frVar.c(str);
                frVar.d(str2);
                frVar.c(gd.a(bArr));
                frVar.a(w.a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put("policy", "3103");
                int i10 = this.f92393f;
                if (i10 == 0) {
                    map2.remove("custom");
                } else {
                    if (i10 != 1) {
                        str3 = i10 == 2 ? "language:en" : "language:cn";
                        map2.remove("custom");
                    }
                    map2.put("custom", str3);
                }
                frVar.a((Map<String, String>) map2);
                frVar.a(this.f92391d);
                frVar.b(this.f92391d);
                if (this.f92392e) {
                    frVar.a(bu.c.HTTPS);
                }
                return frVar;
            } catch (Throwable unused) {
                return frVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final String a(Context context, double d10, double d11) {
        String str;
        try {
            HashMap map = new HashMap(16);
            fr frVar = new fr(context, fv.c());
            map.clear();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Connection", "Keep-Alive");
            map.put("User-Agent", "AMAP_Location_SDK_Android 6.4.5");
            HashMap map2 = new HashMap(16);
            map2.put("custom", "26260A1F00020002");
            map2.put("key", m.f(context));
            int i10 = this.f92393f;
            if (i10 == 0) {
                map2.remove("language");
            } else {
                if (i10 != 1) {
                    str = i10 == 2 ? "en" : "zh-CN";
                    map2.remove("language");
                }
                map2.put("language", str);
            }
            map2.put("curLocationType", gd.m(this.f92390c) ? "coarseLoc" : "fineLoc");
            String strA = o.a();
            String strA2 = o.a(context, strA, y.b(map2));
            map2.put("ts", strA);
            map2.put("scode", strA2);
            frVar.b(("output=json&radius=1000&extensions=all&location=" + d11 + "," + d10).getBytes("UTF-8"));
            frVar.c(false);
            frVar.b(true);
            frVar.b(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "6.4.5", "loc", 3));
            frVar.a((Map<String, String>) map2);
            frVar.b(map);
            frVar.a(w.a(context));
            frVar.a(fv.f92467i);
            frVar.b(fv.f92467i);
            try {
                frVar.d("http://dualstack-arestapi.amap.com/v3/geocode/regeo");
                frVar.c("http://restsdk.amap.com/v3/geocode/regeo");
                if (this.f92392e) {
                    frVar.a(bu.c.HTTPS);
                }
                return new String(bp.a(frVar).f91808a, "utf-8");
            } catch (Throwable th) {
                fv.a(th, "LocNetManager", "post");
                return null;
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void a(long j10, boolean z10, int i10) {
        try {
            this.f92392e = z10;
            this.f92391d = Long.valueOf(j10).intValue();
            this.f92393f = i10;
        } catch (Throwable th) {
            fv.a(th, "LocNetManager", "setOption");
        }
    }
}