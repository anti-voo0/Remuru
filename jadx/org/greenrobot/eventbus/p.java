package org.greenrobot.eventbus;

/* JADX INFO: compiled from: Subscription.java */
/* JADX INFO: loaded from: classes7.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f116515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f116516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f116517c = true;

    p(Object obj, n nVar) {
        this.f116515a = obj;
        this.f116516b = nVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f116515a == pVar.f116515a && this.f116516b.equals(pVar.f116516b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f116516b.f116497f.hashCode() + this.f116515a.hashCode();
    }
}