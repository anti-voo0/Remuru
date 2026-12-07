package com.google.android.libraries.places.internal;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.m1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zziy {
    private final Context zza;

    @m1
    public zziy(Context context) {
        this.zza = context;
    }

    private final void zzc(zzbma zzbmaVar) {
        Context context = this.zza;
        String strZza = zzmn.zza(context.getPackageManager(), context.getPackageName());
        if (TextUtils.isEmpty(strZza)) {
            return;
        }
        zzblv zzblvVar = zzbma.zza;
        zzbmaVar.zzc(zzblw.zzc("X-Android-Package", zzblvVar), context.getPackageName());
        zzbmaVar.zzc(zzblw.zzc("X-Places-Android-Sdk", zzblvVar), "5.0.0");
        zzbmaVar.zzc(zzblw.zzc("X-Android-Cert", zzblvVar), strZza);
    }

    private static final void zzd(zzbma zzbmaVar, String str) {
        if (str.isEmpty()) {
            return;
        }
        zzbmaVar.zzc(zzblw.zzc("X-Goog-FieldMask", zzbma.zza), str);
    }

    public final zzbma zza(String str, String str2) {
        zzbma zzbmaVar = new zzbma();
        zzbmaVar.zzc(zzblw.zzc("X-Goog-Api-Key", zzbma.zza), str);
        zzc(zzbmaVar);
        zzd(zzbmaVar, str2);
        return zzbmaVar;
    }

    public final zzbma zzb(String str, String str2) {
        zzbma zzbmaVar = new zzbma();
        zzbmaVar.zzc(zzblw.zzc("Authorization", zzbma.zza), "Bearer ".concat(String.valueOf(str)));
        zzd(zzbmaVar, str2);
        zzc(zzbmaVar);
        return zzbmaVar;
    }
}