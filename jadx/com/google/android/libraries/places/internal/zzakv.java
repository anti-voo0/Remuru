package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzakv implements zzbds {
    static final zzbds zza = new zzakv();

    private zzakv() {
    }

    @Override // com.google.android.libraries.places.internal.zzbds
    public final boolean zza(int i10) {
        zzakw zzakwVar;
        switch (i10) {
            case 0:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_OTHER;
                break;
            case 2:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_J1772;
                break;
            case 3:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_TYPE_2;
                break;
            case 4:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_CHADEMO;
                break;
            case 5:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                break;
            case 6:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                break;
            case 7:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_TESLA;
                break;
            case 8:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                break;
            case 9:
                zzakwVar = zzakw.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                break;
            default:
                zzakwVar = null;
                break;
        }
        return zzakwVar != null;
    }
}