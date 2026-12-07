package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.ArrayList;
import tb.g;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.c
final class zzbpt {
    private ArrayList zza = new ArrayList();
    private volatile zzbjj zzb = zzbjj.IDLE;

    zzbpt() {
    }

    final void zza(@g zzbjj zzbjjVar) {
        j0.F(zzbjjVar, "newState");
        if (this.zzb == zzbjjVar || this.zzb == zzbjj.SHUTDOWN) {
            return;
        }
        this.zzb = zzbjjVar;
        if (this.zza.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.zza;
        this.zza = new ArrayList();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }
}