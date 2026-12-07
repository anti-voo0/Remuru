package org.greenrobot.eventbus;

/* JADX INFO: compiled from: AsyncPoster.java */
/* JADX INFO: loaded from: classes7.dex */
class a implements Runnable, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f116417a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f116418b;

    a(c cVar) {
        this.f116418b = cVar;
    }

    @Override // org.greenrobot.eventbus.k
    public void a(p pVar, Object obj) {
        this.f116417a.a(i.a(pVar, obj));
        this.f116418b.g().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVarB = this.f116417a.b();
        if (iVarB == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f116418b.l(iVarB);
    }
}