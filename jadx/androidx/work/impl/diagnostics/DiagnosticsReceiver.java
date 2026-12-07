package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.work.a1;
import androidx.work.d0;
import androidx.work.h0;
import androidx.work.impl.workers.DiagnosticsWorker;

/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f65313a = d0.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(@o0 Context context, @q0 Intent intent) {
        if (intent == null) {
            return;
        }
        d0.e().getClass();
        try {
            a1.f64895a.b(context).j(h0.f65036i.a(DiagnosticsWorker.class));
        } catch (IllegalStateException unused) {
            d0.e().getClass();
        }
    }
}