package com.google.firebase.crashlytics;

import android.os.Bundle;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.analytics.connector.a;
import java.util.Locale;

/* JADX INFO: compiled from: CrashlyticsAnalyticsListener.java */
/* JADX INFO: loaded from: classes5.dex */
class f implements a.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f88384c = "_o";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f88385d = "name";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f88386e = "params";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f88387f = "clx";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.firebase.crashlytics.internal.analytics.b f88388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.firebase.crashlytics.internal.analytics.b f88389b;

    f() {
    }

    private static void b(@q0 com.google.firebase.crashlytics.internal.analytics.b bVar, @o0 String str, @o0 Bundle bundle) {
        if (bVar == null) {
            return;
        }
        bVar.onEvent(str, bundle);
    }

    private void c(@o0 String str, @o0 Bundle bundle) {
        b("clx".equals(bundle.getString("_o")) ? this.f88388a : this.f88389b, str, bundle);
    }

    @Override // com.google.firebase.analytics.connector.a.b
    public void a(int i10, @q0 Bundle bundle) {
        String string;
        com.google.firebase.crashlytics.internal.g.f().k(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i10), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle("params");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        c(string, bundle2);
    }

    public void d(@q0 com.google.firebase.crashlytics.internal.analytics.b bVar) {
        this.f88389b = bVar;
    }

    public void e(@q0 com.google.firebase.crashlytics.internal.analytics.b bVar) {
        this.f88388a = bVar;
    }
}