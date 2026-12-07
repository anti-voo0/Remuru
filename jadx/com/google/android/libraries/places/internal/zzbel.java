package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbel implements zzbfi {
    private static final zzber zzb = new zzbej();
    private final zzber zza;

    public zzbel() {
        zzbdf zzbdfVarZza = zzbdf.zza();
        int i10 = zzbby.zza;
        zzbek zzbekVar = new zzbek(zzbdfVarZza, zzb);
        byte[] bArr = zzbdx.zzb;
        this.zza = zzbekVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbfi
    public final zzbfh zza(Class cls) {
        int i10 = zzbfj.zza;
        if (!zzbdm.class.isAssignableFrom(cls)) {
            int i11 = zzbby.zza;
        }
        zzbeq zzbeqVarZzc = this.zza.zzc(cls);
        if (zzbeqVarZzc.zza()) {
            int i12 = zzbby.zza;
            return zzbex.zzj(zzbfj.zzB(), zzbda.zza(), zzbeqVarZzc.zzb());
        }
        int i13 = zzbby.zza;
        return zzbew.zzj(cls, zzbeqVarZzc, zzbfa.zza(), zzbeh.zza(), zzbfj.zzB(), zzbeqVarZzc.zzc() + (-1) != 1 ? zzbda.zza() : null, zzbep.zza());
    }
}