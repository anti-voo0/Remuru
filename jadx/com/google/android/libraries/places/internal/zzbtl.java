package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbtl {
    private List zza;
    private int zzb;
    private int zzc;

    public zzbtl(List list) {
        this.zza = list;
    }

    public final boolean zza() {
        return this.zzb < this.zza.size();
    }

    public final boolean zzb() {
        return this.zzb == 0 && this.zzc == 0;
    }

    public final void zzc() {
        zzbjw zzbjwVar = (zzbjw) this.zza.get(this.zzb);
        int i10 = this.zzc + 1;
        this.zzc = i10;
        if (i10 >= zzbjwVar.zza().size()) {
            this.zzb++;
            this.zzc = 0;
        }
    }

    public final void zzd() {
        this.zzb = 0;
        this.zzc = 0;
    }

    public final SocketAddress zze() {
        return (SocketAddress) ((zzbjw) this.zza.get(this.zzb)).zza().get(this.zzc);
    }

    public final zzbik zzf() {
        return ((zzbjw) this.zza.get(this.zzb)).zzb();
    }

    public final void zzg(List list) {
        this.zza = list;
        zzd();
    }

    public final boolean zzh(SocketAddress socketAddress) {
        for (int i10 = 0; i10 < this.zza.size(); i10++) {
            int iIndexOf = ((zzbjw) this.zza.get(i10)).zza().indexOf(socketAddress);
            if (iIndexOf != -1) {
                this.zzb = i10;
                this.zzc = iIndexOf;
                return true;
            }
        }
        return false;
    }
}