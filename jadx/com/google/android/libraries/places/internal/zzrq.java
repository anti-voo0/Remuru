package com.google.android.libraries.places.internal;

import android.os.Trace;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzrq {
    static void zza(zzrr zzrrVar) {
        zzc(zzrrVar);
        Trace.beginSection(zzrrVar.zzd());
        String strZze = zzrrVar.zze();
        int i10 = zzrd.zzb;
        if (strZze.length() > 127) {
            strZze = strZze.substring(0, 127);
        }
        Trace.beginSection(strZze);
    }

    static void zzb(zzrr zzrrVar) {
        zzc(zzrrVar);
        Trace.endSection();
        Trace.endSection();
    }

    private static boolean zzc(zzrr zzrrVar) {
        return zzrrVar.zza() != Thread.currentThread();
    }
}