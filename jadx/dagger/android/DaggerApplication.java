package dagger.android;

import android.app.Application;

/* JADX INFO: loaded from: classes7.dex */
public abstract class DaggerApplication extends Application implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @wb.a
    volatile DispatchingAndroidInjector<Object> f96449a;

    private void c() {
        if (this.f96449a == null) {
            synchronized (this) {
                try {
                    if (this.f96449a == null) {
                        b().k(this);
                        if (this.f96449a == null) {
                            throw new IllegalStateException("The AndroidInjector returned from applicationInjector() did not inject the DaggerApplication");
                        }
                    }
                } finally {
                }
            }
        }
    }

    @Override // dagger.android.m
    public d<Object> a() {
        c();
        return this.f96449a;
    }

    @y5.g
    protected abstract d<? extends DaggerApplication> b();

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        c();
    }
}