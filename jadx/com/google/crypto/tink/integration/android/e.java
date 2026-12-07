package com.google.crypto.tink.integration.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.crypto.tink.h1;
import com.google.crypto.tink.proto.q5;
import com.google.crypto.tink.proto.v2;
import com.google.crypto.tink.shaded.protobuf.u0;
import com.google.crypto.tink.subtle.x;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: SharedPrefKeysetReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f85887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f85888b;

    public e(Context context, String keysetName, String prefFilename) throws IOException {
        if (keysetName == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f85888b = keysetName;
        Context applicationContext = context.getApplicationContext();
        if (prefFilename == null) {
            this.f85887a = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        } else {
            this.f85887a = applicationContext.getSharedPreferences(prefFilename, 0);
        }
    }

    private byte[] b() throws IOException {
        try {
            String string = this.f85887a.getString(this.f85888b, null);
            if (string != null) {
                return x.a(string);
            }
            throw new FileNotFoundException(String.format("can't read keyset; the pref value %s does not exist", this.f85888b));
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", this.f85888b));
        }
    }

    @Override // com.google.crypto.tink.h1
    public v2 a() throws IOException {
        return v2.ma(b(), u0.d());
    }

    @Override // com.google.crypto.tink.h1
    public q5 read() throws IOException {
        return q5.ua(b(), u0.d());
    }
}