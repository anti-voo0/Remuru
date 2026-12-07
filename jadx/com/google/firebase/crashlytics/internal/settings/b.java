package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.z;
import com.google.firebase.crashlytics.internal.settings.d;
import com.tencent.mmkv.MMKV;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsJsonTransform.java */
/* JADX INFO: loaded from: classes5.dex */
class b implements i {
    b() {
    }

    static d b(z zVar) {
        return new d(zVar.a() + ((long) 3600000), new d.b(8, 4), new d.a(true, false, false), 0, MMKV.f95337o, 10.0d, 1.2d, 60);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.i
    public d a(z zVar, JSONObject jSONObject) {
        return b(zVar);
    }
}