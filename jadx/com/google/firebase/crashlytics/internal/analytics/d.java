package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.g;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BreadcrumbAnalyticsEventReceiver.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements b, f6.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f88407b = "name";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88408c = "parameters";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88409d = "$A$:";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private f6.a f88410a;

    @o0
    private static String b(@o0 String str, @o0 Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // f6.b
    public void a(@q0 f6.a aVar) {
        this.f88410a = aVar;
        g.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.b
    public void onEvent(@o0 String str, @o0 Bundle bundle) {
        f6.a aVar = this.f88410a;
        if (aVar != null) {
            try {
                aVar.a("$A$:" + b(str, bundle));
            } catch (JSONException unused) {
                g.f().m("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}