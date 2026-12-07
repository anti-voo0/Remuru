package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzanb implements zzbds {
    static final zzbds zza = new zzanb();

    private zzanb() {
    }

    @Override // com.google.android.libraries.places.internal.zzbds
    public final boolean zza(int i10) {
        return (i10 != 0 ? i10 != 1 ? i10 != 2 ? null : zzanc.SEARCH_NEARBY_REQUEST : zzanc.SEARCH_BY_TEXT_REQUEST : zzanc.UNDEFINED) != null;
    }
}