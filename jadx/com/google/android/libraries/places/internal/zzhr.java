package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzhr implements zzcdy {
    final List zza;
    final /* synthetic */ m2 zzb;

    zzhr(zzhs zzhsVar, m2 m2Var) {
        this.zzb = m2Var;
        Objects.requireNonNull(zzhsVar);
        this.zza = new ArrayList();
    }

    @Override // com.google.android.libraries.places.internal.zzcdy
    public final void zza(Throwable th) {
        this.zzb.setException(th);
    }

    @Override // com.google.android.libraries.places.internal.zzcdy
    public final void zzb() {
        List<zzavp> list = this.zza;
        for (zzavp zzavpVar : list) {
            if (zzavpVar.zzc().contains("point_of_interest")) {
                this.zzb.set(zzavpVar.zza());
                return;
            }
        }
        this.zzb.set(list.isEmpty() ? "" : ((zzavp) list.get(0)).zza());
    }

    @Override // com.google.android.libraries.places.internal.zzcdy
    public final /* bridge */ /* synthetic */ void zzc(Object obj) {
        this.zza.addAll(((zzavl) obj).zza());
    }
}