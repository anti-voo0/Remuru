package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.annotation.o0;
import com.bumptech.glide.manager.c;

/* JADX INFO: compiled from: DefaultConnectivityMonitorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f75893a = "ConnectivityMonitor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75894b = "android.permission.ACCESS_NETWORK_STATE";

    @Override // com.bumptech.glide.manager.d
    @o0
    public c a(@o0 Context context, @o0 c.a aVar) {
        boolean z10 = androidx.core.content.e.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0;
        Log.isLoggable("ConnectivityMonitor", 3);
        return z10 ? new e(context, aVar) : new j();
    }
}