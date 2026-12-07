package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzamu implements zzbds {
    static final zzbds zza = new zzamu();

    private zzamu() {
    }

    @Override // com.google.android.libraries.places.internal.zzbds
    public final boolean zza(int i10) {
        return (i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? null : zzamv.LARGE : zzamv.MEDIUM : zzamv.SMALL : zzamv.SIZE_UNDEFINED) != null;
    }
}