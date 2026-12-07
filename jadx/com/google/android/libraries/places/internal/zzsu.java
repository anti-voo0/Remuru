package com.google.android.libraries.places.internal;

import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzsu extends zztf implements zzto {
    protected zzsu(Level level, boolean z10) {
        super(level, false);
    }

    @Override // com.google.android.libraries.places.internal.zztf
    protected final zzwt zza() {
        return zzwr.zza();
    }

    @Override // com.google.android.libraries.places.internal.zztf
    protected final boolean zzb(zztj zztjVar) {
        zzup zzupVarZzl = zzl();
        int iZza = zzupVarZzl.zza();
        int i10 = 0;
        while (true) {
            if (i10 >= iZza) {
                break;
            }
            if (zzupVarZzl.zzb(i10).zzd() != "eye3tag") {
                i10++;
            } else if (zzupVarZzl.zzd(zztd.zza) == null) {
                zztr zztrVar = zztd.zzi;
                if (zzupVarZzl.zzd(zztrVar) == null) {
                    zzm(zztrVar, zzub.SMALL);
                }
            }
        }
        return super.zzb(zztjVar);
    }
}