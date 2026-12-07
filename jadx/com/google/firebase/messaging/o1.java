package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.r1;

/* JADX INFO: compiled from: WithinAppServiceBinder.java */
/* JADX INFO: loaded from: classes5.dex */
class o1 extends Binder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f89996a;

    /* JADX INFO: compiled from: WithinAppServiceBinder.java */
    interface a {
        Task<Void> a(Intent intent);
    }

    o1(a aVar) {
        this.f89996a = aVar;
    }

    void b(final r1.a aVar) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Log.isLoggable("FirebaseMessaging", 3);
        this.f89996a.a(aVar.f90017a).addOnCompleteListener(new androidx.media3.exoplayer.dash.offline.b(), new OnCompleteListener() { // from class: com.google.firebase.messaging.n1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                aVar.d();
            }
        });
    }
}