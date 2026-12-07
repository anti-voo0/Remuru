package com.google.android.gms.location;

import androidx.annotation.o0;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface FusedOrientationProviderClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    @o0
    Task<Void> removeOrientationUpdates(@o0 DeviceOrientationListener deviceOrientationListener);

    @o0
    Task<Void> requestOrientationUpdates(@o0 DeviceOrientationRequest deviceOrientationRequest, @o0 Executor executor, @o0 DeviceOrientationListener deviceOrientationListener);
}