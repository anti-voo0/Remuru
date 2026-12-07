package com.google.android.libraries.places.internal;

import com.sand.airdroidkids.ProtectedSandApp;
import java.util.Optional;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzff implements zzbia {
    private final zzbid zza;

    private zzff(zzbid zzbidVar) {
        this.zza = zzbidVar;
    }

    public static zzff zza(zzbid zzbidVar) {
        return new zzff(zzbidVar);
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    public final /* bridge */ /* synthetic */ Object zzb() {
        Optional optional = (Optional) this.zza.zzb();
        zzcas zzcasVarZze = zzcas.zze(ProtectedSandApp.s("ع"), 443);
        zzcasVarZze.zzf();
        zzbma zzbmaVar = new zzbma();
        zzbmaVar.zzc(zzblw.zzc(ProtectedSandApp.s("غ"), zzbma.zza), (String) optional.orElse(ProtectedSandApp.s("ػ")));
        zzcasVarZze.zzb(zzcdx.zza(zzbmaVar));
        return zzcasVarZze.zzd();
    }
}