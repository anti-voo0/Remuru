package dagger.android;

import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerFragment_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class k implements dagger.g<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96459a;

    private k(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96459a = androidInjectorProvider;
    }

    public static dagger.g<j> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new k(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.DaggerFragment.androidInjector")
    public static void c(j instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96458a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(j instance) {
        instance.f96458a = this.f96459a.get();
    }
}