package dagger.android.support;

import dagger.android.DispatchingAndroidInjector;
import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerAppCompatActivity_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class c implements dagger.g<DaggerAppCompatActivity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96464a;

    private c(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96464a = androidInjectorProvider;
    }

    public static dagger.g<DaggerAppCompatActivity> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new c(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.support.DaggerAppCompatActivity.androidInjector")
    public static void c(DaggerAppCompatActivity instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96462a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(DaggerAppCompatActivity instance) {
        instance.f96462a = this.f96464a.get();
    }
}