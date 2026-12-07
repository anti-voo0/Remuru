package com.google.android.gms.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import androidx.annotation.b1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface FusedLocationProviderClient extends HasApiKey<Api.ApiOptions.NoOptions> {

    @o0
    @Deprecated
    public static final String KEY_VERTICAL_ACCURACY = "verticalAccuracy";

    @o0
    @Deprecated
    public static final String KEY_MOCK_LOCATION = "mockLocation";

    @o0
    Task<Void> flushLocations();

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Location> getCurrentLocation(int i10, @q0 CancellationToken cancellationToken);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Location> getCurrentLocation(@o0 CurrentLocationRequest currentLocationRequest, @q0 CancellationToken cancellationToken);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Location> getLastLocation();

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Location> getLastLocation(@o0 LastLocationRequest lastLocationRequest);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<LocationAvailability> getLocationAvailability();

    @o0
    @Deprecated
    Task<Void> removeDeviceOrientationUpdates(@o0 DeviceOrientationListener deviceOrientationListener);

    @o0
    Task<Void> removeLocationUpdates(@o0 PendingIntent pendingIntent);

    @o0
    Task<Void> removeLocationUpdates(@o0 LocationCallback locationCallback);

    @o0
    Task<Void> removeLocationUpdates(@o0 LocationListener locationListener);

    @o0
    @Deprecated
    Task<Void> requestDeviceOrientationUpdates(@o0 DeviceOrientationRequest deviceOrientationRequest, @o0 DeviceOrientationListener deviceOrientationListener, @q0 Looper looper);

    @o0
    @Deprecated
    Task<Void> requestDeviceOrientationUpdates(@o0 DeviceOrientationRequest deviceOrientationRequest, @o0 Executor executor, @o0 DeviceOrientationListener deviceOrientationListener);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Void> requestLocationUpdates(@o0 LocationRequest locationRequest, @o0 PendingIntent pendingIntent);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Void> requestLocationUpdates(@o0 LocationRequest locationRequest, @o0 LocationCallback locationCallback, @q0 Looper looper);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Void> requestLocationUpdates(@o0 LocationRequest locationRequest, @o0 LocationListener locationListener, @q0 Looper looper);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Void> requestLocationUpdates(@o0 LocationRequest locationRequest, @o0 Executor executor, @o0 LocationCallback locationCallback);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Void> requestLocationUpdates(@o0 LocationRequest locationRequest, @o0 Executor executor, @o0 LocationListener locationListener);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Void> setMockLocation(@o0 Location location);

    @o0
    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    Task<Void> setMockMode(boolean z10);
}