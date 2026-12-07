package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbt {
    static {
        Logger.getLogger(zzcbt.class.getName());
    }

    private zzcbt() {
    }

    public static zzbma zza(List list) {
        return zzbks.zzb(zzc(list));
    }

    public static zzbma zzb(List list) {
        return zzbks.zzb(zzc(list));
    }

    private static byte[][] zzc(List list) {
        int size = list.size();
        byte[][] bArr = new byte[size + size][];
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            zzcco zzccoVar = (zzcco) it.next();
            bArr[i10] = zzccoVar.zzf.zzk();
            bArr[i10 + 1] = zzccoVar.zzg.zzk();
            i10 += 2;
        }
        return zzbzw.zzb(bArr);
    }
}