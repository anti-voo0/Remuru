package com.google.android.libraries.places.internal;

import android.content.Context;
import androidx.annotation.b1;
import androidx.core.content.e;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfj {
    private static final long zza = TimeUnit.SECONDS.toMillis(30);
    private final FusedLocationProviderClient zzb;
    private final zzlx zzc;
    private final Context zzd;

    zzfj(Context context, FusedLocationProviderClient fusedLocationProviderClient, zzlx zzlxVar) {
        this.zzd = context;
        this.zzb = fusedLocationProviderClient;
        this.zzc = zzlxVar;
    }

    @b1(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public final Task zza(CancellationToken cancellationToken) {
        CurrentLocationRequest.Builder builder = new CurrentLocationRequest.Builder();
        long j10 = zza;
        CurrentLocationRequest.Builder durationMillis = builder.setDurationMillis(j10);
        if (e.checkSelfPermission(this.zzd, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            durationMillis.setPriority(100);
        } else {
            durationMillis.setPriority(102);
        }
        return this.zzc.zza(this.zzb.getCurrentLocation(durationMillis.build(), cancellationToken), cancellationToken, j10, "Location timeout.").continueWithTask(new zzfi(this));
    }
}