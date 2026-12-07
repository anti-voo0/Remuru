package com.google.firebase.analytics;

import androidx.annotation.q0;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
final class g implements Callable<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ FirebaseAnalytics f88202a;

    g(FirebaseAnalytics firebaseAnalytics) {
        this.f88202a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    @q0
    public final /* synthetic */ Long call() throws Exception {
        return FirebaseAnalytics.k(this.f88202a).zzc();
    }
}