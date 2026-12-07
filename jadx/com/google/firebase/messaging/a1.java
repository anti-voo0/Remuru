package com.google.firebase.messaging;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RequestDeduplicator.java */
/* JADX INFO: loaded from: classes5.dex */
class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f89715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private final Map<String, Task<String>> f89716b = new androidx.collection.a();

    /* JADX INFO: compiled from: RequestDeduplicator.java */
    interface a {
        Task<String> start();
    }

    a1(Executor executor) {
        this.f89715a = executor;
    }

    public static /* synthetic */ Task a(a1 a1Var, String str, Task task) {
        synchronized (a1Var) {
            a1Var.f89716b.remove(str);
        }
        return task;
    }

    synchronized Task<String> b(final String str, a aVar) {
        Task<String> task = this.f89716b.get(str);
        if (task != null) {
            Log.isLoggable("FirebaseMessaging", 3);
            return task;
        }
        Log.isLoggable("FirebaseMessaging", 3);
        Task taskContinueWithTask = aVar.start().continueWithTask(this.f89715a, new Continuation() { // from class: com.google.firebase.messaging.z0
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task2) {
                a1.a(this.f90073a, str, task2);
                return task2;
            }
        });
        this.f89716b.put(str, (Task<String>) taskContinueWithTask);
        return taskContinueWithTask;
    }
}