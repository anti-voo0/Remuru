package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: CrashlyticsOriginAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f88411b = "clx";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final com.google.firebase.analytics.connector.a f88412a;

    public e(@o0 com.google.firebase.analytics.connector.a aVar) {
        this.f88412a = aVar;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.a
    public void a(@o0 String str, @q0 Bundle bundle) {
        this.f88412a.a("clx", str, bundle);
    }
}