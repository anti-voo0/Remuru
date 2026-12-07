package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.o0;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public class ActivityRecognition {

    @o0
    @Deprecated
    public static final Api<Api.ApiOptions.NoOptions> API = com.google.android.gms.internal.location.zzaj.zzb;

    @o0
    @Deprecated
    public static final ActivityRecognitionApi ActivityRecognitionApi = new com.google.android.gms.internal.location.zzaf();

    private ActivityRecognition() {
    }

    @o0
    public static ActivityRecognitionClient getClient(@o0 Activity activity) {
        return new com.google.android.gms.internal.location.zzaj(activity);
    }

    @o0
    public static ActivityRecognitionClient getClient(@o0 Context context) {
        return new com.google.android.gms.internal.location.zzaj(context);
    }
}