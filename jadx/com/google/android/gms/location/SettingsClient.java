package com.google.android.gms.location;

import androidx.annotation.o0;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface SettingsClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @o0
    Task<LocationSettingsResponse> checkLocationSettings(@o0 LocationSettingsRequest locationSettingsRequest);

    @o0
    Task<Boolean> isGoogleLocationAccuracyEnabled();
}