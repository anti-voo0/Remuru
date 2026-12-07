package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.util.Collections;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbrs implements Runnable {
    final /* synthetic */ zzbrv zza;
    private final zzbmm zzb;

    zzbrs(zzbrv zzbrvVar, zzbmm zzbmmVar) {
        Objects.requireNonNull(zzbrvVar);
        this.zza = zzbrvVar;
        j0.F(zzbmmVar, "savedListener");
        this.zzb = zzbmmVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ea A[DONT_GENERATE] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Logger logger = zzbrv.zzg;
        Level level = Level.FINER;
        if (logger.isLoggable(level)) {
            zzbrv.zzg.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", "Attempting DNS resolution of ".concat(String.valueOf(this.zza.zzh())));
        }
        final zzbrm zzbrmVarZze = null;
        try {
            try {
                zzbrv zzbrvVar = this.zza;
                zzbjw zzbjwVarZzf = zzbrvVar.zzf();
                final zzbmn zzbmnVarZza = zzbmo.zza();
                if (zzbjwVarZzf != null) {
                    if (zzbrv.zzg.isLoggable(level)) {
                        Logger logger2 = zzbrv.zzg;
                        String string = zzbjwVarZzf.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 20);
                        sb2.append("Using proxy address ");
                        sb2.append(string);
                        logger2.logp(level, "io.grpc.internal.DnsNameResolver$Resolve", "run", sb2.toString());
                    }
                    zzbmnVarZza.zza(zzbni.zza(Collections.singletonList(zzbjwVarZzf)));
                } else {
                    zzbrmVarZze = zzbrvVar.zze(false);
                    if (zzbrmVarZze.zza() != null) {
                        zzbno zzbnoVarZzj = zzbrvVar.zzj();
                        zzbnoVarZzj.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbrq
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                this.zza.zzc(zzbrmVarZze);
                            }
                        });
                        zzbnoVarZzj.zza();
                        z = zzbrmVarZze.zza() == null;
                        zzbno zzbnoVarZzj2 = zzbrvVar.zzj();
                        zzbnoVarZzj2.zzb(new zzbro(this, z));
                        zzbnoVarZzj2.zza();
                        return;
                    }
                    if (zzbrmVarZze.zzc() != null) {
                        zzbmnVarZza.zza(zzbni.zza(zzbrmVarZze.zzc()));
                    }
                    if (zzbrmVarZze.zze() != null) {
                        zzbmnVarZza.zzb(zzbrmVarZze.zze());
                    }
                }
                zzbno zzbnoVarZzj3 = zzbrvVar.zzj();
                zzbnoVarZzj3.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbrp
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzb(zzbmnVarZza);
                    }
                });
                zzbnoVarZzj3.zza();
            } catch (IOException e10) {
                zzbno zzbnoVarZzj4 = this.zza.zzj();
                zzbnoVarZzj4.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbrr
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zza(e10);
                    }
                });
                zzbnoVarZzj4.zza();
            }
        } finally {
            z = 0 != 0 && zzbrmVarZze.zza() == null;
            zzbrv zzbrvVar2 = this.zza;
            zzbro zzbroVar = new zzbro(this, z);
            zzbno zzbnoVarZzj5 = zzbrvVar2.zzj();
            zzbnoVarZzj5.zzb(zzbroVar);
            zzbnoVarZzj5.zza();
        }
    }

    final /* synthetic */ void zza(IOException iOException) {
        String strZzh = this.zza.zzh();
        zzbmn zzbmnVarZza = zzbmo.zza();
        zzbmnVarZza.zza(zzbni.zzb(zzbng.zzi.zze("Unable to resolve host ".concat(String.valueOf(strZzh))).zzd(iOException)));
        this.zzb.zza(zzbmnVarZza.zzc());
    }

    final /* synthetic */ void zzb(zzbmn zzbmnVar) {
        this.zzb.zza(zzbmnVar.zzc());
    }

    final /* synthetic */ void zzc(zzbrm zzbrmVar) {
        zzbng zzbngVarZza = zzbrmVar.zza();
        zzbmn zzbmnVarZza = zzbmo.zza();
        zzbmnVarZza.zza(zzbni.zzb(zzbngVarZza));
        this.zzb.zza(zzbmnVarZza.zzc());
    }
}