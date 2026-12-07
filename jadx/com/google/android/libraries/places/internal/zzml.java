package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import com.google.android.libraries.places.api.auth.PlacesAppCheckTokenProvider;
import com.google.common.base.j0;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzml {

    @q0
    private volatile String zza;

    @q0
    private volatile Locale zzb;
    private volatile boolean zzc;

    @q0
    private PlacesAppCheckTokenProvider zzd;

    public final synchronized void zza(String str, @q0 Locale locale) {
        j0.F(str, "API Key must not be null.");
        j0.e(!str.isEmpty(), "API Key must not be empty.");
        this.zza = str;
        this.zzb = locale;
        this.zzc = false;
    }

    public final synchronized void zzb(String str, @q0 Locale locale) {
        zza(str, locale);
        this.zzc = true;
    }

    public final synchronized boolean zzc() {
        return this.zza != null;
    }

    public final void zzd(PlacesAppCheckTokenProvider placesAppCheckTokenProvider) {
        if (this.zzd == null) {
            this.zzd = placesAppCheckTokenProvider;
        }
    }

    public final synchronized void zze() {
        this.zza = null;
        this.zzb = null;
        this.zzc = false;
        this.zzd = null;
    }

    public final synchronized String zzf() {
        j0.h0(zzc(), "ApiConfig must be initialized.");
        this.zza.getClass();
        return this.zza;
    }

    public final synchronized Locale zzg() {
        try {
            j0.h0(zzc(), "ApiConfig must be initialized.");
        } catch (Throwable th) {
            throw th;
        }
        return this.zzb == null ? Locale.getDefault() : this.zzb;
    }

    public final boolean zzh() {
        return this.zzc;
    }

    @q0
    public final PlacesAppCheckTokenProvider zzi() {
        j0.h0(zzc(), "ApiConfig must be initialized.");
        return this.zzd;
    }
}