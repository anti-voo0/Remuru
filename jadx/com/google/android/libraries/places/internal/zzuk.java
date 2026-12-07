package com.google.android.libraries.places.internal;

import org.apache.commons.io.j;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzuk {
    public static /* synthetic */ boolean zza(int i10, zzti zztiVar, StringBuilder sb2) {
        if (i10 - 1 != 0 || zztiVar == zzti.zza) {
            return false;
        }
        sb2.append(zztiVar.zza());
        sb2.append(j.f116242a);
        sb2.append(zztiVar.zzb());
        sb2.append(':');
        sb2.append(zztiVar.zzc());
        return true;
    }
}