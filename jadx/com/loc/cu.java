package com.loc;

/* JADX INFO: compiled from: ThreadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cu implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f91916e;

    /* JADX INFO: compiled from: ThreadTask.java */
    interface a {
        void a(cu cuVar);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        try {
            if (Thread.interrupted()) {
                return;
            }
            a();
            if (Thread.interrupted() || (aVar = this.f91916e) == null) {
                return;
            }
            aVar.a(this);
        } catch (Throwable th) {
            aw.b(th, "ThreadTask", "run");
            th.printStackTrace();
        }
    }
}