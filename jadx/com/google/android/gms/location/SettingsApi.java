package com.google.android.gms.location;

import androidx.annotation.o0;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public interface SettingsApi {
    @o0
    PendingResult<LocationSettingsResult> checkLocationSettings(@o0 GoogleApiClient googleApiClient, @o0 LocationSettingsRequest locationSettingsRequest);
}