package com.google.firebase.installations;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.installations.a;

/* JADX INFO: compiled from: GetAuthTokenListener.java */
/* JADX INFO: loaded from: classes5.dex */
class m implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f89511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TaskCompletionSource<o> f89512b;

    public m(t tVar, TaskCompletionSource<o> taskCompletionSource) {
        this.f89511a = tVar;
        this.f89512b = taskCompletionSource;
    }

    @Override // com.google.firebase.installations.s
    public boolean a(Exception exc) {
        this.f89512b.trySetException(exc);
        return true;
    }

    @Override // com.google.firebase.installations.s
    public boolean b(com.google.firebase.installations.local.d dVar) {
        if (!dVar.k() || this.f89511a.f(dVar)) {
            return false;
        }
        TaskCompletionSource<o> taskCompletionSource = this.f89512b;
        a.b bVar = new a.b();
        bVar.b(dVar.b());
        bVar.d(dVar.c());
        bVar.c(dVar.h());
        taskCompletionSource.setResult(bVar.a());
        return true;
    }
}