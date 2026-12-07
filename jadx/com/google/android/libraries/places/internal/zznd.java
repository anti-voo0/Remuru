package com.google.android.libraries.places.internal;

import android.content.Context;
import com.google.common.base.j0;
import com.google.common.collect.m6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznd {
    private final Context zza;

    public zznd(Context context) {
        j0.F(context, "Context must not be null.");
        this.zza = context;
    }

    public final m6 zza() {
        Context context = this.zza;
        String packageName = context.getPackageName();
        String strZza = zzmn.zza(context.getPackageManager(), packageName);
        m6.b bVar = new m6.b();
        if (packageName != null) {
            bVar.i("X-Android-Package", packageName);
        }
        if (strZza != null) {
            bVar.i("X-Android-Cert", strZza);
        }
        return bVar.d();
    }
}