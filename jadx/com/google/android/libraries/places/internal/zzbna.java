package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbna implements Comparator {
    final /* synthetic */ zzbnb zza;

    zzbna(zzbnb zzbnbVar) {
        this.zza = zzbnbVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzbnb zzbnbVar = this.zza;
        zzbnbVar.zza(obj);
        zzbnbVar.zza(obj2);
        return obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}