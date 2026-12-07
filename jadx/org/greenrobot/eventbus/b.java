package org.greenrobot.eventbus;

import java.util.logging.Level;

/* JADX INFO: compiled from: BackgroundPoster.java */
/* JADX INFO: loaded from: classes7.dex */
final class b implements Runnable, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f116419a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f116420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f116421c;

    b(c cVar) {
        this.f116420b = cVar;
    }

    @Override // org.greenrobot.eventbus.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            try {
                this.f116419a.a(iVarA);
                if (!this.f116421c) {
                    this.f116421c = true;
                    this.f116420b.g().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVarC;
        while (true) {
            try {
                try {
                    iVarC = this.f116419a.c(1000);
                } catch (InterruptedException e10) {
                    this.f116420b.h().b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e10);
                    this.f116421c = false;
                    return;
                }
            } catch (Throwable th) {
                this.f116421c = false;
                throw th;
            }
            if (iVarC == null) {
                synchronized (this) {
                    iVarC = this.f116419a.b();
                    if (iVarC == null) {
                        this.f116421c = false;
                        this.f116421c = false;
                        return;
                    }
                    this.f116421c = false;
                    throw th;
                }
            }
            this.f116420b.l(iVarC);
        }
    }
}