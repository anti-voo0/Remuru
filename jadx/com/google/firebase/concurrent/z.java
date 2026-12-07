package com.google.firebase.concurrent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f88370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f88371b;

    public /* synthetic */ z(a0 a0Var, Runnable runnable) {
        this.f88370a = a0Var;
        this.f88371b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0.a(this.f88370a, this.f88371b);
    }
}