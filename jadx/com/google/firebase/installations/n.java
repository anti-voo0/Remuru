package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: GetIdListener.java */
/* JADX INFO: loaded from: classes5.dex */
class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TaskCompletionSource<String> f89513a;

    public n(TaskCompletionSource<String> taskCompletionSource) {
        this.f89513a = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.s
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.s
    public boolean b(com.google.firebase.installations.local.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f89513a.trySetResult(dVar.d());
        return true;
    }
}