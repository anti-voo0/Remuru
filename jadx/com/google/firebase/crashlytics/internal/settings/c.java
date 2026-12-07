package com.google.firebase.crashlytics.internal.settings;

import android.text.TextUtils;
import androidx.camera.camera2.internal.o3;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsSpiCall.java */
/* JADX INFO: loaded from: classes5.dex */
class c implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f89251d = "X-CRASHLYTICS-GOOGLE-APP-ID";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f89252e = "X-CRASHLYTICS-API-CLIENT-TYPE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f89253f = "X-CRASHLYTICS-API-CLIENT-VERSION";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f89254g = "User-Agent";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f89255h = "Accept";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f89256i = "Crashlytics Android SDK/";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f89257j = "application/json";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f89258k = "android";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f89259l = "build_version";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f89260m = "display_version";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final String f89261n = "instance";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f89262o = "source";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f89263p = "X-CRASHLYTICS-DEVICE-MODEL";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final String f89264q = "X-CRASHLYTICS-OS-BUILD-VERSION";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f89265r = "X-CRASHLYTICS-OS-DISPLAY-VERSION";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final String f89266s = "X-CRASHLYTICS-INSTALLATION-ID";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g6.b f89268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.g f89269c;

    public c(String str, g6.b bVar) {
        this(str, bVar, com.google.firebase.crashlytics.internal.g.f());
    }

    private g6.a b(g6.a aVar, k kVar) {
        c(aVar, "X-CRASHLYTICS-GOOGLE-APP-ID", kVar.f89320a);
        aVar.d("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        aVar.d("X-CRASHLYTICS-API-CLIENT-VERSION", "19.0.3");
        aVar.d("Accept", "application/json");
        c(aVar, "X-CRASHLYTICS-DEVICE-MODEL", kVar.f89321b);
        c(aVar, "X-CRASHLYTICS-OS-BUILD-VERSION", kVar.f89322c);
        c(aVar, "X-CRASHLYTICS-OS-DISPLAY-VERSION", kVar.f89323d);
        c(aVar, "X-CRASHLYTICS-INSTALLATION-ID", kVar.f89324e.a().c());
        return aVar;
    }

    private void c(g6.a aVar, String str, String str2) {
        if (str2 != null) {
            aVar.d(str, str2);
        }
    }

    private JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e10) {
            this.f89269c.n("Failed to parse settings JSON from " + this.f89267a, e10);
            this.f89269c.m("Settings response " + str);
            return null;
        }
    }

    private Map<String, String> f(k kVar) {
        HashMap map = new HashMap();
        map.put("build_version", kVar.f89327h);
        map.put("display_version", kVar.f89326g);
        map.put("source", Integer.toString(kVar.f89328i));
        String str = kVar.f89325f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.l
    public JSONObject a(k kVar, boolean z10) {
        if (!z10) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapF = f(kVar);
            g6.a aVarD = d(mapF);
            b(aVarD, kVar);
            this.f89269c.b("Requesting settings from " + this.f89267a);
            this.f89269c.k("Settings query params were: " + mapF);
            return g(aVarD.c());
        } catch (IOException e10) {
            this.f89269c.e("Settings request failed.", e10);
            return null;
        }
    }

    protected g6.a d(Map<String, String> map) {
        g6.a aVarB = this.f89268b.b(this.f89267a, map);
        aVarB.d("User-Agent", "Crashlytics Android SDK/19.0.3");
        aVarB.d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
        return aVarB;
    }

    JSONObject g(g6.c cVar) {
        int iB = cVar.b();
        this.f89269c.k("Settings response code was: " + iB);
        if (h(iB)) {
            return e(cVar.a());
        }
        com.google.firebase.crashlytics.internal.g gVar = this.f89269c;
        StringBuilder sbA = o3.a("Settings request failed; (status: ", iB, ") from ");
        sbA.append(this.f89267a);
        gVar.d(sbA.toString());
        return null;
    }

    boolean h(int i10) {
        return i10 == 200 || i10 == 201 || i10 == 202 || i10 == 203;
    }

    c(String str, g6.b bVar, com.google.firebase.crashlytics.internal.g gVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f89269c = gVar;
        this.f89268b = bVar;
        this.f89267a = str;
    }
}