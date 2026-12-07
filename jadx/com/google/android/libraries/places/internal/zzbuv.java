package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuv implements Runnable {
    final /* synthetic */ zzbvc zza;

    zzbuv(zzbvc zzbvcVar) {
        Objects.requireNonNull(zzbvcVar);
        this.zza = zzbvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        zzbvc zzbvcVar = this.zza;
        if (zzbvcVar.zzf().get() == zzbvi.zzh) {
            zzbvcVar.zzf().set(null);
        }
        zzbvi zzbviVar = zzbvcVar.zza;
        if (zzbviVar.zzH() != null) {
            Iterator it = zzbviVar.zzH().iterator();
            while (it.hasNext()) {
                ((zzbvb) it.next()).zze("Channel is forcefully shutdown", null);
            }
        }
        zzbvh zzbvhVarZzL = zzbviVar.zzL();
        zzbng zzbngVar = zzbvi.zzb;
        zzbvhVarZzL.zza(zzbngVar);
        synchronized (zzbvhVarZzL.zza) {
            arrayList = new ArrayList(zzbvhVarZzL.zzb);
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((zzbpc) arrayList.get(i10)).zzl(zzbngVar);
        }
        zzbvhVarZzL.zzd.zzK().zze(zzbngVar);
    }
}