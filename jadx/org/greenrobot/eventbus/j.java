package org.greenrobot.eventbus;

/* JADX INFO: compiled from: PendingPostQueue.java */
/* JADX INFO: loaded from: classes7.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f116477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f116478b;

    j() {
    }

    synchronized void a(i iVar) {
        try {
            if (iVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            i iVar2 = this.f116478b;
            if (iVar2 != null) {
                iVar2.f116476c = iVar;
                this.f116478b = iVar;
            } else {
                if (this.f116477a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f116478b = iVar;
                this.f116477a = iVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized i b() {
        i iVar;
        iVar = this.f116477a;
        if (iVar != null) {
            i iVar2 = iVar.f116476c;
            this.f116477a = iVar2;
            if (iVar2 == null) {
                this.f116478b = null;
            }
        }
        return iVar;
    }

    synchronized i c(int i10) throws InterruptedException {
        try {
            if (this.f116477a == null) {
                wait(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}