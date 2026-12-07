package dagger.android;

import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerActivity_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class f implements dagger.g<DaggerActivity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96454a;

    private f(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96454a = androidInjectorProvider;
    }

    public static dagger.g<DaggerActivity> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new f(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.DaggerActivity.androidInjector")
    public static void c(DaggerActivity instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96448a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(DaggerActivity instance) {
        instance.f96448a = this.f96454a.get();
    }
}