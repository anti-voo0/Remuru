package com.google.android.libraries.places.internal;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvw implements zzvo {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzuw zzd;
    private final int zze;

    private zzvw(String str, boolean z10, int i10, Level level, boolean z11, Set set, zzuw zzuwVar) {
        this.zza = "";
        this.zze = 2;
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzuwVar;
    }

    @Override // com.google.android.libraries.places.internal.zzvo
    public final zzul zza(String str) {
        return new zzvy(this.zza, str, true, 2, this.zzb, this.zzc, this.zzd, null);
    }

    public final zzvw zzb(boolean z10) {
        Set set = this.zzc;
        zzuw zzuwVar = this.zzd;
        return new zzvw(this.zza, true, 2, Level.OFF, false, set, zzuwVar);
    }

    private zzvw() {
        this("", true, 2, Level.ALL, false, zzvy.zzb, zzvy.zzc);
    }

    /* synthetic */ zzvw(byte[] bArr) {
        this("", true, 2, Level.ALL, false, zzvy.zzb, zzvy.zzc);
    }
}