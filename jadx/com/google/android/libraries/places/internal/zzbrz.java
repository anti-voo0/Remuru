package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbrz extends zzbwe {
    private boolean zzb;
    private final zzbng zzc;
    private final zzbpd zzd;
    private final zzbja[] zze;

    public zzbrz(zzbng zzbngVar, zzbpd zzbpdVar, zzbja[] zzbjaVarArr) {
        j0.e(!zzbngVar.zzj(), "error must not be OK");
        this.zzc = zzbngVar;
        this.zzd = zzbpdVar;
        this.zze = zzbjaVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzbwe, com.google.android.libraries.places.internal.zzbpc
    public final void zzf(zzbpe zzbpeVar) {
        j0.h0(!this.zzb, "already started");
        this.zzb = true;
        int i10 = 0;
        while (true) {
            zzbja[] zzbjaVarArr = this.zze;
            if (i10 >= zzbjaVarArr.length) {
                zzbpeVar.zzc(this.zzc, this.zzd, new zzbma());
                return;
            } else {
                zzbja zzbjaVar = zzbjaVarArr[i10];
                i10++;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbwe, com.google.android.libraries.places.internal.zzbpc
    public final void zzn(zzbsw zzbswVar) {
        zzbswVar.zzb("error", this.zzc);
        zzbswVar.zzb("progress", this.zzd);
    }
}