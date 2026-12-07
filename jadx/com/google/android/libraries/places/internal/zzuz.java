package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzuz {
    private static final zzuv zza = new zzux();
    private static final zzuu zzb = new zzuy();

    public static zzus zza(Set set) {
        zzus zzusVar = new zzus(zza, null);
        zzusVar.zza(zzb);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzusVar.zzb((zztr) it.next());
        }
        return zzusVar;
    }
}