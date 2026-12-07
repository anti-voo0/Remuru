package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzlz implements zznc {
    private static final zzmi zza = new zzly();
    private final zzmi zzb;

    public zzlz() {
        this(new zzma(zzld.zza(), zza));
    }

    @Override // com.google.android.gms.internal.measurement.zznc
    public final <T> zznd<T> zza(Class<T> cls) {
        zznf.zza((Class<?>) cls);
        zzmj zzmjVarZza = this.zzb.zza(cls);
        if (zzmjVarZza.zzc()) {
            return zzmr.zza(zznf.zza(), (zzkr<?>) zzks.zza(), zzmjVarZza.zza());
        }
        return zzmp.zza(cls, zzmjVarZza, zzmv.zza(), zzlx.zza(), zznf.zza(), (zzkr<?>) (zzmb.zza[zzmjVarZza.zzb().ordinal()] != 1 ? zzks.zza() : null), zzmg.zza());
    }

    private zzlz(zzmi zzmiVar) {
        this.zzb = (zzmi) zzle.zza(zzmiVar, "messageInfoFactory");
    }
}