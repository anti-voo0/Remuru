package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzamw implements zzbds {
    static final zzbds zza = new zzamw();

    private zzamw() {
    }

    @Override // com.google.android.libraries.places.internal.zzbds
    public final boolean zza(int i10) {
        zzamx zzamxVar;
        switch (i10) {
            case 0:
                zzamxVar = zzamx.CONTENT_UNDEFINED;
                break;
            case 1:
                zzamxVar = zzamx.PHOTO;
                break;
            case 2:
                zzamxVar = zzamx.ADDRESS;
                break;
            case 3:
                zzamxVar = zzamx.RATING;
                break;
            case 4:
                zzamxVar = zzamx.TYPE;
                break;
            case 5:
                zzamxVar = zzamx.PRICE;
                break;
            case 6:
                zzamxVar = zzamx.ACCESSIBILITY;
                break;
            case 7:
                zzamxVar = zzamx.OPEN_NOW_STATUS;
                break;
            default:
                zzamxVar = null;
                break;
        }
        return zzamxVar != null;
    }
}