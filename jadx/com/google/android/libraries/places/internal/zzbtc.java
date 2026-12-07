package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtc implements Runnable {
    final /* synthetic */ List zza;
    final /* synthetic */ zzbtr zzb;

    zzbtc(zzbtr zzbtrVar, List list) {
        this.zza = list;
        Objects.requireNonNull(zzbtrVar);
        this.zzb = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbvu zzbvuVarZzC;
        zzbtr zzbtrVar = this.zzb;
        zzbtl zzbtlVarZzr = zzbtrVar.zzr();
        List list = this.zza;
        SocketAddress socketAddressZze = zzbtrVar.zzr().zze();
        zzbtlVarZzr.zzg(list);
        zzbtrVar.zzs(list);
        zzbjj zzbjjVarZzc = zzbtrVar.zzE().zzc();
        zzbjj zzbjjVar = zzbjj.READY;
        if ((zzbjjVarZzc != zzbjjVar && zzbtrVar.zzE().zzc() != zzbjj.CONNECTING) || zzbtrVar.zzr().zzh(socketAddressZze)) {
            zzbvuVarZzC = null;
        } else if (zzbtrVar.zzE().zzc() == zzbjjVar) {
            zzbvuVarZzC = zzbtrVar.zzC();
            zzbtrVar.zzD(null);
            zzbtrVar.zzr().zzd();
            zzbtrVar.zzh(zzbjj.IDLE);
        } else {
            zzbtrVar.zzA().zzd(zzbng.zzi.zze("InternalSubchannel closed pending transport due to address change"));
            zzbtrVar.zzB(null);
            zzbtrVar.zzr().zzd();
            zzbtrVar.zzf();
            zzbvuVarZzC = null;
        }
        if (zzbvuVarZzC != null) {
            if (zzbtrVar.zzu() != null) {
                zzbtrVar.zzw().zzd(zzbng.zzi.zze("InternalSubchannel closed transport early due to address change"));
                zzbtrVar.zzu().zza();
                zzbtrVar.zzv(null);
                zzbtrVar.zzx(null);
            }
            zzbtrVar.zzx(zzbvuVarZzC);
            zzbtrVar.zzv(zzbtrVar.zzq().zzd(new zzbtb(this), 5L, TimeUnit.SECONDS, zzbtrVar.zzm()));
        }
    }
}