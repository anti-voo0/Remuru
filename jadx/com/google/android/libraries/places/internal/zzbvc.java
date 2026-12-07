package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvc extends zzbip {
    final /* synthetic */ zzbvi zza;
    private final AtomicReference zzb;
    private final String zzc;
    private final zzbip zzd;

    /* synthetic */ zzbvc(zzbvi zzbviVar, String str, byte[] bArr) {
        Objects.requireNonNull(zzbviVar);
        this.zza = zzbviVar;
        this.zzb = new AtomicReference(zzbvi.zzh);
        this.zzd = new zzbut(this);
        j0.F(str, "authority");
        this.zzc = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzbit zze(zzbmf zzbmfVar, zzbio zzbioVar) {
        zzbkm zzbkmVar = (zzbkm) this.zzb.get();
        if (zzbkmVar == null) {
            return this.zzd.zza(zzbmfVar, zzbioVar);
        }
        if (!(zzbkmVar instanceof zzbvr)) {
            return new zzbuk(zzbkmVar, this.zzd, this.zza.zzw(), zzbmfVar, zzbioVar);
        }
        zzbvq zzbvqVarZze = ((zzbvr) zzbkmVar).zzb.zze(zzbmfVar);
        if (zzbvqVarZze != null) {
            zzbioVar = zzbioVar.zzh(zzbvq.zza, zzbvqVarZze);
        }
        return this.zzd.zza(zzbmfVar, zzbioVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final zzbit zza(zzbmf zzbmfVar, zzbio zzbioVar) {
        AtomicReference atomicReference = this.zzb;
        if (atomicReference.get() != zzbvi.zzh) {
            return zze(zzbmfVar, zzbioVar);
        }
        zzbvi zzbviVar = this.zza;
        zzbuw zzbuwVar = new zzbuw(this);
        zzbno zzbnoVar = zzbviVar.zze;
        zzbnoVar.zzb(zzbuwVar);
        zzbnoVar.zza();
        if (atomicReference.get() != zzbvi.zzh) {
            return zze(zzbmfVar, zzbioVar);
        }
        if (zzbviVar.zzM().get()) {
            return new zzbux(this);
        }
        zzbvb zzbvbVar = new zzbvb(this, zzbjo.zza(), zzbmfVar, zzbioVar);
        zzbnoVar.zzb(new zzbuy(this, zzbvbVar));
        zzbnoVar.zza();
        return zzbvbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final String zzb() {
        return this.zzc;
    }

    final void zzc(@h zzbkm zzbkmVar) {
        AtomicReference atomicReference = this.zzb;
        zzbkm zzbkmVar2 = (zzbkm) atomicReference.get();
        atomicReference.set(zzbkmVar);
        if (zzbkmVar2 == zzbvi.zzh) {
            zzbvi zzbviVar = this.zza;
            if (zzbviVar.zzH() != null) {
                Iterator it = zzbviVar.zzH().iterator();
                while (it.hasNext()) {
                    ((zzbvb) it.next()).zzl();
                }
            }
        }
    }

    final void zzd() {
        if (this.zzb.get() == zzbvi.zzh) {
            zzc(null);
        }
    }

    final /* synthetic */ AtomicReference zzf() {
        return this.zzb;
    }

    final /* synthetic */ String zzg() {
        return this.zzc;
    }
}