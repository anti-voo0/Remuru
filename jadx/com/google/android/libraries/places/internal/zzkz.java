package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import androidx.annotation.q0;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzkz extends zzgg {

    @q0
    private final Locale zza;
    private final String zzb;
    private final zznd zzc;

    protected zzkz(zzmm zzmmVar, @q0 Locale locale, String str, zznd zzndVar) {
        super(zzmmVar);
        this.zza = locale;
        this.zzb = str;
        this.zzc = zzndVar;
    }

    protected static void zzg(Map map, String str, @q0 Object obj, @q0 Object obj2) {
        String string = obj != null ? obj.toString() : null;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        map.put(str, string);
    }

    @Override // com.google.android.libraries.places.internal.zzgg
    protected final Map zzc() {
        HashMap map = new HashMap();
        map.putAll(this.zzc.zza());
        map.put("X-Places-Android-Sdk", "5.0.0");
        return map;
    }

    @Override // com.google.android.libraries.places.internal.zzgg
    protected final String zzd() {
        zzll zzllVar = new zzll(zzf(), this.zzb);
        zzllVar.zza(this.zza);
        zzllVar.zzb(zze());
        return zzllVar.zzc();
    }

    protected abstract Map zze();

    protected abstract String zzf();
}