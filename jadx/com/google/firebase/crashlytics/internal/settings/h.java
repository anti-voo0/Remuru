package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsJsonParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f89319a;

    h(z zVar) {
        this.f89319a = zVar;
    }

    private static i a(int i10) {
        if (i10 == 3) {
            return new m();
        }
        com.google.firebase.crashlytics.internal.g.f().d("Could not determine SettingsJsonTransform for settings version " + i10 + ". Using default settings values.");
        return new b();
    }

    public d b(JSONObject jSONObject) throws JSONException {
        return a(jSONObject.getInt("settings_version")).a(this.f89319a, jSONObject);
    }
}