package dagger.android.support;

import dagger.android.DispatchingAndroidInjector;
import dagger.internal.t;
import dagger.internal.w;

/* JADX INFO: compiled from: DaggerAppCompatDialogFragment_MembersInjector.java */
/* JADX INFO: loaded from: classes7.dex */
@dagger.internal.e
@w
public final class e implements dagger.g<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t<DispatchingAndroidInjector<Object>> f96466a;

    private e(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        this.f96466a = androidInjectorProvider;
    }

    public static dagger.g<d> b(t<DispatchingAndroidInjector<Object>> androidInjectorProvider) {
        return new e(androidInjectorProvider);
    }

    @dagger.internal.k("dagger.android.support.DaggerAppCompatDialogFragment.androidInjector")
    public static void c(d instance, DispatchingAndroidInjector<Object> androidInjector) {
        instance.f96465a = androidInjector;
    }

    @Override // dagger.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(d instance) {
        instance.f96465a = this.f96466a.get();
    }
}