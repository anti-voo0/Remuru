package dagger.android;

import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerApplication_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class g implements dagger.g<DaggerApplication> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96455a;

    private g(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96455a = androidInjectorProvider;
    }

    public static dagger.g<DaggerApplication> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new g(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.DaggerApplication.androidInjector")
    public static void c(DaggerApplication instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96449a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(DaggerApplication instance) {
        instance.f96449a = this.f96455a.get();
    }
}