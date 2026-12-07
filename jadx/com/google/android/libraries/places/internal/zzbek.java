package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbek implements zzber {
    private final zzber[] zza;

    zzbek(zzber... zzberVarArr) {
        this.zza = zzberVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzber
    public final boolean zzb(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.zza[i10].zzb(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzber
    public final zzbeq zzc(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            zzber zzberVar = this.zza[i10];
            if (zzberVar.zzb(cls)) {
                return zzberVar.zzc(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}