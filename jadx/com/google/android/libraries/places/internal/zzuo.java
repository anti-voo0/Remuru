package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzuo extends zzup {
    static final zzuo zza = new zzuo();

    private zzuo() {
    }

    @Override // com.google.android.libraries.places.internal.zzup
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzup
    public final zztr zzb(int i10) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override // com.google.android.libraries.places.internal.zzup
    public final Object zzc(int i10) {
        throw new IndexOutOfBoundsException("cannot read from empty metadata");
    }

    @Override // com.google.android.libraries.places.internal.zzup
    public final Object zzd(zztr zztrVar) {
        return null;
    }
}