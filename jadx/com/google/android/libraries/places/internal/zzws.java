package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzws {
    private final zzvl zza;
    private int zzb = 0;
    private int zzc = -1;

    public zzws(zzvl zzvlVar) {
        zzwx.zza(zzvlVar, "context");
        this.zza = zzvlVar;
    }

    protected abstract void zzb(int i10, int i11, zzwn zzwnVar);

    protected abstract Object zzg();

    public final zzwt zzh() {
        return this.zza.zza();
    }

    public final String zzi() {
        return this.zza.zzb();
    }

    public final int zzj() {
        return this.zzc + 1;
    }

    public final void zzk(int i10, int i11, zzwn zzwnVar) {
        if (zzwnVar.zzc() < 32) {
            this.zzb |= 1 << zzwnVar.zzc();
        }
        this.zzc = Math.max(this.zzc, zzwnVar.zzc());
        zzb(i10, i11, zzwnVar);
    }

    public final Object zzl() {
        zzvl zzvlVar = this.zza;
        zzvlVar.zza().zzc(this);
        int i10 = this.zzb;
        if (((i10 + 1) & i10) != 0 || (this.zzc > 31 && i10 != -1)) {
            throw zzwu.zzd(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i10))), zzvlVar.zzb());
        }
        return zzg();
    }
}