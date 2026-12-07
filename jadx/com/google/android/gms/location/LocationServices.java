package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.o0;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.location.zzbb;
import com.google.android.gms.internal.location.zzbi;
import com.google.android.gms.internal.location.zzci;
import com.google.android.gms.internal.location.zzcr;
import com.google.android.gms.internal.location.zzct;
import com.google.android.gms.internal.location.zzcz;
import com.google.android.gms.internal.location.zzda;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public class LocationServices {

    @o0
    @Deprecated
    public static final Api<Api.ApiOptions.NoOptions> API = zzbi.zzb;

    @o0
    @Deprecated
    public static final FusedLocationProviderApi FusedLocationApi = new zzbb();

    @o0
    @Deprecated
    public static final GeofencingApi GeofencingApi = new zzcr();

    @o0
    @Deprecated
    public static final SettingsApi SettingsApi = new zzcz();

    private LocationServices() {
    }

    @o0
    public static FusedLocationProviderClient getFusedLocationProviderClient(@o0 Activity activity) {
        return new zzbi(activity);
    }

    @o0
    public static FusedOrientationProviderClient getFusedOrientationProviderClient(@o0 Activity activity) {
        return new zzci(activity);
    }

    @o0
    public static GeofencingClient getGeofencingClient(@o0 Activity activity) {
        return new zzct(activity);
    }

    @o0
    public static SettingsClient getSettingsClient(@o0 Activity activity) {
        return new zzda(activity);
    }

    @o0
    public static FusedLocationProviderClient getFusedLocationProviderClient(@o0 Context context) {
        return new zzbi(context);
    }

    @o0
    public static FusedOrientationProviderClient getFusedOrientationProviderClient(@o0 Context context) {
        return new zzci(context);
    }

    @o0
    public static GeofencingClient getGeofencingClient(@o0 Context context) {
        return new zzct(context);
    }

    @o0
    public static SettingsClient getSettingsClient(@o0 Context context) {
        return new zzda(context);
    }
}