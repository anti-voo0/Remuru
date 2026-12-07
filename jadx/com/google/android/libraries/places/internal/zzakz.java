package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzakz implements zzbds {
    static final zzbds zza = new zzakz();

    private zzakz() {
    }

    @Override // com.google.android.libraries.places.internal.zzbds
    public final boolean zza(int i10) {
        if (i10 == 0) {
            return true;
        }
        switch (i10) {
            case 1000:
            case 1001:
            case 1002:
            case 1003:
                return true;
            default:
                return false;
        }
    }
}