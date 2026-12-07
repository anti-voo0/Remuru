package org.greenrobot.eventbus.util;

/* JADX INFO: compiled from: ThrowableFailureEvent.java */
/* JADX INFO: loaded from: classes7.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Throwable f116528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f116529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f116530c;

    public e(Throwable th) {
        this.f116528a = th;
        this.f116529b = false;
    }

    @Override // org.greenrobot.eventbus.util.d
    public void a(Object obj) {
        this.f116530c = obj;
    }

    @Override // org.greenrobot.eventbus.util.d
    public Object b() {
        return this.f116530c;
    }

    public Throwable c() {
        return this.f116528a;
    }

    public boolean d() {
        return this.f116529b;
    }

    public e(Throwable th, boolean z10) {
        this.f116528a = th;
        this.f116529b = z10;
    }
}