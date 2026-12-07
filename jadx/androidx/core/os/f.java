package androidx.core.os;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: CancellationSignal.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f43221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f43222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f43223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f43224d;

    /* JADX INFO: compiled from: CancellationSignal.java */
    public interface a {
        void onCancel();
    }

    private void f() {
        while (this.f43224d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f43221a) {
                    return;
                }
                this.f43221a = true;
                this.f43224d = true;
                a aVar = this.f43222b;
                Object obj = this.f43223c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f43224d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f43224d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public Object b() {
        Object obj;
        synchronized (this) {
            try {
                if (this.f43223c == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.f43223c = cancellationSignal;
                    if (this.f43221a) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.f43223c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    public boolean c() {
        boolean z10;
        synchronized (this) {
            z10 = this.f43221a;
        }
        return z10;
    }

    public void d(a aVar) {
        synchronized (this) {
            try {
                f();
                if (this.f43222b == aVar) {
                    return;
                }
                this.f43222b = aVar;
                if (this.f43221a && aVar != null) {
                    aVar.onCancel();
                }
            } finally {
            }
        }
    }

    public void e() {
        if (c()) {
            throw new OperationCanceledException();
        }
    }
}