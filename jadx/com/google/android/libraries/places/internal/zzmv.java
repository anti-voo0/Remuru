package com.google.android.libraries.places.internal;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@r5.c
public abstract class zzmv {
    public static zzmt zzd(Context context) {
        String packageName = context.getPackageName();
        int i10 = 0;
        try {
            i10 = context.getPackageManager().getPackageInfo(packageName, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        zzmr zzmrVar = new zzmr();
        zzmrVar.zza(packageName);
        zzmrVar.zzb(i10);
        zzmrVar.zzc(zzmu.PROGRAMMATIC_API);
        return zzmrVar;
    }

    public abstract String zza();

    public abstract int zzb();

    public abstract zzmu zzc();
}