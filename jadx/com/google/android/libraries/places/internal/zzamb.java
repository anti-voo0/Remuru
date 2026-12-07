package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzamb implements zzbds {
    static final zzbds zza = new zzamb();

    private zzamb() {
    }

    @Override // com.google.android.libraries.places.internal.zzbds
    public final boolean zza(int i10) {
        zzamc zzamcVar;
        switch (i10) {
            case 0:
                zzamcVar = zzamc.CONTENT_UNDEFINED;
                break;
            case 1:
                zzamcVar = zzamc.PHOTO;
                break;
            case 2:
                zzamcVar = zzamc.ADDRESS;
                break;
            case 3:
                zzamcVar = zzamc.RATING;
                break;
            case 4:
                zzamcVar = zzamc.TYPE;
                break;
            case 5:
                zzamcVar = zzamc.PRICE;
                break;
            case 6:
                zzamcVar = zzamc.ACCESSIBILITY;
                break;
            case 7:
                zzamcVar = zzamc.MAPS_LINK;
                break;
            case 8:
                zzamcVar = zzamc.DIRECTIONS_LINK;
                break;
            case 9:
                zzamcVar = zzamc.OPEN_NOW_STATUS;
                break;
            case 10:
                zzamcVar = zzamc.SUMMARY;
                break;
            case 11:
                zzamcVar = zzamc.OPENING_HOURS;
                break;
            case 12:
                zzamcVar = zzamc.WEBSITE;
                break;
            case 13:
                zzamcVar = zzamc.PHONE_NUMBER;
                break;
            case 14:
                zzamcVar = zzamc.TYPE_SPECIFIC_HIGHLIGHTS;
                break;
            case 15:
                zzamcVar = zzamc.REVIEWS;
                break;
            case 16:
                zzamcVar = zzamc.PLUS_CODE;
                break;
            case 17:
                zzamcVar = zzamc.FEATURES;
                break;
            case 18:
                zzamcVar = zzamc.GENERATIVE_SUMMARY;
                break;
            default:
                zzamcVar = null;
                break;
        }
        return zzamcVar != null;
    }
}