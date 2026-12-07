package com.google.firebase.analytics;

import androidx.annotation.q0;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@22.1.0 */
/* JADX INFO: loaded from: classes5.dex */
final class d implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ FirebaseAnalytics f88200a;

    d(FirebaseAnalytics firebaseAnalytics) {
        this.f88200a = firebaseAnalytics;
    }

    @Override // java.util.concurrent.Callable
    @q0
    public final /* synthetic */ String call() throws Exception {
        return FirebaseAnalytics.k(this.f88200a).zze();
    }
}