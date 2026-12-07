package com.google.android.libraries.places.api.auth;

import androidx.annotation.RecentlyNonNull;
import com.google.common.util.concurrent.t1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface PlacesAppCheckTokenProvider {
    @RecentlyNonNull
    t1<String> fetchAppCheckToken();
}