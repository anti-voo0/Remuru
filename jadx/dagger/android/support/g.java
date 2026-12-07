package dagger.android.support;

import dagger.android.DispatchingAndroidInjector;
import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerDialogFragment_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class g implements dagger.g<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96468a;

    private g(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96468a = androidInjectorProvider;
    }

    public static dagger.g<f> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new g(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.support.DaggerDialogFragment.androidInjector")
    public static void c(f instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96467a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(f instance) {
        instance.f96467a = this.f96468a.get();
    }
}