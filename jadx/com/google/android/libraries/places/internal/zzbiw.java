package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbiw {
    public static zzbip zza(zzbip zzbipVar, List list) {
        j0.F(zzbipVar, "channel");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzbipVar = new zzbiv(zzbipVar, (zzbiu) it.next(), null);
        }
        return zzbipVar;
    }
}