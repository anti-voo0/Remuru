package com.google.android.gms.location;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.api.Response;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public class LocationSettingsResponse extends Response<LocationSettingsResult> {
    public LocationSettingsResponse(@o0 LocationSettingsResult locationSettingsResult) {
        super(locationSettingsResult);
    }

    @q0
    public LocationSettingsStates getLocationSettingsStates() {
        return ((LocationSettingsResult) getResult()).getLocationSettingsStates();
    }
}