package com.google.android.libraries.places.internal;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvx extends zzvm {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzuw zzd;
    private final int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzvx(String str, String str2, boolean z10, int i10, boolean z11, boolean z12) {
        super(str2);
        Level level = Level.ALL;
        int i11 = zzvy.zza;
        this.zza = "";
        this.zze = 2;
        this.zzb = level;
        this.zzc = zzvy.zzb;
        this.zzd = zzvy.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzul
    public final boolean zzb(Level level) {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzul
    public final void zzc(zzuj zzujVar) {
        String strZza = (String) zzujVar.zzl().zzd(zzuc.zza);
        if (strZza == null) {
            strZza = zza();
        }
        if (strZza == null) {
            strZza = zzujVar.zzg().zza();
            int iIndexOf = strZza.indexOf(36, strZza.lastIndexOf(46));
            if (iIndexOf >= 0) {
                strZza = strZza.substring(0, iIndexOf);
            }
        }
        String str = this.zza;
        zzvy.zzi(zzujVar, zzvr.zza(str, strZza, true), 2, this.zzb, this.zzc, this.zzd);
    }
}