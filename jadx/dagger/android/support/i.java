package dagger.android.support;

import dagger.android.DispatchingAndroidInjector;
import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerFragment_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class i implements dagger.g<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96470a;

    private i(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96470a = androidInjectorProvider;
    }

    public static dagger.g<h> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new i(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.support.DaggerFragment.androidInjector")
    public static void c(h instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96469a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(h instance) {
        instance.f96469a = this.f96470a.get();
    }
}