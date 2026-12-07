package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzamg implements zzbds {
    static final zzbds zza = new zzamg();

    private zzamg() {
    }

    @Override // com.google.android.libraries.places.internal.zzbds
    public final boolean zza(int i10) {
        return (i10 != 0 ? i10 != 1 ? i10 != 2 ? null : zzamh.VARIANT_FULL : zzamh.VARIANT_COMPACT : zzamh.VARIANT_UNDEFINED) != null;
    }
}