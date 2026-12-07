package com.google.android.gms.location;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.internal.location.zzek;
import com.google.android.gms.location.Geofence;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public class GeofencingEvent {
    private final int zza;

    @Geofence.GeofenceTransition
    private final int zzb;

    @q0
    private final List zzc;

    @q0
    private final Location zzd;

    private GeofencingEvent(int i10, @Geofence.GeofenceTransition int i11, @q0 List list, @q0 Location location) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = list;
        this.zzd = location;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GeofencingEvent fromIntent(@o0 Intent intent) {
        ArrayList arrayList;
        if (intent != null) {
            int intExtra = intent.getIntExtra("gms_error_code", -1);
            int intExtra2 = intent.getIntExtra("com.google.android.location.intent.extra.transition", -1);
            if (intExtra2 != -1) {
                if (intExtra2 != 1 && intExtra2 != 2) {
                    intExtra2 = intExtra2 == 4 ? 4 : -1;
                }
                ArrayList arrayList2 = (ArrayList) intent.getSerializableExtra("com.google.android.location.intent.extra.geofence_list");
                if (arrayList2 == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(arrayList2.size());
                    int size = arrayList2.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        byte[] bArr = (byte[]) arrayList2.get(i10);
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArr, 0, bArr.length);
                        parcelObtain.setDataPosition(0);
                        zzek zzekVar = (zzek) zzek.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        arrayList.add(zzekVar);
                    }
                }
                Location location = (Location) intent.getParcelableExtra("com.google.android.location.intent.extra.triggering_location");
                if (arrayList != null || intExtra != -1) {
                    return new GeofencingEvent(intExtra, intExtra2, arrayList, location);
                }
            }
        }
        return null;
    }

    public int getErrorCode() {
        return this.zza;
    }

    @Geofence.GeofenceTransition
    public int getGeofenceTransition() {
        return this.zzb;
    }

    @q0
    public List<Geofence> getTriggeringGeofences() {
        return this.zzc;
    }

    @q0
    public Location getTriggeringLocation() {
        return this.zzd;
    }

    public boolean hasError() {
        return this.zza != -1;
    }
}