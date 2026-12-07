package com.google.crypto.tink.integration.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.crypto.tink.i1;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.v2;
import com.google.crypto.tink.subtle.x;
import java.io.IOException;

/* JADX INFO: compiled from: SharedPrefKeysetWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences.Editor f85889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85890b;

    public f(Context context, String keysetName, String prefFileName) {
        if (keysetName == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f85890b = keysetName;
        Context applicationContext = context.getApplicationContext();
        if (prefFileName == null) {
            this.f85889a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f85889a = applicationContext.getSharedPreferences(prefFileName, 0).edit();
        }
    }

    @Override // com.google.crypto.tink.i1
    public void a(q5 keyset) throws IOException {
        if (!this.f85889a.putString(this.f85890b, x.b(keyset.o0())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // com.google.crypto.tink.i1
    public void b(v2 keyset) throws IOException {
        if (!this.f85889a.putString(this.f85890b, x.b(keyset.o0())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}