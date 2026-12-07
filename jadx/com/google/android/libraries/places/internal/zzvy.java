package com.google.android.libraries.places.internal;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvy extends zzvm {
    public static final /* synthetic */ int zza = 0;
    private static final Set zzb;
    private static final zzuw zzc;
    private static final zzvw zzd;
    private final String zze;
    private final Level zzf;
    private final Set zzg;
    private final zzuw zzh;
    private final int zzi;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(zztd.zza, zzuc.zza, zzud.zza)));
        zzb = setUnmodifiableSet;
        zzc = zzuz.zza(setUnmodifiableSet).zzc();
        zzd = new zzvw(null);
    }

    /* synthetic */ zzvy(String str, String str2, boolean z10, int i10, Level level, Set set, zzuw zzuwVar, byte[] bArr) {
        super(str2);
        this.zze = zzvr.zza("", str2, true);
        this.zzi = 2;
        this.zzf = level;
        this.zzg = set;
        this.zzh = zzuwVar;
    }

    public static zzvw zze() {
        return zzd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void zzi(zzuj zzujVar, String str, int i10, Level level, Set set, zzuw zzuwVar) {
        Boolean bool = (Boolean) zzujVar.zzl().zzd(zzud.zza);
        if (bool == null || !bool.booleanValue()) {
            zzvg zzvgVarZzh = zzvg.zzh(zzvj.zzj(), zzujVar.zzl());
            boolean z10 = zzujVar.zze().intValue() < level.intValue();
            if (!z10) {
                int i11 = zzvk.zza;
                if (zzujVar.zzh() == null && zzvgVarZzh.zzb() <= set.size() && set.containsAll(zzvgVarZzh.zzc())) {
                    zzun.zza(zzujVar.zzj());
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    if (zzuk.zza(2, zzujVar.zzg(), sb2)) {
                        sb2.append(" ");
                    }
                    if (!z10 || zzujVar.zzh() == null) {
                        zzue.zza(zzujVar, sb2);
                        int i12 = zzvk.zza;
                        zzui zzuiVar = new zzui("[CONTEXT ", " ]", sb2);
                        zzvgVarZzh.zza(zzuwVar, zzuiVar);
                        zzuiVar.zzb();
                    } else {
                        sb2.append("(REDACTED) ");
                        sb2.append(zzujVar.zzh().zzb());
                    }
                }
            }
            zzvr.zzb(zzujVar.zze());
        }
    }

    @Override // com.google.android.libraries.places.internal.zzul
    public final boolean zzb(Level level) {
        String str = this.zze;
        int iZzb = zzvr.zzb(level);
        return Log.isLoggable(str, iZzb) || Log.isLoggable("all", iZzb);
    }

    @Override // com.google.android.libraries.places.internal.zzul
    public final void zzc(zzuj zzujVar) {
        zzi(zzujVar, this.zze, 2, this.zzf, this.zzg, this.zzh);
    }
}